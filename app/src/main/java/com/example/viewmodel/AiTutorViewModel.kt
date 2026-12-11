package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.repository.AiTutorRepository
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private const val TAG = "AiTutorVM"

data class AiChatMessage(
    val id: String,
    val fromUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false
)

sealed interface AiMcqGenState {
    data object Idle : AiMcqGenState
    data object Loading : AiMcqGenState
    data class Success(val topic: String, val questions: List<QuestionItem>) : AiMcqGenState
    data class Error(val message: String) : AiMcqGenState
}

class AiTutorViewModel(
    private val aiRepository: AiTutorRepository = AiTutorRepository()
) : ViewModel() {

    private val chatHistory = mutableListOf<Content>()

    private val _messages = MutableStateFlow(
        listOf(
            AiChatMessage(
                id = "welcome",
                fromUser = false,
                text = "Namaste! I am your EXAMprep AI Lab Science Tutor.\n\nAsk any MLT doubt in Hindi or English — Biochemistry, Hematology, Microbiology, Blood Banking, QC, or Instruments. I can explain concepts step by step, create 1-page revision notes, explain diagrams, or generate practice MCQs!"
            )
        )
    )
    val messages: StateFlow<List<AiChatMessage>> = _messages.asStateFlow()

    private val _isChatBusy = MutableStateFlow(false)
    val isChatBusy: StateFlow<Boolean> = _isChatBusy.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    private val _mcqGenState = MutableStateFlow<AiMcqGenState>(AiMcqGenState.Idle)
    val mcqGenState: StateFlow<AiMcqGenState> = _mcqGenState.asStateFlow()

    fun clearChatError() {
        _chatError.value = null
    }

    fun sendTutorPrompt(prompt: String, languageMode: LanguageMode) {
        val trimmed = prompt.trim()
        if (trimmed.isBlank() || _isChatBusy.value) return
        _chatError.value = null
        _isChatBusy.value = true

        val userMsgId = "u_${System.currentTimeMillis()}"
        val botMsgId = "b_${System.currentTimeMillis() + 1}"
        _messages.value = _messages.value + AiChatMessage(userMsgId, fromUser = true, text = trimmed) +
            AiChatMessage(botMsgId, fromUser = false, text = "", isStreaming = true)

        viewModelScope.launch {
            try {
                var finalReply = ""
                aiRepository.streamChatReply(
                    history = chatHistory.toList(),
                    userPrompt = trimmed,
                    languageMode = languageMode
                ).collect { accumulated ->
                    finalReply = accumulated
                    _messages.value = _messages.value.map { msg ->
                        if (msg.id == botMsgId) msg.copy(text = accumulated, isStreaming = true) else msg
                    }
                }
                _messages.value = _messages.value.map { msg ->
                    if (msg.id == botMsgId) msg.copy(text = finalReply, isStreaming = false) else msg
                }
                if (finalReply.isNotBlank()) {
                    chatHistory.add(content("user") { text(trimmed) })
                    chatHistory.add(content("model") { text(finalReply) })
                    if (chatHistory.size > 16) {
                        chatHistory.removeAt(0)
                        chatHistory.removeAt(0)
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Tutor streaming timed out", e)
                _messages.value = _messages.value.filterNot { it.id == botMsgId && it.text.isBlank() }
                _chatError.value = "AI Tutor request timed out. Please try again."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Tutor failed", e)
                _messages.value = _messages.value.filterNot { it.id == botMsgId && it.text.isBlank() }
                _chatError.value = e.localizedMessage ?: "AI Tutor request failed."
            } finally {
                _isChatBusy.value = false
            }
        }
    }

    fun generateMcqsForTopic(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        count: Int = 5
    ) {
        if (topicTitle.isBlank()) return
        _mcqGenState.value = AiMcqGenState.Loading
        viewModelScope.launch {
            try {
                val questions = aiRepository.generateChapterMcqs(subjectId, topicTitle, difficulty, count)
                if (questions.isEmpty()) {
                    _mcqGenState.value = AiMcqGenState.Error("No valid MCQs were generated. Try again.")
                } else {
                    _mcqGenState.value = AiMcqGenState.Success(topicTitle, questions)
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "MCQ generation timed out", e)
                _mcqGenState.value = AiMcqGenState.Error("MCQ generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "MCQ generation failed", e)
                _mcqGenState.value = AiMcqGenState.Error(e.localizedMessage ?: "Failed to generate MCQs.")
            }
        }
    }
}
