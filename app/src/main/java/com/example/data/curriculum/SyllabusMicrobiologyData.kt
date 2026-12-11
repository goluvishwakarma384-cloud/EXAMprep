package com.example.data.curriculum

import com.example.data.curriculum.SyllabusClinicalPathologyData.quickChapter
import com.example.data.model.ComparisonTableRow
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter

/**
 * Complete expanded syllabus for Subject 4: Medical Microbiology (16 chapters).
 */
object SyllabusMicrobiologyData {

    val chapters: List<SyllabusChapter> = listOf(
        quickChapter(
            id = "micro_intro_morphology",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            order = 1,
            titleEn = "Bacterial Morphology, Anatomy & Growth Curve",
            titleHi = "जीवाणु की संरचना, आकारिकी एवं वृद्धि वक्र",
            summaryEn = "Prokaryotes vs Eukaryotes, Gram-positive vs Gram-negative cell wall (peptidoglycan, teichoic acid, LPS), capsule, flagella, pili, bacterial spores, and 4 phases of bacterial growth curve (Lag, Log, Stationary, Decline).",
            summaryHi = "प्रोकैरियोट व यूकैरियोट, ग्राम-पॉजिटिव/निगेटिव कोशिका भित्ति, कैप्सूल, फ्लैजेला, स्पोर तथा जीवाणु वृद्धि वक्र की 4 अवस्थाएं।",
            principleEn = "Gram-positive cell wall has thick peptidoglycan (15-80 nm) + teichoic acid; Gram-negative has thin peptidoglycan (2 nm) + outer LPS (endotoxin) membrane.",
            principleHi = "ग्राम-पॉजिटिव भित्ति में मोटा पेप्टिडोग्लाइकन व टीकोइक एसिड होता है; ग्राम-निगेटिव में बाहरी LPS (एंडोटॉक्सिन) झिल्ली होती है।",
            procedureEn = "Identify capsule via India Ink / Nigrosin negative staining, motility via Hanging Drop (10x/40x), and spores via Schaeffer-Fulton Malachite Green stain.",
            procedureHi = "कैप्सूल के लिए इंडिया इंक, गतिशीलता के लिए हैंगिंग ड्रॉप तथा स्पोर के लिए मैलाकाइट ग्रीन अभिरंजन करें।",
            topicPairs = listOf(
                Triple("Cell Wall, Capsule, Flagella & Spores", "कोशिका भित्ति, कैप्सूल, फ्लैजेला व स्पोर", listOf("Gram+ Peptidoglycan vs Gram- LPS Endotoxin" to "ग्राम+ पेप्टिडोग्लाइकन बनाम ग्राम- LPS एंडोटॉक्सिन", "Bacterial Spores: Dipicolinic acid + Calcium" to "जीवाणु स्पोर: डाइपिकोलिनिक एसिड व कैल्शियम")),
                Triple("Bacterial Growth Curve & Nutrition", "जीवाणु वृद्धि वक्र एवं पोषण", listOf("Lag -> Log (Exponential) -> Stationary -> Decline" to "लैग -> लॉग -> स्थिर -> पतन अवस्था", "Aerobes, Microaerophiles (Campylobacter), Anaerobes" to "एरोब्स, माइक्रोएरोफाइल्स व एनएरोब्स"))
            ),
            ranges = listOf(
                ReferenceRangeRow("Generation Time (E. coli)", "20 minutes", "M. tuberculosis = 14-15 hours; M. leprae = 12-14 days")
            ),
            hyEn = listOf("Mycoplasma lacks a cell wall -> resistant to Penicillin & Beta-lactams.", "Bacterial spores are resistant due to Calcium Dipicolinate in cortex.", "Bacteria are most sensitive to antibiotics during the Log (Exponential) phase."),
            hyHi = listOf("माइकोप्लाज्मा में कोशिका भित्ति नहीं होती, अतः यह पेनिसिलिन प्रतिरोधी है।", "स्पोर की प्रतिरोधकता कैल्शियम डाइपिकोलिनेट के कारण होती है।"),
            revEn = listOf("Motility: Hanging drop, Dark ground, Semisolid agar (Craigie tube).", "Darting motility = Vibrio cholerae; Tumbling at 25 C = Listeria."),
            revHi = listOf("वाइब्रियो कॉलरी में डार्टिंग गतिशीलता होती है।")
        ),
        quickChapter(
            id = "micro_sterilization_staining_media",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            order = 2,
            titleEn = "Sterilization, Disinfection, Staining & Culture Media",
            titleHi = "विसंक्रमण, अभिरंजन (स्टेनिंग) एवं संवर्धन माध्यम",
            summaryEn = "Autoclave (121 C, 15 psi, 15 min), Hot Air Oven (160 C, 2 hr), Spaulding classification, biological indicators, Gram stain, Ziehl-Neelsen (ZN) AFB stain, Albert stain, and Enriched/Selective/Differential culture media.",
            summaryHi = "ऑटोक्लेव (121 C, 15 psi, 15 मिनट), हॉट एयर ओवन, बायोलॉजिकल इंडिकेटर, ग्राम/ZN/अल्बर्ट स्टेनिंग तथा प्रमुख कल्चर मीडिया।",
            principleEn = "Moist heat (Autoclave) coagulates proteins faster than dry heat (oxidation). Gram stain depends on peptidoglycan thickness; ZN stain detects mycolic acid in Acid-Fast Bacilli.",
            principleHi = "ऑटोक्लेव की नम भाप प्रोटीन को जमाती है। ग्राम स्टेन कोशिका भित्ति की मोटाई और ZN स्टेन माइकोलिक एसिड पर आधारित है।",
            procedureEn = "Gram: Crystal Violet (1 min) -> Gram's Iodine (1 min) -> Acetone/Alcohol (10-20 sec) -> Safranin (30 sec). ZN: Hot Carbol Fuchsin (5 min) -> 20% H2SO4 (M. tb) / 5% H2SO4 (M. leprae) -> Methylene Blue (1-2 min).",
            procedureHi = "ग्राम स्टेन: क्रिस्टल वायलेट -> आयोडीन -> एसीटोन -> सैफ्रेनिन। ZN स्टेन: गर्म कार्बोल फुक्सिन -> 20% H2SO4 -> मेथिलीन ब्लू।",
            topicPairs = listOf(
                Triple("Sterilization & Biological Indicators", "विसंक्रमण एवं बायोलॉजिकल इंडिकेटर", listOf("Autoclave: Geobacillus stearothermophilus" to "ऑटोक्लेव: जियोबैसिलस स्टीयरोथर्मोफिलस", "Hot Air Oven & EtO: Bacillus atrophaeus" to "हॉट एयर ओवन व EtO: बैसिलस एट्रोफियस")),
                Triple("Gram Staining & Core Staining Techniques", "ग्राम स्टेनिंग एवं प्रमुख अभिरंजन तकनीकें", listOf("Gram Stain: Crystal Violet -> Gram's Iodine -> Acetone-Alcohol -> Safranin" to "ग्राम स्टेन: क्रिस्टल वायलेट -> आयोडीन -> एसीटोन-अल्कोहल -> सैफ्रेनिन", "Albert Stain (Diphtheria metachromatic granules) & ZN Acid-Fast overview" to "अल्बर्ट स्टेन (डिप्थीरिया) एवं ZN एसिड-फास्ट स्टेन परिचय")),
                Triple("Culture Media Identification & Classification", "संवर्धन माध्यम (कल्चर मीडिया) की पहचान एवं वर्गीकरण", listOf("Enriched Media: Blood Agar (Alpha/Beta/Gamma hemolysis) & Chocolate Agar (X & V factors)" to "एनरिच्ड मीडिया: ब्लड अगर एवं चॉकलेट अगर (X व V कारक)", "Selective & Differential Media: MacConkey, CLED, TCBS, LJ Medium & SDA" to "सेलेक्टिव एवं डिफरेंशियल मीडिया: मैककॉन्की, CLED, TCBS, LJ एवं SDA"))
            ),
            headers = listOf("Method / Medium", "Parameters / Key Ingredient", "Primary Use / Indicator"),
            rows = listOf(
                ComparisonTableRow("Autoclave", "121 C, 15 psi, 15 min", "Media, linen, instruments (G. stearothermophilus)"),
                ComparisonTableRow("Hot Air Oven", "160 C for 2 hr / 180 C 30 min", "Glassware, forceps, oils (Bacillus atrophaeus)"),
                ComparisonTableRow("MacConkey Agar", "Peptone, Lactose, Bile salts, Neutral red", "Pink LF (E. coli/Klebsiella) vs Pale NLF"),
                ComparisonTableRow("LJ Medium", "Egg, Malachite green, Glycerol", "Mycobacterium tuberculosis (Inspissation 85 C)")
            ),
            flowchartSteps = listOf("Gram: Crystal Violet (Primary)", "Gram's Iodine (Mordant)", "Acetone-Alcohol (Decolorizer)", "Safranin (Counterstain)", "Purple = Gram+ | Pink = Gram-"),
            hyEn = listOf("Autoclave biological indicator = Geobacillus stearothermophilus spores.", "ZN stain decolorizer: 20% H2SO4 for M. tuberculosis, 5% H2SO4 for M. leprae, 1% for Nocardia.", "TCBS agar is selective for Vibrio cholerae (yellow sucrose-fermenting colonies)."),
            hyHi = listOf("ऑटोक्लेव का बायोलॉजिकल इंडिकेटर जियोबैसिलस स्टीयरोथर्मोफिलस है।", "ZN स्टेन में TB के लिए 20% और कुष्ठ के लिए 5% H2SO4 उपयोग करते हैं।"),
            revEn = listOf("CLED prevents Proteus swarming in urine cultures.", "2% Glutaraldehyde (Cidex) sterilizes heat-sensitive endoscopes."),
            revHi = listOf("CLED मूत्र कल्चर में प्रोटियस स्वार्मिंग रोकता है।")
        ),
        quickChapter(
            id = "micro_biochem_ast",
            subjectId = "medical_microbiology",
            unitName = "Unit 1: General Microbiology",
            order = 3,
            titleEn = "Biochemical Identification Tests & Antibiotic Sensitivity (AST)",
            titleHi = "बायोकेमिकल पहचान परीक्षण एवं एंटीबायोटिक संवेदनशीलता (AST)",
            summaryEn = "Catalase, Coagulase, Oxidase, IMViC (Indole, Methyl Red, Voges-Proskauer, Citrate), Urease, TSI (Triple Sugar Iron), Bile Solubility, Optochin/Bacitracin, and Kirby-Bauer Disc Diffusion on Mueller-Hinton Agar (0.5 McFarland).",
            summaryHi = "कैटालेज, कोगुलेज, ऑक्सीडेज, IMViC, यूरिएज, TSI तथा म्यूलर-हिंटन अगर पर कर्बी-बॉयर डिस्क डिफ्यूजन (0.5 मैकफारलैंड)।",
            principleEn = "Kirby-Bauer AST measures zone of inhibition on Mueller-Hinton Agar (depth 4 mm, pH 7.2-7.4) standardized with 0.5 McFarland turbidity (1.5 x 10^8 CFU/mL).",
            principleHi = "कर्बी-बॉयर टेस्ट में 0.5 मैकफारलैंड मानक के साथ म्यूलर-हिंटन अगर (4 mm मोटाई) पर अवरोध क्षेत्र (Zone of Inhibition) मापा जाता है।",
            procedureEn = "Perform Catalase (3% H2O2), Oxidase (1% TMPD), IMViC battery, and inoculate MHA lawn culture with antibiotic discs; incubate 16-18 hr at 35-37 C and measure zone diameter in mm (CLSI).",
            procedureHi = "कैटालेज, ऑक्सीडेज व IMViC करें। MHA पर लॉन कल्चर बना डिस्क रखकर 16-18 घंटे बाद mm में जोन मापें।",
            topicPairs = listOf(
                Triple("Core Biochemical Tests & IMViC", "प्रमुख बायोकेमिकल परीक्षण एवं IMViC", listOf("Catalase (+ Staph vs - Strep); Oxidase (+ Pseudomonas/Vibrio)" to "कैटालेज (+ स्टैफ बनाम - स्ट्रेप); ऑक्सीडेज", "E. coli IMViC (++--); Klebsiella (--++)" to "E. coli IMViC (++--); क्लेबसिएला (--++)")),
                Triple("Kirby-Bauer AST & MIC (E-Test)", "कर्बी-बॉयर AST एवं MIC (E-टेस्ट)", listOf("Mueller-Hinton Agar: 4 mm depth, 0.5 McFarland" to "म्यूलर-हिंटन अगर: 4 mm मोटाई, 0.5 मैकफारलैंड", "MRSA Detection: Cefoxitin 30 ug disc" to "MRSA पहचान: सेफोक्सिटिन 30 ug डिस्क"))
            ),
            headers = listOf("Organism", "Indole", "MR / VP / Citrate"),
            rows = listOf(
                ComparisonTableRow("E. coli", "Positive (Red ring)", "MR+ / VP- / Citrate-"),
                ComparisonTableRow("Klebsiella pneumoniae", "Negative", "MR- / VP+ / Citrate+"),
                ComparisonTableRow("Pseudomonas", "Oxidase Positive", "Non-fermenter, Blue-green Pyocyanin")
            ),
            hyEn = listOf("0.5 McFarland standard = 1.5 x 10^8 CFU/mL (BaCl2 + H2SO4).", "Cefoxitin 30 ug disc is the gold standard surrogate marker for MRSA (mecA gene).", "Kovac's reagent detects Indole (cherry-red ring)."),
            hyHi = listOf("0.5 मैकफारलैंड मानक 1.5 x 10^8 CFU/mL के बराबर होता है।", "MRSA की जांच के लिए सेफोक्सिटिन (30 ug) डिस्क उपयोग होती है।"),
            revEn = listOf("TSI: A/A + Gas = E. coli/Klebsiella; K/A + H2S = Salmonella/Proteus; K/K = Pseudomonas.", "Urease positive rapid: Proteus, Klebsiella, H. pylori."),
            revHi = listOf("तेज यूरिएज पॉजिटिव: प्रोटियस और H. पाइलोरी।")
        ),
        quickChapter(
            id = "micro_gram_pos_cocci",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 4,
            titleEn = "Gram-Positive Cocci (Staphylococcus, Streptococcus & Enterococcus)",
            titleHi = "ग्राम-पॉजिटिव कोकाई (स्टैफिलोकोकस, स्ट्रेप्टोकोकस एवं एंटरोकोकस)",
            summaryEn = "Staphylococcus aureus (grape-like clusters, Golden-yellow pigment, Catalase+, Coagulase+, Mannitol Salt Agar), S. epidermidis/saprophyticus (Novobiocin), S. pyogenes (Beta-hemolytic, Bacitracin sensitive, ASO), S. agalactiae (CAMP+), and S. pneumoniae (Alpha-hemolytic, Optochin sensitive, Bile soluble).",
            summaryHi = "स्टैफिलोकोकस ऑरियस (कैटालेज+, कोगुलेज+), स्ट्रेप्टोकोकस पायोजेन्स (बेसिट्रासिन संवेदनशील, ASO) एवं न्यूमोकोकस (ऑप्टोचिन संवेदनशील, बाइल सॉल्यूबल)।",
            principleEn = "Slide coagulase detects bound coagulase (clumping factor); Tube coagulase detects free coagulase using human/rabbit plasma (4 hr at 37 C).",
            principleHi = "स्लाइड कोगुलेज बाउंड कोगुलेज और ट्यूब कोगुलेज फ्री कोगुलेज का पता लगाता है।",
            procedureEn = "Differentiate Staph vs Strep with Catalase. Test Staph with Coagulase & Novobiocin; classify Strep by Blood Agar hemolysis, Bacitracin, CAMP, Optochin, and Bile solubility.",
            procedureHi = "कैटालेज से स्टैफ व स्ट्रेप अलग करें; कोगुलेज, हीमोलिसिस, बेसिट्रासिन व ऑप्टोचिन से उप-प्रजाति पहचानें।",
            topicPairs = listOf(
                Triple("Staphylococci & Coagulase", "स्टैफिलोकोकाई एवं कोगुलेज", listOf("S. aureus: Coagulase+, MSA yellow, Protein A" to "S. ऑरियस: कोगुलेज+, MSA पीला, प्रोटीन A", "S. saprophyticus: Novobiocin resistant (UTI)" to "S. सैप्रोफाइटिकस: नोवोबायोसिन प्रतिरोधी")),
                Triple("Streptococci & Pneumococcus", "स्ट्रेप्टोकोकाई एवं न्यूमोकोकस", listOf("S. pyogenes (Group A): Bacitracin S, PYR+" to "S. पायोजेन्स: बेसिट्रासिन संवेदनशील", "S. pneumoniae: Draughtsman colony, Optochin S, Quellung+" to "न्यूमोकोकस: ऑप्टोचिन संवेदनशील, बाइल सॉल्यूबल"))
            ),
            hyEn = listOf("S. aureus is Catalase+ and Coagulase+; S. pyogenes is Catalase- and Bacitracin sensitive.", "S. pneumoniae is Optochin sensitive and Bile soluble; Viridans Streptococci are Optochin resistant.", "Enterococcus grows in 6.5% NaCl and is Bile Esculin positive."),
            hyHi = listOf("स्टैफिलोकोकस ऑरियस कैटालेज व कोगुलेज पॉजिटिव होता है।", "न्यूमोकोकस ऑप्टोचिन संवेदनशील व बाइल सॉल्यूबल होता है।"),
            revEn = listOf("CAMP test positive = Group B Streptococcus (S. agalactiae).", "S. aureus food poisoning: Heat-stable enterotoxin (1-6 hr incubation)."),
            revHi = listOf("CAMP टेस्ट ग्रुप B स्ट्रेप्टोकोकस में पॉजिटिव होता है।")
        ),
        quickChapter(
            id = "micro_gram_neg_cocci_bacilli",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 5,
            titleEn = "Gram-Negative Cocci (Neisseria) & Enterobacteriaceae",
            titleHi = "ग्राम-निगेटिव कोकाई (नीसेरिया) एवं एंटरोबैक्टीरिएसी",
            summaryEn = "Neisseria gonorrhoeae (kidney-shaped diplococci, Glucose+ only, Thayer-Martin medium) vs N. meningitidis (Glucose+ & Maltose+), plus Enterobacteriaceae: E. coli, Klebsiella, Proteus (swarming, Weil-Felix), Shigella (non-motile), and Salmonella (Widal, Wilson-Blair).",
            summaryHi = "नीसेरिया गोनोरी व मेनिन्जाइटिडिस तथा एंटरोबैक्टीरिएसी परिवार: E. coli, क्लेबसिएला, प्रोटियस, शिगेला व साल्मोनेला।",
            principleEn = "Enterobacteriaceae are Gram-negative bacilli, Catalase+, Oxidase-, Glucose fermenters, Nitrate reducers. Lactose fermentation on MacConkey separates LF (E. coli/Klebsiella) from NLF (Salmonella/Shigella/Proteus).",
            principleHi = "एंटरोबैक्टीरिएसी ग्राम-निगेटिव, ऑक्सीडेज-निगेटिव व ग्लूकोज किण्वक होते हैं। मैककॉन्की पर लैक्टोज किण्वन से इन्हें अलग करते हैं।",
            procedureEn = "Culture Neisseria on Chocolate/Thayer-Martin agar in 5-10% CO2 (candle jar). Diagnose Typhoid using BASU timeline: Blood (Week 1), Agglutinins/Widal (Week 2), Stool (Week 3), Urine (Week 4).",
            procedureHi = "नीसेरिया को 5-10% CO2 में चॉकलेट अगर पर उगाएं। टाइफाइड में BASU नियम (सप्ताह 1: ब्लड कल्चर, सप्ताह 2: विडाल) अपनाएं।",
            topicPairs = listOf(
                Triple("Neisseria gonorrhoeae vs meningitidis", "नीसेरिया गोनोरी बनाम मेनिन्जाइटिडिस", listOf("Oxidase+, Thayer-Martin selective agar" to "ऑक्सीडेज+, थेयर-मार्टिन अगर", "Gonococcus = Glucose only; Meningococcus = Glucose + Maltose" to "गोनोकोकस = केवल ग्लूकोज; मेनिन्गोकोकस = ग्लूकोज + माल्टोज")),
                Triple("Enterobacteriaceae & Enteric Fever", "एंटरोबैक्टीरिएसी एवं एंटेरिक फीवर (टाइफाइड)", listOf("Salmonella Typhi: Motile, H2S+, Widal (TO/TH)" to "साल्मोनेला टाइफी: गतिशील, विडाल टेस्ट", "Shigella: Non-motile, Mannitol/DCA/XLD" to "शिगेला: अगतिशील, DCA/XLD अगर"))
            ),
            hyEn = listOf("Week 1 of Typhoid: Blood culture (Castaneda / BacT/ALERT) is gold standard; Widal turns positive in Week 2.", "Thayer-Martin medium contains Vancomycin, Colistin, Nystatin (VCN).", "Proteus shows swarming on Blood Agar and Dienes phenomenon."),
            hyHi = listOf("टाइफाइड के पहले सप्ताह में ब्लड कल्चर और दूसरे सप्ताह में विडाल टेस्ट उपयोगी है।", "प्रोटियस ब्लड अगर पर स्वार्मिंग गति दर्शाता है।"),
            revEn = listOf("S. Typhi produces jet-black colonies with metallic sheen on Wilson-Blair Bismuth Sulfite agar.", "E. coli is the most common cause of UTI."),
            revHi = listOf("UTI का सबसे सामान्य कारण E. coli है।")
        ),
        quickChapter(
            id = "micro_vibrio_pseudo_spirochetes",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 6,
            titleEn = "Vibrio, Pseudomonas, Haemophilus, Corynebacterium & Spirochetes",
            titleHi = "वाइब्रियो, स्यूडोमोनास, हीमोफिलस, डिप्थीरिया एवं स्पाइरोकीट्स",
            summaryEn = "Vibrio cholerae (comma-shaped, darting motility, Alkaline Peptone Water, TCBS), Pseudomonas aeruginosa (Pyocyanin, Oxidase+), Haemophilus influenzae (X & V factors, Satellitism), Corynebacterium diphtheriae (Albert stain metachromatic granules, Potassium Tellurite, Elek's gel test), Treponema pallidum (Dark ground, VDRL/RPR/TPHA), Leptospira.",
            summaryHi = "वाइब्रियो कॉलरी (TCBS, डार्टिंग मोटिलिटी), स्यूडोमोनास (पायोसायनिन), हीमोफिलस (X व V फैक्टर), डिप्थीरिया (अल्बर्ट स्टेन) एवं सिफलिस (ट्रेपोनिमा पैलिडम)।",
            principleEn = "H. influenzae requires Factor X (Hemin) and Factor V (NAD) — shows Satellitism around S. aureus on Blood Agar. T. pallidum cannot be cultured on artificial media; diagnosed by Dark Ground microscopy and serology.",
            principleHi = "हीमोफिलस इन्फ्लुएंजा को X व V दोनों कारक चाहिए (सैटेलाइटिज्म)। ट्रेपोनिमा पैलिडम की जांच डार्क ग्राउंड माइक्रोस्कोपी व VDRL/TPHA से होती है।",
            procedureEn = "Transport Vibrio in Venkatraman-Ramakrishnan (VR) or Cary-Blair medium, enrich in Alkaline Peptone Water (pH 8.6), plate on TCBS. Perform Albert stain for Corynebacterium Babes-Ernst granules.",
            procedureHi = "वाइब्रियो के लिए एल्कलाइन पेप्टोन वाटर व TCBS और डिप्थीरिया के लिए अल्बर्ट स्टेन व लोफ्लर सीरम स्लोप उपयोग करें।",
            topicPairs = listOf(
                Triple("Vibrio, Pseudomonas & Haemophilus", "वाइब्रियो, स्यूडोमोनास एवं हीमोफिलस", listOf("Vibrio: String test+, Oxidase+, TCBS yellow" to "वाइब्रियो: स्ट्रिंग टेस्ट+, TCBS पीला", "Haemophilus: Satellitism on Blood Agar (X & V)" to "हीमोफिलस: सैटेलाइटिज्म (X व V फैक्टर)")),
                Triple("Corynebacterium & Spirochetes", "कोरिनेबैक्टीरियम एवं स्पाइरोकीट्स", listOf("C. diphtheriae: Chinese letter, Albert stain, Elek's test" to "डिप्थीरिया: अल्बर्ट स्टेन, एलेक टेस्ट", "Treponema pallidum: VDRL/RPR (Non-treponemal) & TPHA/FTA-ABS" to "सिफलिस: VDRL/RPR तथा TPHA/FTA-ABS"))
            ),
            hyEn = listOf("C. diphtheriae shows green bacilli with bluish-black metachromatic (Babes-Ernst) granules on Albert stain.", "Elek's gel precipitation test detects Diphtheria toxin.", "VDRL/RPR are screening tests for Syphilis (monitor treatment); TPHA/FTA-ABS are specific confirmatory tests."),
            hyHi = listOf("अल्बर्ट स्टेन में डिप्थीरिया के हरे बैसिलाई पर नीले-काले मेटाक्रोमेटिक कण दिखते हैं।", "सिफलिस में VDRL स्क्रीनिंग टेस्ट और TPHA कन्फर्मेटरी टेस्ट है।"),
            revEn = listOf("Alkaline Peptone Water (pH 8.6) = Enrichment medium for Vibrio cholerae.", "Pseudomonas grows at 42 C and produces grape-like odor."),
            revHi = listOf("एल्कलाइन पेप्टोन वाटर वाइब्रियो के लिए एनरिचमेंट माध्यम है।")
        ),
        quickChapter(
            id = "micro_mycobacteria_anaerobes",
            subjectId = "medical_microbiology",
            unitName = "Unit 2: Systematic Bacteriology",
            order = 7,
            titleEn = "Mycobacteria (TB & Leprosy), Bacillus & Clostridium (Anaerobes)",
            titleHi = "माइकोबैक्टीरिया (टीबी व कुष्ठ), बैसिलस एवं क्लॉस्ट्रिडियम (अवायवीय)",
            summaryEn = "Mycobacterium tuberculosis (ZN stain, Auramine-Rhodamine LED, LJ medium, MGIT 960, CBNAAT/GeneXpert, NTEP grading), M. leprae (Slit skin smear, 5% H2SO4, BI/MI), Bacillus anthracis (Medusa head, McFadyean), Clostridium tetani (drumstick spores), C. perfringens (Nagler reaction, Stormy clot), and Robertson Cooked Meat (RCM) broth.",
            summaryHi = "टीबी (ZN स्टेन, LJ, MGIT, CBNAAT/जीनएक्सपर्ट), कुष्ठ (5% H2SO4), एंथ्रेक्स एवं क्लॉस्ट्रिडियम (टेटनस, गैस गैंग्रीन व RCM ब्रॉथ)।",
            principleEn = "CBNAAT (GeneXpert MTB/RIF) uses real-time PCR to detect M. tuberculosis DNA and Rifampicin resistance (rpoB gene mutation) within 2 hours. Nagler reaction detects C. perfringens alpha-toxin (lecithinase).",
            principleHi = "CBNAAT (जीनएक्सपर्ट) 2 घंटे में टीबी और रिफाम्पिसिन प्रतिरोध (rpoB जीन) का पता लगाता है। नैगलर अभिक्रिया क्लॉस्ट्रिडियम परफ्रिन्जेन्स की पहचान करती है।",
            procedureEn = "Grade sputum ZN smear per NTEP (Scanty, 1+, 2+, 3+). Decontaminate sputum via Petroff's 4% NaOH or NALC-NaOH method before LJ/MGIT culture. Incubate anaerobes in McIntosh-Fildes jar or GasPak.",
            procedureHi = "NTEP के अनुसार बलगम ZN स्मीयर की ग्रेडिंग (1+, 2+, 3+) करें। अवायवीय कल्चर के लिए RCM ब्रॉथ व गैसपैक जार उपयोग करें।",
            topicPairs = listOf(
                Triple("M. tuberculosis & NTEP Diagnostics", "माइकोबैक्टीरियम ट्यूबरकुलोसिस एवं NTEP निदान", listOf("ZN Stain (20% H2SO4) & Auramine-O Fluorescence" to "ZN स्टेन (20% H2SO4) व ऑरामीन-O", "CBNAAT / Truenat (rpoB Rifampicin resistance), MGIT 960" to "CBNAAT / ट्रूनेट एवं MGIT 960 लिक्विड कल्चर")),
                Triple("Bacillus & Anaerobes (Clostridium)", "बैसिलस एवं क्लॉस्ट्रिडियम (अवायवीय)", listOf("B. anthracis: Bamboo stick, Medusa head, String of pearls" to "एंथ्रेक्स: बैम्बू स्टिक व मेडुसा हेड कॉलोनी", "C. tetani (Drumstick); C. perfringens (Nagler+, RCM pink)" to "C. टिटैनी (ड्रमस्टिक); C. परफ्रिन्जेन्स (नैगलर+)"))
            ),
            headers = listOf("NTEP ZN Grade", "AFB Count Observed", "Fields Examined"),
            rows = listOf(
                ComparisonTableRow("Scanty", "1 - 9 AFB per 100 oil immersion fields", "100 OIF"),
                ComparisonTableRow("1+", "10 - 99 AFB per 100 oil immersion fields", "100 OIF"),
                ComparisonTableRow("2+", "1 - 10 AFB per field", "50 OIF"),
                ComparisonTableRow("3+", "> 10 AFB per field", "20 OIF")
            ),
            hyEn = listOf("CBNAAT / GeneXpert detects M. tuberculosis + rpoB Rifampicin resistance in ~2 hours.", "M. leprae is stained with 5% H2SO4 and cannot be grown on artificial culture media (grows in Nine-banded armadillo / mouse footpad).", "RCM broth turns pink with saccharolytic C. perfringens and black with proteolytic C. tetani."),
            hyHi = listOf("CBNAAT 2 घंटे में टीबी व रिफाम्पिसिन प्रतिरोध जांचता है।", "कुष्ठ जीवाणु कृत्रिम माध्यम में नहीं उगता (आर्माडिलो में उगता है)।"),
            revEn = listOf("C. tetani = Terminal spherical 'Drumstick' spores.", "M. tuberculosis LJ colonies = Rough, Tough & Buff (eugonic)."),
            revHi = listOf("LJ माध्यम पर TB कॉलोनी रफ, टफ व बफ होती हैं।")
        ),
        quickChapter(
            id = "micro_virology_general",
            subjectId = "medical_microbiology",
            unitName = "Unit 3: Virology",
            order = 8,
            titleEn = "General Virology, Cultivation & Diagnostic Methods",
            titleHi = "सामान्य विषाणु विज्ञान, संवर्धन एवं निदान विधियां",
            summaryEn = "Viral structure (capsid, envelope, DNA vs RNA viruses), replication cycle, inclusion bodies (Negri, Guarnieri, Owl's eye, Cowdry A), cultivation (embryonated eggs, cell lines), cytopathic effects (CPE), and molecular diagnostics (RT-PCR, ELISA).",
            summaryHi = "विषाणु संरचना (DNA बनाम RNA), प्रतिकृति, इन्क्लूजन बॉडीज (नेग्री, आउल्स आई), अंडे व सेल लाइन कल्चर एवं RT-PCR/ELISA निदान।",
            principleEn = "Viruses are obligate intracellular parasites containing either DNA or RNA (never both). Enveloped viruses are ether-sensitive; non-enveloped viruses (Picornavirus, Parvovirus, Adenovirus) are ether-resistant.",
            principleHi = "विषाणु अनिवार्य अंतःकोशिकीय परजीवी हैं जिनमें केवल DNA या केवल RNA होता है।",
            procedureEn = "Collect respiratory swabs in Viral Transport Medium (VTM) at 2-8 C. Identify viruses via Antigen/Antibody ELISA, Real-Time RT-PCR, Hemadsorption, or specific Inclusion Bodies.",
            procedureHi = "स्वैब को वायरल ट्रांसपोर्ट मीडियम (VTM) में 2-8 C पर भेजें तथा RT-PCR या ELISA से जांच करें।",
            topicPairs = listOf(
                Triple("DNA vs RNA Viruses & Inclusion Bodies", "DNA बनाम RNA विषाणु एवं इन्क्लूजन बॉडीज", listOf("All DNA viruses are dsDNA except Parvovirus (ssDNA)" to "पार्वोवायरस को छोड़कर सभी DNA वायरस dsDNA हैं", "Negri = Rabies; Owl's Eye = CMV; Guarnieri = Smallpox" to "नेग्री = रेबीज; आउल्स आई = CMV")),
                Triple("Viral Transport & Lab Diagnosis", "वायरल ट्रांसपोर्ट एवं प्रयोगशाला निदान", listOf("VTM (2-8 C), Primary/Diploid/Continuous Cell Lines" to "VTM (2-8 C) एवं सेल लाइन कल्चर", "ELISA, Rapid ICT, Real-Time RT-PCR" to "ELISA, रैपिड ICT एवं रियल-टाइम RT-PCR"))
            ),
            hyEn = listOf("All RNA viruses are ssRNA except Reovirus/Rotavirus (dsRNA).", "Negri bodies (intracytoplasmic) in hippocampus/Purkinje cells are diagnostic of Rabies.", "Owl's eye intranuclear inclusion body is characteristic of Cytomegalovirus (CMV)."),
            hyHi = listOf("रोटावायरस (Reovirus) को छोड़कर सभी RNA वायरस सिंगल-स्ट्रैंडेड होते हैं।", "नेग्री बॉडीज रेबीज और आउल्स आई इन्क्लूजन CMV की पहचान हैं।"),
            revEn = listOf("Largest virus = Poxvirus; Smallest virus = Parvovirus.", "VTM contains Hank's balanced salt solution, BSA, antibiotics & antifungals."),
            revHi = listOf("सबसे बड़ा वायरस पॉक्सवायरस और सबसे छोटा पार्वोवायरस है।")
        ),
        quickChapter(
            id = "micro_hiv_hepatitis",
            subjectId = "medical_microbiology",
            unitName = "Unit 3: Virology",
            order = 9,
            titleEn = "HIV, Hepatitis Viruses (HAV-HEV) & Viral Hemorrhagic Fevers",
            titleHi = "एचआईवी (HIV), हेपेटाइटिस विषाणु (A-E) एवं डेंगू/चिकनगुनिया",
            summaryEn = "HIV structure (gp120, gp41, p24, Reverse Transcriptase), NACO 3-test HIV screening strategy (Strategy III), CD4 count, Viral Load, Hepatitis B markers (HBsAg, Anti-HBs, HBeAg, Anti-HBc IgM/IgG), HCV, Dengue (NS1 Day 1-5, IgM >Day 5), and SARS-CoV-2 RT-PCR.",
            summaryHi = "HIV (gp120, p24, NACO 3-टेस्ट रणनीति, CD4), हेपेटाइटिस B मार्कर (HBsAg, HBeAg, Anti-HBc), HCV तथा डेंगू (NS1 व IgM)।",
            principleEn = "HIV is an enveloped ssRNA retrovirus infecting CD4+ T-helper cells via gp120. NACO Strategy III confirms asymptomatic HIV using 3 different assays with distinct antigens/principles. Dengue NS1 is positive Days 1-5; IgM appears from Day 5.",
            principleHi = "HIV रेट्रोवायरस gp120 द्वारा CD4+ कोशिकाओं को संक्रमित करता है। NACO रणनीति III में 3 भिन्न किटों से पुष्टि होती है। डेंगू NS1 पहले 1-5 दिन में पॉजिटिव आता है।",
            procedureEn = "Screen blood donors for HIV (1&2), HBsAg, Anti-HCV (plus Syphilis & Malaria). Interpret HBV panel carefully: HBsAg+ & Anti-HBc IgM+ = Acute HBV; Isolated Anti-HBs+ = Vaccinated.",
            procedureHi = "रक्तदाता की HIV, HBsAg व HCV जांच अनिवार्य है। हेपेटाइटिस B मार्कर पैनल से तीव्र, क्रॉनिक या टीकाकरण स्थिति समझें।",
            topicPairs = listOf(
                Triple("HIV Structure & NACO Testing Strategy", "HIV संरचना एवं NACO जांच रणनीति", listOf("Window Period: p24 antigen & RNA PCR detect earliest" to "विंडो पीरियड: p24 व RNA PCR सबसे पहले पकड़ते हैं", "NACO Strategy III (3 different principle/antigen kits)" to "NACO रणनीति III (3 अलग सिद्धांत की किट)")),
                Triple("Hepatitis B Serology & Dengue", "हेपेटाइटिस B सीरोलॉजी एवं डेंगू", listOf("HBV is the ONLY DNA Hepatitis virus (Hepadnaviridae)" to "HBV एकमात्र DNA हेपेटाइटिस वायरस है", "Dengue: NS1 (Day 1-5) -> IgM (Day 5+) -> IgG" to "डेंगू: NS1 (दिन 1-5) -> IgM (दिन 5+)"))
            ),
            headers = listOf("HBV Marker", "Clinical Interpretation", "Significance"),
            rows = listOf(
                ComparisonTableRow("HBsAg", "First marker to appear (>6 mo = Chronic)", "Active HBV infection"),
                ComparisonTableRow("HBeAg", "Active viral replication", "High infectivity"),
                ComparisonTableRow("Anti-HBc IgM", "Acute infection / Window period marker", "Best marker in core window"),
                ComparisonTableRow("Anti-HBs alone", "Immunity after Hepatitis B Vaccine", "Protective antibody")
            ),
            hyEn = listOf("Hepatitis B (HBV) is the ONLY DNA hepatitis virus; HAV, HCV, HDV, HEV are RNA viruses.", "Anti-HBc IgM is the ONLY positive marker during the HBV 'Window Period'.", "Dengue NS1 antigen is tested in Days 1-5 of fever; IgM MAC-ELISA after Day 5."),
            hyHi = listOf("हेपेटाइटिस B एकमात्र DNA हेपेटाइटिस विषाणु है।", "डेंगू में बुखार के पहले 5 दिन NS1 एंटीजन और 5 दिन बाद IgM जांचते हैं।"),
            revEn = listOf("HAV & HEV = Feco-oral transmission (HEV severe in pregnancy).", "HIV confirmatory gold standard = Western Blot / HIV RNA PCR; NACO uses 3 rapid/ELISA kits."),
            revHi = listOf("HAV और HEV दूषित जल/भोजन से फैलते हैं।")
        ),
        quickChapter(
            id = "micro_mycology",
            subjectId = "medical_microbiology",
            unitName = "Unit 4: Medical Mycology",
            order = 10,
            titleEn = "Medical Mycology (KOH Mount, SDA, Yeasts & Molds)",
            titleHi = "मेडिकल माइकोलॉजी (KOH माउंट, SDA, यीस्ट एवं फफूंद)",
            summaryEn = "Fungal classification (Yeasts, Molds, Dimorphic fungi), 10% KOH mount (skin/hair) vs 20-40% KOH (nails), Lactophenol Cotton Blue (LPCB), Sabouraud Dextrose Agar (SDA, pH 5.6), Candida albicans (Germ Tube test / Reynold-Braude), Cryptococcus neoformans (India Ink capsule), Aspergillus (acute 45 deg branching), and Mucor (broad aseptate 90 deg).",
            summaryHi = "कवक वर्गीकरण, KOH माउंट (10% व 20-40%), LPCB, SDA (pH 5.6), कैंडिडा (जर्म ट्यूब टेस्ट), क्रिप्टोकोकस (इंडिया इंक), एस्परजिलस एवं म्यूकर।",
            principleEn = "KOH dissolves keratin in skin/nail scrapings while chitin-rich fungal walls remain intact. SDA uses high sugar (4% dextrose) and acidic pH (5.6) to inhibit bacteria and grow fungi.",
            principleHi = "KOH त्वचा/नाखून के केराटिन को घोल देता है जबकि कवक की काइटिन भित्ति सुरक्षित रहती है। SDA का अम्लीय pH (5.6) जीवाणुओं को रोकता है।",
            procedureEn = "Prepare 10% KOH wet mount for skin/hair, LPCB tease mount for molds, India Ink for CSF Cryptococcus, and Germ Tube test (human serum at 37 C for 2 hr) for Candida albicans.",
            procedureHi = "त्वचा हेतु 10% KOH, फफूंद हेतु LPCB, CSF क्रिप्टोकोकस हेतु इंडिया इंक व कैंडिडा हेतु जर्म ट्यूब टेस्ट करें।",
            topicPairs = listOf(
                Triple("Lab Methods: KOH, LPCB, SDA & Special Stains", "प्रयोगशाला विधियां: KOH, LPCB एवं SDA", listOf("SDA pH 5.6 (4% Dextrose, 1% Peptone, 2% Agar)" to "SDA pH 5.6 (डेक्सट्रोज, पेप्टोन, अगर)", "Special stains: GMS (black), PAS (magenta), Calcofluor white" to "विशेष स्टेन: GMS, PAS, कैल्कोफ्लोर व्हाइट")),
                Triple("Clinically Important Fungi", "प्रमुख रोगजनक कवक", listOf("Candida albicans: Germ Tube+, Chlamydospores on Cornmeal" to "कैंडिडा एल्बिकैन्स: जर्म ट्यूब पॉजिटिव", "Aspergillus (Septate 45 deg) vs Mucor (Aseptate 90 deg)" to "एस्परजिलस (45 डिग्री सेप्टेट) बनाम म्यूकर (90 डिग्री एसेप्टेट)"))
            ),
            hyEn = listOf("Germ Tube test (Reynolds-Braude phenomenon) identifies Candida albicans within 2 hours.", "Cryptococcus neoformans shows refractile halo capsule in CSF on India Ink / Nigrosin mount.", "Dimorphic fungi (Histoplasma, Sporothrix, Blastomyces): Mold at 25 C (Cold), Yeast at 37 C (Body)."),
            hyHi = listOf("जर्म ट्यूब टेस्ट से कैंडिडा एल्बिकैन्स की पहचान होती है।", "डाइमॉर्फिक कवक 25 C पर मोल्ड और 37 C पर यीस्ट रूप में उगते हैं।"),
            revEn = listOf("SDA pH = 5.6; Cycloheximide inhibits saprophytic molds.", "Dermatophytes: Trichophyton, Microsporum, Epidermophyton."),
            revHi = listOf("SDA का pH 5.6 होता है।")
        ),
        quickChapter(
            id = "micro_protozoa_malaria",
            subjectId = "medical_microbiology",
            unitName = "Unit 5: Medical Parasitology",
            order = 11,
            titleEn = "Blood & Intestinal Protozoa (Malaria, Leishmania, Entamoeba, Giardia)",
            titleHi = "रक्त एवं आंत के प्रोटोजोआ (मलेरिया, कालाजार, अमीबा, जियार्डिया)",
            summaryEn = "Plasmodium vivax, P. falciparum (banana/crescent gametocytes, Maurers clefts, multiple rings), P. malariae, P. ovale; Thick (detection) & Thin (species) smears, JSB/Giemsa stain, Rapid Malaria Antigen (HRP-2, pLDH), Leishmania donovani (LD bodies, rK39), Entamoeba histolytica (RBC-ingesting trophozoite, 4-nucleated cyst), Giardia lamblia (falling leaf motility, pear-shaped).",
            summaryHi = "मलेरिया परजीवी (P. वाइवैक्स, P. फाल्सीपेरम के केले जैसे गैमेटोसाइट), मोटी/पतली स्मीयर, HRP-2/pLDH कार्ड, कालाजार (LD बॉडीज), अमीबा व जियार्डिया।",
            principleEn = "Thick blood smear concentrates blood 20-30x for parasite detection (dehemoglobinized); Thin smear fixes RBCs in methanol for species identification. HRP-2 is specific to P. falciparum; pLDH detects all species.",
            principleHi = "मोटी स्मीयर परजीवी खोजने और पतली स्मीयर प्रजाति पहचानने के काम आती है। HRP-2 केवल P. फाल्सीपेरम के लिए विशिष्ट है।",
            procedureEn = "Prepare paired thick & thin smears at peak fever, stain with Giemsa/JSB/Leishman. Examine fresh warm stool in saline & iodine wet mounts for trophozoites and cysts.",
            procedureHi = "तेज बुखार पर मोटी व पतली रक्त स्मीयर बनाकर गिम्सा/JSB स्टेन करें। ताजे मल की सलाइन व आयोडीन माउंट से जांच करें।",
            topicPairs = listOf(
                Triple("Malaria Parasites & Lab Diagnosis", "मलेरिया परजीवी एवं प्रयोगशाला निदान", listOf("P. vivax: Schuffner's dots, enlarged RBC, amoeboid ring" to "P. वाइवैक्स: शुफनर डॉट्स, बड़ा RBC", "P. falciparum: Accole/Multiple rings, Banana gametocyte, HRP-2" to "P. फाल्सीपेरम: बनाना गैमेटोसाइट, HRP-2 कार्ड")),
                Triple("Leishmania, Entamoeba & Giardia", "लीशमैनिया, एंटअमीबा एवं जियार्डिया", listOf("Leishmania donovani: Amastigote (LD bodies), Sandfly vector" to "कालाजार: LD बॉडीज, सैंडफ्लाई वाहक", "Giardia: Falling leaf motility; E. histolytica: 4-nucleated cyst" to "जियार्डिया: फॉलिंग लीफ मोटिलिटी; अमीबा: 4-केंद्रकीय सिस्ट"))
            ),
            headers = listOf("Feature", "Plasmodium vivax", "Plasmodium falciparum"),
            rows = listOf(
                ComparisonTableRow("Infected RBC Size", "Enlarged, pale", "Normal size"),
                ComparisonTableRow("Stippling / Dots", "Schuffner's dots", "Maurer's clefts"),
                ComparisonTableRow("Gametocyte Shape", "Spherical / Round", "Crescent / Banana shaped"),
                ComparisonTableRow("Rapid Antigen", "Pan-pLDH / Pv-pLDH", "Pf-HRP-2 + Pan-pLDH")
            ),
            hyEn = listOf("Banana/Crescent-shaped gametocytes are pathognomonic of Plasmodium falciparum.", "Infective stage of Malaria to humans = Sporozoite (via Female Anopheles mosquito).", "Infective stage of Entamoeba histolytica = Quadrinucleated (4-nuclei) mature cyst."),
            hyHi = listOf("केले के आकार के गैमेटोसाइट P. फाल्सीपेरम की पहचान हैं।", "मलेरिया की संक्रामक अवस्था स्पोरोजोइट (मादा एनोफिलीज द्वारा) है।"),
            revEn = listOf("Kala-azar vector = Sandfly (Phlebotomus argentipes); Rapid test = rK39.", "Trichomonas vaginalis shows jerky/twitching motility in wet mount."),
            revHi = listOf("कालाजार का वाहक सैंडफ्लाई और रैपिड टेस्ट rK39 है।")
        ),
        quickChapter(
            id = "micro_helminths",
            subjectId = "medical_microbiology",
            unitName = "Unit 5: Medical Parasitology",
            order = 12,
            titleEn = "Helminthology (Cestodes, Trematodes, Nematodes & Microfilaria)",
            titleHi = "कृमि विज्ञान (सेस्टोड्स, ट्रेमाटोड्स, निमेटोड्स एवं माइक्रोफाइलेरिया)",
            summaryEn = "Taenia solium/saginata, Echinococcus granulosus (Hydatid cyst), Hymenolepis nana (smallest tapeworm), Ascaris lumbricoides (bile-stained mammillated egg), Ancylostoma duodenale (hookworm, non-bile stained), Enterobius vermicularis (pinworm, NIH swab, plano-convex egg), Trichuris trichiura (barrel-shaped), and Wuchereria bancrofti (sheathed microfilaria, nocturnal periodicity).",
            summaryHi = "टीनिया, हाइडैटिड सिस्ट, एस्केरिस, हुकवर्म, पिनवर्म (NIH स्वैब), ट्राइक्यूरिस (बैरल अंडा) तथा फाइलेरिया (वुचेरेरिया बैनक्रॉफ्टी)।",
            principleEn = "Bile-stained eggs (brown in saline) remember 'T-A-T': Trichuris, Ascaris, Taenia. Non-bile stained eggs (colorless) remember 'N-E-H-A': Necator, Enterobius, H. nana, Ancylostoma.",
            principleHi = "बाइल-स्टेड अंडे (T-A-T): ट्राइक्यूरिस, एस्केरिस, टीनिया। नॉन-बाइल स्टेंड (N-E-H-A): हुकवर्म, पिनवर्म, H. नाना।",
            procedureEn = "Perform Formol-Ether sedimentation or Saturated Salt flotation for stool ova. Collect nocturnal peripheral blood (10 PM - 2 AM) or perform DEC provocation test for Wuchereria bancrofti microfilaria.",
            procedureHi = "मल अंडों हेतु फॉर्मोल-ईथर या सॉल्ट फ्लोटेशन करें। फाइलेरिया हेतु रात 10 से 2 बजे के बीच रक्त स्मीयर बनाएं।",
            topicPairs = listOf(
                Triple("Diagnostic Stool Eggs & Concentration", "मल में कृमि अंडे एवं कंसंट्रेशन विधियां", listOf("Ascaris (Mammillated), Trichuris (Barrel with mucus plugs)" to "एस्केरिस व ट्राइक्यूरिस (बैरल आकार)", "Enterobius: Plano-convex egg on Scotch tape / NIH swab" to "पिनवर्म: NIH स्वैब पर प्लानो-कॉन्वेक्स अंडा")),
                Triple("Tissue Helminths & Filariasis", "ऊतक कृमि एवं फाइलेरियासिस", listOf("Wuchereria bancrofti: Sheathed, tail tip free of nuclei" to "वुचेरेरिया: शीथ युक्त, पूंछ के सिरे पर केंद्रक नहीं", "Brugia malayi: Two terminal nuclei at tail tip" to "ब्रुगिया मलाई: पूंछ पर दो अलग केंद्रक"))
            ),
            hyEn = listOf("Wuchereria bancrofti microfilaria has a hyaline sheath and tail tip FREE of nuclei; vector is Culex mosquito.", "Enterobius vermicularis (Pinworm) is diagnosed by cellophane tape / NIH perianal swab in early morning.", "Bile-stained stool eggs mnemonic: T-A-T (Trichuris, Ascaris, Taenia)."),
            hyHi = listOf("वुचेरेरिया बैनक्रॉफ्टी की पूंछ का सिरा केंद्रक-रहित होता है (वाहक: क्यूलेक्स मच्छर)।", "पिनवर्म की जांच सुबह NIH पेरीएनल स्वैब से होती है।"),
            revEn = listOf("Hookworm eggs float in saturated salt solution; Taenia & unfertilized Ascaris eggs do NOT float.", "Hymenolepis nana is the smallest tapeworm infecting humans."),
            revHi = listOf("H. नाना मानव को संक्रमित करने वाला सबसे छोटा फीताकृमि है।")
        ),
        quickChapter(
            id = "micro_hai_clinical_specimens",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 13,
            titleEn = "Clinical Specimen Processing (Blood, Urine, Sputum, CSF) & HAI",
            titleHi = "नैदानिक नमूना प्रोसेसिंग (रक्त, मूत्र, बलगम, CSF) एवं HAI",
            summaryEn = "Standard microbiological processing of Blood culture (1:5 to 1:10 blood-to-broth ratio, SPS anticoagulant), Urine culture (Kass criteria >= 10^5 CFU/mL, calibrated 0.001 mL loop), Sputum (Bartlett score), CSF (Meningitis panel), and Hospital-Acquired Infections (CAUTI, CLABSI, VAP, SSI) with Hand Hygiene (WHO 5 Moments).",
            summaryHi = "ब्लड कल्चर (SPS, 1:5-1:10 अनुपात), मूत्र कल्चर (कैस मानदंड >= 10^5 CFU/mL), बलगम, CSF तथा अस्पताल जनित संक्रमण (HAI) व WHO हाथ स्वच्छता।",
            principleEn = "Significant Bacteriuria (Kass Criteria) = >= 10^5 CFU/mL in clean-catch midstream urine using a calibrated 1 uL (0.001 mL) loop (100 colonies = 10^5 CFU/mL).",
            principleHi = "कैस मानदंड के अनुसार 1 uL लूप से >= 100 कॉलोनी (>= 10^5 CFU/mL) सार्थक बैक्टीरियूरिया दर्शाती है।",
            procedureEn = "Aseptically collect 10 mL adult blood into 50-100 mL BHI/TSB with 0.025% SPS before antibiotics. Never refrigerate CSF (kills Neisseria meningitidis & H. influenzae).",
            procedureHi = "एंटीबायोटिक से पहले 10 mL रक्त SPS युक्त ब्रॉथ में लें। CSF को कभी फ्रिज में न रखें।",
            topicPairs = listOf(
                Triple("Specimen Collection & Kass Criteria", "नमूना संग्रहण एवं कैस मानदंड", listOf("Blood culture anticoagulant = SPS (Sodium Polyanethole Sulfonate)" to "ब्लड कल्चर एंटीकोगुलेंट = SPS", "Urine Kass criteria: >= 10^5 CFU/mL on CLED/MacConkey" to "मूत्र कैस मानदंड: >= 10^5 CFU/mL")),
                Triple("HAI Surveillance & Infection Control", "अस्पताल जनित संक्रमण (HAI) एवं नियंत्रण", listOf("HAI occurs >= 48 hours after hospital admission" to "भर्ती के 48 घंटे बाद होने वाला संक्रमण = HAI", "WHO 5 Moments of Hand Hygiene (Alcohol rub 20-30 sec)" to "WHO हाथ स्वच्छता के 5 क्षण"))
            ),
            hyEn = listOf("SPS (Sodium Polyanethole Sulfonate) is the anticoagulant of choice in Blood Culture bottles.", "NEVER refrigerate CSF specimens because N. meningitidis and H. influenzae are cold-sensitive.", "Hospital-Acquired Infection (HAI) develops >= 48 hours after hospital admission."),
            hyHi = listOf("ब्लड कल्चर में SPS एंटीकोगुलेंट उपयोग होता है।", "CSF को फ्रिज में नहीं रखना चाहिए क्योंकि मेनिन्गोकोकस ठंड में नष्ट हो जाता है।"),
            revEn = listOf("1 uL loop x 100 colonies = 10^5 CFU/mL.", "Most common HAI globally = CAUTI (Catheter-associated UTI)."),
            revHi = listOf("सबसे सामान्य अस्पताल जनित संक्रमण CAUTI है।")
        ),
        quickChapter(
            id = "micro_automation_molecular",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 14,
            titleEn = "Automated Microbiology (BacT/ALERT, VITEK 2, MALDI-TOF & PCR)",
            titleHi = "स्वचालित माइक्रोबायोलॉजी (BacT/ALERT, VITEK 2, MALDI-TOF एवं PCR)",
            summaryEn = "Continuous-monitoring automated blood culture (BACTEC fluorescence vs BacT/ALERT colorimetric CO2 sensor), VITEK 2 automated ID & MIC, MALDI-TOF MS ribosomal protein profiling, and Syndromic Multiplex PCR (BioFire/Truenat).",
            summaryHi = "स्वचालित ब्लड कल्चर (BACTEC, BacT/ALERT), VITEK 2, MALDI-TOF मास स्पेक्ट्रोमेट्री तथा मल्टीप्लेक्स PCR।",
            principleEn = "BacT/ALERT detects microbial CO2 production via a colorimetric pH sensor at the bottle base (green -> yellow). MALDI-TOF identifies bacteria/fungi in minutes by ionizing ribosomal proteins and measuring flight time.",
            principleHi = "BacT/ALERT बोतल के तले में CO2 से रंग परिवर्तन (हरा से पीला) मापता है। MALDI-TOF राइबोसोमल प्रोटीन के द्रव्यमान से मिनटों में पहचान करता है।",
            procedureEn = "Load inoculated blood culture bottles within 2 hours; incubate up to 5 days. On positive flag, perform immediate Gram stain, critical value alert, and subculture/VITEK 2 ID-AST.",
            procedureHi = "बोतल को 2 घंटे में मशीन में लोड करें। पॉजिटिव सिग्नल मिलते ही ग्राम स्टेन व सबकल्चर करें।",
            topicPairs = listOf(
                Triple("Automated Blood Culture & ID-AST", "स्वचालित ब्लड कल्चर एवं ID-AST", listOf("BacT/ALERT (Colorimetric) vs BACTEC (Fluorescent)" to "BacT/ALERT (कलरीमेट्रिक) बनाम BACTEC (फ्लोरोसेंट)", "VITEK 2 provides rapid ID + quantitative MIC" to "VITEK 2 तेज पहचान व MIC देता है")),
                Triple("MALDI-TOF MS & Molecular Microbiology", "MALDI-TOF एवं मॉलिक्यूलर माइक्रोबायोलॉजी", listOf("MALDI-TOF: Matrix-Assisted Laser Desorption Ionization" to "MALDI-TOF: लेजर आधारित प्रोटीन पहचान", "Truenat / CBNAAT / Real-time Multiplex PCR" to "ट्रूनेट / CBNAAT एवं रियल-टाइम PCR"))
            ),
            hyEn = listOf("BacT/ALERT uses a colorimetric CO2 sensor; BACTEC uses a fluorescent CO2 sensor.", "MALDI-TOF MS identifies bacteria in <5 minutes from a single colony using ribosomal protein spectra."),
            hyHi = listOf("BacT/ALERT में कलरीमेट्रिक और BACTEC में फ्लोरोसेंट CO2 सेंसर होता है।"),
            revEn = listOf("Standard automated blood culture incubation = 5 days.", "Automated MIC testing gives exact Minimum Inhibitory Concentration in ug/mL."),
            revHi = listOf("स्वचालित ब्लड कल्चर सामान्यतः 5 दिन तक इनक्यूबेट होता है।")
        ),
        quickChapter(
            id = "micro_water_milk_air",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 15,
            titleEn = "Bacteriology of Water, Milk & Air (OT Surveillance)",
            titleHi = "जल, दूध एवं वायु (OT निगरानी) का जीवाणु परीक्षण",
            summaryEn = "Presumptive Coliform Count (MPN — Most Probable Number using MacConkey broth), Eijkman test (44 C thermotolerant E. coli), Membrane Filtration, Milk Pasteurization (Holder vs Flash) & Phosphatase/Methylene Blue Reductase test (MBRT), and OT Air sampling (Settle Plate 1/1/1 rule & Slit Sampler).",
            summaryHi = "जल का MPN (प्रिजम्प्टिव कॉलीफॉर्म काउंट), आइकमैन टेस्ट (44 C), दूध का पाश्चुरीकरण (फॉस्फेटेज व MBRT टेस्ट) एवं OT वायु जांच (सेटल प्लेट 1/1/1 नियम)।",
            principleEn = "E. coli is the primary indicator of recent fecal pollution of water. Phosphatase enzyme is destroyed by adequate milk pasteurization (negative phosphatase = safe milk).",
            principleHi = "जल में हाल के मल प्रदूषण का सर्वोत्तम सूचक E. coli है। दूध के सही पाश्चुरीकरण की जांच फॉस्फेटेज टेस्ट (निगेटिव) से होती है।",
            procedureEn = "Collect chlorinated water in bottles containing Sodium Thiosulfate (neutralizes chlorine). Perform Settle Plate OT surveillance using 1/1/1 rule (1 meter from floor, 1 meter from wall, 1 hour exposure).",
            procedureHi = "क्लोरीनयुक्त जल हेतु सोडियम थायोसल्फेट युक्त बोतल उपयोग करें। OT में 1/1/1 नियम से सेटल प्लेट रखें।",
            topicPairs = listOf(
                Triple("Water & Milk Microbiology", "जल एवं दूध का सूक्ष्मजीव परीक्षण", listOf("Water: MPN test, Eijkman test (44 C), Sodium thiosulfate" to "जल: MPN, आइकमैन टेस्ट, सोडियम थायोसल्फेट", "Milk: Holder (63 C 30m), Flash (72 C 15s), Phosphatase test" to "दूध: होल्डर/फ्लैश पाश्चुरीकरण एवं फॉस्फेटेज टेस्ट")),
                Triple("OT Air Surveillance", "ऑपरेशन थिएटर वायु निगरानी", listOf("Settle Plate (Passive): 1/1/1 rule on Blood Agar" to "सेटल प्लेट: 1/1/1 नियम", "Slit Air Sampler (Active): CFU per cubic meter" to "स्लिट एयर सैंपलर (सक्रिय जांच)"))
            ),
            hyEn = listOf("Sodium Thiosulfate is added to water sample bottles to neutralize residual chlorine.", "Phosphatase test checks efficiency of milk pasteurization (Negative = properly pasteurized).", "Eijkman test at 44 C confirms fecal E. coli in water."),
            hyHi = listOf("जल नमूने में क्लोरीन निष्क्रिय करने हेतु सोडियम थायोसल्फेट मिलाते हैं।", "दूध पाश्चुरीकरण की पुष्टि फॉस्फेटेज टेस्ट से होती है।"),
            revEn = listOf("Flash pasteurization = 72 C for 15 seconds; Holder = 63 C for 30 minutes.", "Potable water should have 0 E. coli / 100 mL."),
            revHi = listOf("पीने योग्य जल में 0 E. coli प्रति 100 mL होना चाहिए।")
        ),
        quickChapter(
            id = "micro_vaccines_biosafety",
            subjectId = "medical_microbiology",
            unitName = "Unit 6: Applied Clinical Microbiology",
            order = 16,
            titleEn = "Microbiology Biosafety Cabinets (BSC) & Antimicrobial Stewardship",
            titleHi = "बायोसेफ्टी कैबिनेट (BSC) एवं एंटीमाइक्रोबियल स्टूअर्डशिप",
            summaryEn = "Biosafety Levels (BSL-1 to BSL-4), Biosafety Cabinets (Class I, Class II A2/B2 with HEPA filters 0.3 um 99.97%, Class III glovebox), HEPA filtration, and mechanisms of antimicrobial resistance (ESBL, Carbapenemase/NDM-1, MRSA, VRE).",
            summaryHi = "बायोसेफ्टी लेवल (BSL-1 से BSL-4), बायोसेफ्टी कैबिनेट (क्लास I, II, III), HEPA फिल्टर (0.3 माइक्रोन) एवं एंटीबायोटिक प्रतिरोध (ESBL, MRSA, VRE)।",
            principleEn = "HEPA filters trap 99.97% of airborne particles >= 0.3 um. Class II BSC provides triple protection: personnel, environment, and product (sample) using laminar airflow.",
            principleHi = "HEPA फिल्टर 0.3 माइक्रोन के 99.97% कण रोकता है। क्लास II BSC कर्मियों, पर्यावरण और नमूने तीनों की सुरक्षा करता है।",
            procedureEn = "Process TB sputum & fungal cultures inside Class II BSC (never open bunsen burner inside BSC; keep sash at marked level; wipe with 70% ethanol before/after).",
            procedureHi = "टीबी व कवक नमूनों की जांच क्लास II BSC में करें (अंदर खुली लौ का उपयोग न करें)।",
            topicPairs = listOf(
                Triple("BSL Levels & Biosafety Cabinets", "BSL स्तर एवं बायोसेफ्टी कैबिनेट", listOf("Class II BSC: Personnel + Product + Environment protection" to "क्लास II BSC: कर्मी + नमूना + पर्यावरण सुरक्षा", "BSL-3 = M. tuberculosis; BSL-4 = Ebola/Marburg" to "BSL-3 = टीबी; BSL-4 = इबोला")),
                Triple("Antimicrobial Resistance Phenotypes", "एंटीबायोटिक प्रतिरोध प्रकार", listOf("MRSA (mecA), ESBL (Double Disc Synergy), MBL/NDM-1" to "MRSA, ESBL एवं कार्बापेनेमेज (NDM-1)", "VRE (Vancomycin-Resistant Enterococci)" to "VRE (वैंकोमाइसिन प्रतिरोधी एंटरोकोकाई)"))
            ),
            hyEn = listOf("HEPA filter efficiency = 99.97% for particles of 0.3 micrometer diameter.", "M. tuberculosis culture is handled in BSL-3 / Class II Biosafety Cabinet.", "Class I BSC protects personnel & environment only (NOT the sample)."),
            hyHi = listOf("HEPA फिल्टर 0.3 माइक्रोन के 99.97% कण छानता है।", "क्लास II BSC कर्मी, नमूने और पर्यावरण तीनों की सुरक्षा करता है।"),
            revEn = listOf("Never use open flame inside a Class II BSC (disrupts laminar flow & damages HEPA).", "Double disc synergy test detects ESBL."),
            revHi = listOf("क्लास II BSC के अंदर खुली लौ उपयोग नहीं करनी चाहिए।")
        )
    )
}
