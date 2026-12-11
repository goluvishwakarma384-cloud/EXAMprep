package com.example.data.repository

import android.util.Log
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.model.VerificationStatus
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiTutorRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class AiTutorRepository {

    private val tutorSystemInstruction = content {
        text(
            """
            You are EXAMprep AI Tutor, an expert Medical Laboratory Technology (MLT/DMLT/BMLT) educator for Indian Government exams (MP Group 5 Lab Technician, AIIMS CRE, RRB Lab Technician, ESIC, NHM).
            STRICT RULES:
            1. Explain laboratory concepts clearly, step by step, in simple Hindi + English (or match the user's requested language mode).
            2. Always include clinical normal ranges, principles, reagents, and high-yield exam pearls where relevant.
            3. ACADEMIC INTEGRITY: NEVER fabricate official previous-year exam questions, fake exam years, or invented scientific paper citations. Clearly label any AI-created questions as 'AI-Generated Practice Question (Not an Official PYQ)'.
            4. Keep explanations structured with crisp headings and bullet points for mobile study.
            """.trimIndent()
        )
    }

    private fun createTutorModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = tutorSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryTutorModel by lazy {
        createTutorModel("gemini-4-hydrogen", ThinkingLevel.LOW)
    }

    private val fallbackTutorModel by lazy {
        createTutorModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)
    }

    private val mcqSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionEn" to Schema.string(description = "Clear MLT exam-style practice question in English"),
                        "questionHi" to Schema.string(description = "Accurate Hindi translation of the question"),
                        "optionsEn" to Schema.array(items = Schema.string(), description = "Exactly 4 options in English"),
                        "optionsHi" to Schema.array(items = Schema.string(), description = "Exactly 4 options in Hindi"),
                        "correctIndex" to Schema.integer(description = "Zero-based index of the correct option (0 to 3)"),
                        "explanationEn" to Schema.string(description = "Detailed clinical explanation in English"),
                        "explanationHi" to Schema.string(description = "Detailed clinical explanation in Hindi"),
                        "optionNotesEn" to Schema.array(items = Schema.string(), description = "Short explanation for each of the 4 options")
                    )
                ),
                description = "List of generated practice MCQs"
            )
        )
    )

    private fun mcqConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = mcqSchema
        maxOutputTokens = 6144
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryMcqModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            systemInstruction = tutorSystemInstruction,
            generationConfig = mcqConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackMcqModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            systemInstruction = tutorSystemInstruction,
            generationConfig = mcqConfig(ThinkingLevel.MINIMAL)
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) ||
                TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel = primaryTutorModel,
        fallback: GenerativeModel = fallbackTutorModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    fun streamChatReply(
        history: List<Content>,
        userPrompt: String,
        languageMode: LanguageMode
    ): Flow<String> = flow {
        val langDirective = when (languageMode) {
            LanguageMode.ENGLISH -> "Respond in clear English."
            LanguageMode.HINDI -> "सरल हिंदी (मेडिकल टर्म्स कोष्ठक में अंग्रेजी सहित) में उत्तर दें।"
            LanguageMode.BILINGUAL -> "Respond in easy Bilingual format (English + simple Hindi explanation)."
        }
        val fullPrompt = "$langDirective\n\nStudent Question:\n$userPrompt"

        val finalReply = runWithFallback { model ->
            val chat = model.startChat(history = history)
            val buffer = StringBuilder()
            chat.sendMessageStream(fullPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    emit(buffer.toString())
                }
            }
            buffer.toString()
        }
        if (finalReply.isBlank()) {
            throw IllegalStateException("AI Tutor returned an empty response. Please try again.")
        }
    }

    suspend fun generateChapterMcqs(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        count: Int = 5
    ): List<QuestionItem> {
        val safeCount = count.coerceIn(3, 8)
        val prompt = """
            Generate $safeCount original, scientifically accurate Medical Laboratory Technician practice MCQs on the topic: "$topicTitle" (Difficulty: ${difficulty.labelEn}).
            Do NOT claim these are official past exam questions.
            Provide 4 distinct options in both English and Hindi, zero-based correctIndex (0..3), detailed bilingual explanation, and a brief note for each option (A, B, C, D).
        """.trimIndent()

        val jsonString = runWithFallback(primary = primaryMcqModel, fallback = fallbackMcqModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI returned empty JSON while generating MCQs.")
        }

        val root = JSONObject(jsonString)
        val arr = root.getJSONArray("questions")
        val list = mutableListOf<QuestionItem>()
        val nowTag = System.currentTimeMillis()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val optEnArr = obj.getJSONArray("optionsEn")
            val optHiArr = obj.getJSONArray("optionsHi")
            val notesArr = obj.optJSONArray("optionNotesEn")
            val optEnRaw = (0 until optEnArr.length()).map { optEnArr.getString(it).trim() }
            val optHiRaw = (0 until optHiArr.length()).map { optHiArr.getString(it).trim() }
            val notes = if (notesArr != null) (0 until notesArr.length()).map { notesArr.getString(it).trim() } else emptyList()
            if (optEnRaw.size == 4) {
                val sanitizedEn = (0 until 4).map { idx ->
                    optEnRaw[idx].ifBlank { optHiRaw.getOrNull(idx).orEmpty() }
                }
                val sanitizedHi = (0 until 4).map { idx ->
                    optHiRaw.getOrNull(idx).orEmpty().ifBlank { sanitizedEn[idx] }
                }
                val qEn = obj.getString("questionEn").trim()
                val qHi = obj.optString("questionHi", "").trim().ifBlank { qEn }
                if (qEn.isNotBlank() && sanitizedEn.all { it.isNotBlank() }) {
                    list.add(
                        QuestionItem(
                            id = "ai_${nowTag}_$i",
                            subjectId = subjectId,
                            examCode = "AI_PRACTICE",
                            examYear = 2026,
                            verificationStatus = VerificationStatus.PRACTICE_BANK,
                            sourceLabel = "AI-Generated Practice Question (Not an Official PYQ)",
                            difficulty = difficulty,
                            questionEn = qEn,
                            questionHi = qHi,
                            optionsEn = sanitizedEn,
                            optionsHi = sanitizedHi,
                            correctIndex = obj.optInt("correctIndex", 0).coerceIn(0, 3),
                            explanationEn = obj.getString("explanationEn").trim(),
                            explanationHi = obj.optString("explanationHi", "").trim().ifBlank { obj.getString("explanationEn").trim() },
                            optionNotesEn = notes
                        )
                    )
                }
            }
        }
        return list
    }
}
