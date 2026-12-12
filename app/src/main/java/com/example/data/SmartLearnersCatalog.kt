package com.example.data

import com.example.model.AgeGroup
import com.example.model.DragMatchPair
import com.example.model.LearningCard
import com.example.model.LearningLesson
import com.example.model.LearningQuizItem
import com.example.model.LearningSubject
import com.example.model.LessonSpecialTool
import com.example.model.QuizOption
import com.example.model.SpellingChallengeItem
import com.example.ui.theme.BerryPink
import com.example.ui.theme.GrapeViolet
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyPrimary
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.TangerineOrange

object SmartLearnersCatalog {

    val lessons: List<LearningLesson> = listOf(
        // 1. English Vocabulary
        LearningLesson(
            id = "b_english_vocab",
            orderIndex = 1,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "English Vocabulary",
            subtitle = "Synonyms, opposites & power words!",
            iconEmoji = "📚",
            accentColor = SkyPrimary,
            artKey = "book",
            cards = listOf(
                LearningCard("ev_1", "Brave = Courageous", "Opposite: Timid", "Brave means courageous and fearless, like a lion!", false, "lion", 0, SunshineGold, "Example: The brave explorer crossed the river."),
                LearningCard("ev_2", "Giant = Enormous", "Opposite: Tiny", "Giant means very huge or enormous, like an elephant!", false, "elephant", 0, SkyPrimary, "Example: A giant rainbow appeared after rain."),
                LearningCard("ev_3", "Brilliant = Bright", "Opposite: Dull", "Brilliant means very bright or super clever!", false, "star", 0, BerryPink, "Example: You had a brilliant idea!"),
                LearningCard("ev_4", "Swift = Fast", "Opposite: Slow", "Swift means moving very quickly, like a rocket!", false, "rocket", 0, TangerineOrange, "Example: The swift rocket zoomed into space."),
                LearningCard("ev_5", "Ancient = Very Old", "Opposite: Modern", "Ancient means from a very long time ago.", false, "globe", 0, GrapeViolet, "Example: Ancient pyramids still stand today!"),
                LearningCard("ev_6", "Lush = Fresh & Green", "Opposite: Dry", "Lush means full of healthy green trees and plants.", false, "tree", 0, MeadowGreen, "Example: Monkeys live in lush forests.")
            ),
            matchPairs = listOf(
                DragMatchPair("Courageous", "lion", "Brave"),
                DragMatchPair("Enormous", "elephant", "Giant"),
                DragMatchPair("Super Fast", "rocket", "Swift"),
                DragMatchPair("Very Bright", "star", "Brilliant")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("BRAVE", "BR_VE", "A", "lion", "Brave", false, listOf("A", "E", "O", "I")),
                SpellingChallengeItem("GIANT", "GI_NT", "A", "elephant", "Giant", false, listOf("A", "E", "U", "O")),
                SpellingChallengeItem("SWIFT", "SW_FT", "I", "rocket", "Swift", false, listOf("I", "E", "A", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which word means the SAME as 'Enormous'?",
                    spokenPrompt = "Which word means the same as enormous?",
                    artKey = "elephant",
                    options = listOf(QuizOption("Tiny"), QuizOption("Giant"), QuizOption("Slow"), QuizOption("Cold")),
                    correctIndex = 1,
                    hintText = "Think of a huge elephant!"
                ),
                LearningQuizItem(
                    prompt = "What is the OPPOSITE of 'Swift' (fast)?",
                    spokenPrompt = "What is the opposite of swift?",
                    artKey = "rocket",
                    options = listOf(QuizOption("Slow"), QuizOption("Quick"), QuizOption("Bright"), QuizOption("Tall")),
                    correctIndex = 0,
                    hintText = "Like a sleepy turtle!"
                ),
                LearningQuizItem(
                    prompt = "Which word describes a clever and bright idea?",
                    spokenPrompt = "Which word describes a clever and bright idea?",
                    artKey = "star",
                    options = listOf(QuizOption("Dull"), QuizOption("Timid"), QuizOption("Brilliant"), QuizOption("Dry")),
                    correctIndex = 2,
                    hintText = "Shines like a bright star!"
                )
            )
        ),

        // 2. English Spelling Practice
        LearningLesson(
            id = "b_english_spelling",
            orderIndex = 2,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "English Spelling Bee",
            subtitle = "Master tricky school spelling words!",
            iconEmoji = "🐝",
            accentColor = SunshineGold,
            artKey = "butterfly",
            cards = listOf(
                LearningCard("sp_1", "PLANET", "P-L-A-N-E-T", "Planet! P, L, A, N, E, T.", false, "earth", 0, SkyPrimary, "Earth is our home planet!"),
                LearningCard("sp_2", "SCIENCE", "S-C-I-E-N-C-E", "Science! Watch the silent C after S!", false, "atom", 0, GrapeViolet, "Tip: S-C-I then E-N-C-E."),
                LearningCard("sp_3", "RAINBOW", "R-A-I-N-B-O-W", "Rainbow! Rain plus bow makes rainbow!", false, "sun", 0, BerryPink, "Compound word: RAIN + BOW!"),
                LearningCard("sp_4", "FRIEND", "F-R-I-E-N-D", "Friend! I before E in friend!", false, "heart", 0, MeadowGreen, "Tip: Fri-end — a friend to the end!"),
                LearningCard("sp_5", "KNOWLEDGE", "K-N-O-W-L-E-D-G-E", "Knowledge! Starts with a silent K!", false, "book", 0, TangerineOrange, "KNOW + LEDGE = Knowledge!"),
                LearningCard("sp_6", "BUTTERFLY", "B-U-T-T-E-R-F-L-Y", "Butterfly! Double T in butter, plus fly!", false, "butterfly", 0, BerryPink, "BUTTER + FLY = Butterfly!")
            ),
            matchPairs = listOf(
                DragMatchPair("P-L-A-N-E-T", "earth", "Planet"),
                DragMatchPair("S-C-I-E-N-C-E", "atom", "Science"),
                DragMatchPair("F-R-I-E-N-D", "heart", "Friend"),
                DragMatchPair("B-U-T-T-E-R-F-L-Y", "butterfly", "Butterfly")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("FRIEND", "FR_END", "I", "heart", "Friend", false, listOf("I", "E", "A", "O")),
                SpellingChallengeItem("PLANET", "PL_NET", "A", "earth", "Planet", false, listOf("A", "E", "I", "U")),
                SpellingChallengeItem("SCIENCE", "S_IENCE", "C", "atom", "Science", false, listOf("C", "S", "K", "T"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Choose the CORRECT spelling:",
                    spokenPrompt = "Choose the correct spelling of friend.",
                    artKey = "heart",
                    options = listOf(QuizOption("FREIND"), QuizOption("FRIEND"), QuizOption("FREND"), QuizOption("FRIND")),
                    correctIndex = 1,
                    hintText = "Remember: 'I' comes before 'E'!"
                ),
                LearningQuizItem(
                    prompt = "Which spelling is RIGHT?",
                    spokenPrompt = "Which spelling of science is right?",
                    artKey = "atom",
                    options = listOf(QuizOption("SCIENCE"), QuizOption("SIENCE"), QuizOption("SCINCE"), QuizOption("SYENCE")),
                    correctIndex = 0,
                    hintText = "Starts with S-C-I!"
                ),
                LearningQuizItem(
                    prompt = "Which silent letter begins the word '_NOWLEDGE'?",
                    spokenPrompt = "Which silent letter begins the word knowledge?",
                    artKey = "book",
                    options = listOf(QuizOption("G"), QuizOption("P"), QuizOption("K"), QuizOption("W")),
                    correctIndex = 2,
                    hintText = "Think of the word KNOW!"
                )
            )
        ),

        // 3. Sentence Formation
        LearningLesson(
            id = "b_sentence_form",
            orderIndex = 3,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "Sentence Formation",
            subtitle = "Build clear, grammatically correct sentences!",
            iconEmoji = "✍️",
            accentColor = BerryPink,
            artKey = "book",
            cards = listOf(
                LearningCard("sf_1", "Subject + Verb + Object", "The dog chases the ball.", "A complete sentence has a subject, an action verb, and ends with punctuation.", false, "dog", 0, SkyPrimary, "Start with a Capital letter & end with . ? or !"),
                LearningCard("sf_2", "Asking Questions (?)", "Where is the blue rocket?", "Questions begin with Who, What, Where, When, or Why and end with a question mark.", false, "rocket", 0, GrapeViolet, "Always end questions with '?'!"),
                LearningCard("sf_3", "Using 'is' & 'are'", "One apple IS red. Two apples ARE red.", "Use IS for one thing, and ARE for more than one thing.", false, "apple", 0, BerryPink, "Singular = is • Plural = are"),
                LearningCard("sf_4", "Describing Words", "The bright yellow sun shines.", "Adjectives like bright and yellow make sentences colorful!", false, "sun", 0, SunshineGold, "Adjectives describe nouns!"),
                LearningCard("sf_5", "Joining with 'and'", "I like mangoes and grapes.", "Conjunctions like 'and' or 'but' connect two ideas smoothly.", false, "mango", 0, MeadowGreen, "Makes writing flow nicely!")
            ),
            matchPairs = listOf(
                DragMatchPair("Ends a Question", "rocket", "? Mark"),
                DragMatchPair("1 Thing (Singular)", "apple", "IS"),
                DragMatchPair("2+ Things (Plural)", "grapes", "ARE"),
                DragMatchPair("Describing Word", "sun", "Bright")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("VERB", "V_RB", "E", "rocket", "Verb", false, listOf("E", "A", "I", "O")),
                SpellingChallengeItem("NOUN", "NO_N", "U", "book", "Noun", false, listOf("U", "O", "A", "E"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Choose the CORRECT sentence:",
                    spokenPrompt = "Choose the correct sentence.",
                    artKey = "dog",
                    options = listOf(
                        QuizOption("The dog is playing."),
                        QuizOption("dog the playing is"),
                        QuizOption("Playing dog the is."),
                        QuizOption("The dog are playing.")
                    ),
                    correctIndex = 0,
                    hintText = "One dog uses 'is' and starts with a capital letter!"
                ),
                LearningQuizItem(
                    prompt = "Fill in the blank: 'The stars ___ shining brightly.'",
                    spokenPrompt = "Fill in the blank: The stars blank shining brightly.",
                    artKey = "star",
                    options = listOf(QuizOption("is"), QuizOption("are"), QuizOption("am"), QuizOption("was")),
                    correctIndex = 1,
                    hintText = "'Stars' means more than one!"
                ),
                LearningQuizItem(
                    prompt = "Which punctuation belongs at the end: 'What is your name__'",
                    spokenPrompt = "Which punctuation belongs at the end of What is your name?",
                    artKey = "book",
                    options = listOf(QuizOption("."), QuizOption(","), QuizOption("?"), QuizOption("!")),
                    correctIndex = 2,
                    hintText = "It is asking a question!"
                )
            )
        ),

        // 4. Hindi Reading & Writing
        LearningLesson(
            id = "b_hindi_reading",
            orderIndex = 4,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.HINDI,
            title = "Hindi Reading & Matra",
            subtitle = "मात्राएँ और सुंदर हिंदी वाक्य पढ़ना सीखें",
            iconEmoji = "🪔",
            accentColor = TangerineOrange,
            artKey = "sun",
            cards = listOf(
                LearningCard("hr_1", "सूरज (Sun)", "स + ऊ की मात्रा + र + ज = सूरज", "सूरज पूर्व दिशा में उगता है।", true, "sun", 0, SunshineGold, "बड़े ऊ की मात्रा: सू-र-ज!"),
                LearningCard("hr_2", "किताब (Book)", "क + इ की मात्रा + ता + ब = किताब", "किताब हमें नया ज्ञान देती है।", true, "book", 0, SkyPrimary, "छोटी इ की मात्रा: कि-ता-ब!"),
                LearningCard("hr_3", "फूल (Flower)", "फ + ऊ की मात्रा + ल = फूल", "बगीचे में सुंदर फूल खिले हैं।", true, "flower", 0, BerryPink, "फूल खुशबू फैलाते हैं!"),
                LearningCard("hr_4", "पेड़ (Tree)", "प + ए की मात्रा + ड़ = पेड़", "पेड़ हमें ताज़ी हवा और फल देते हैं।", true, "tree", 0, MeadowGreen, "ए की मात्रा: पे-ड़!"),
                LearningCard("hr_5", "पृथ्वी (Earth)", "हमारा नीला ग्रह पृथ्वी", "हम सब पृथ्वी पर रहते हैं।", true, "earth", 0, SkyPrimary, "पृथ्वी को हरा-भरा रखें!")
            ),
            matchPairs = listOf(
                DragMatchPair("सूरज", "sun", "Sun", true),
                DragMatchPair("किताब", "book", "Book", true),
                DragMatchPair("फूल", "flower", "Flower", true),
                DragMatchPair("पेड़", "tree", "Tree", true)
            ),
            spellingItems = listOf(
                SpellingChallengeItem("सूरज", "सू_ज", "र", "sun", "सूरज", true, listOf("र", "ल", "म", "क")),
                SpellingChallengeItem("किताब", "कि_ब", "ता", "book", "किताब", true, listOf("ता", "मा", "पा", "ना"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "'सूरज' किस दिशा में उगता है?",
                    spokenPrompt = "सूरज किस दिशा में उगता है?",
                    isHindi = true,
                    artKey = "sun",
                    options = listOf(QuizOption("पूर्व (East)"), QuizOption("पश्चिम (West)"), QuizOption("उत्तर (North)"), QuizOption("दक्षिण (South)")),
                    correctIndex = 0,
                    hintText = "सुबह पूर्व दिशा से रोशनी आती है!"
                ),
                LearningQuizItem(
                    prompt = "हमें ताज़ी हवा और छाया कौन देता है?",
                    spokenPrompt = "हमें ताज़ी हवा और छाया कौन देता है?",
                    isHindi = true,
                    artKey = "tree",
                    options = listOf(QuizOption("किताब", "book"), QuizOption("पेड़", "tree"), QuizOption("जहाज", "boat"), QuizOption("गेंद", "ball")),
                    correctIndex = 1,
                    hintText = "हरे पत्तों वाला बड़ा पेड़!"
                ),
                LearningQuizItem(
                    prompt = "'किताब' शब्द में पहली मात्रा कौन सी है?",
                    spokenPrompt = "किताब शब्द में पहली मात्रा कौन सी है?",
                    isHindi = true,
                    artKey = "book",
                    options = listOf(QuizOption("आ (ा)"), QuizOption("ऊ (ू)"), QuizOption("इ (ि)"), QuizOption("ओ (ो)")),
                    correctIndex = 2,
                    hintText = "क पर छोटी इ की मात्रा = कि!"
                )
            )
        ),

        // 5. Hindi Word Matching (पर्यायवाची और विलोम)
        LearningLesson(
            id = "b_hindi_matching",
            orderIndex = 5,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.HINDI,
            title = "Hindi Word Matching",
            subtitle = "विलोम (Opposites) और पर्यायवाची शब्द",
            iconEmoji = "🌺",
            accentColor = BerryPink,
            artKey = "flower",
            cards = listOf(
                LearningCard("hm_1", "दिन ↔ रात", "विलोम शब्द (Day ↔ Night)", "दिन का विलोम रात होता है।", true, "moon", 0, GrapeViolet, "दिन में सूरज, रात में चाँद!"),
                LearningCard("hm_2", "बड़ा ↔ छोटा", "विलोम शब्द (Big ↔ Small)", "बड़ा का विलोम छोटा होता है।", true, "elephant", 0, SkyPrimary, "हाथी बड़ा, चींटी छोटी!"),
                LearningCard("hm_3", "सूरज = सूर्य", "पर्यायवाची (Same Meaning)", "सूरज को सूर्य और रवि भी कहते हैं।", true, "sun", 0, SunshineGold, "एक जैसे अर्थ वाले शब्द!"),
                LearningCard("hm_4", "जल = पानी", "पर्यायवाची (Water)", "जल को पानी और नीर भी कहते हैं।", true, "fish", 0, SkyPrimary, "जल ही जीवन है!"),
                LearningCard("hm_5", "मित्र = दोस्त", "पर्यायवाची (Friend)", "मित्र का अर्थ दोस्त या सखा होता है।", true, "heart", 0, BerryPink, "सच्चा मित्र हमेशा साथ देता है!")
            ),
            matchPairs = listOf(
                DragMatchPair("दिन का विलोम", "moon", "रात", true),
                DragMatchPair("सूरज का पर्यायवाची", "sun", "सूर्य", true),
                DragMatchPair("पानी का पर्यायवाची", "fish", "जल", true),
                DragMatchPair("दोस्त का पर्यायवाची", "heart", "मित्र", true)
            ),
            spellingItems = listOf(
                SpellingChallengeItem("रात", "_त", "रा", "moon", "रात", true, listOf("रा", "मा", "ता", "पा")),
                SpellingChallengeItem("जल", "_ल", "ज", "fish", "जल", true, listOf("ज", "क", "फ", "न"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "'दिन' का विलोम शब्द क्या है?",
                    spokenPrompt = "दिन का विलोम शब्द क्या है?",
                    isHindi = true,
                    artKey = "moon",
                    options = listOf(QuizOption("सुबह"), QuizOption("रात"), QuizOption("शाम"), QuizOption("धूप")),
                    correctIndex = 1,
                    hintText = "जब चाँद और तारे निकलते हैं!"
                ),
                LearningQuizItem(
                    prompt = "'पानी' का सही पर्यायवाची चुनें:",
                    spokenPrompt = "पानी का सही पर्यायवाची चुनें।",
                    isHindi = true,
                    artKey = "fish",
                    options = listOf(QuizOption("जल"), QuizOption("आग"), QuizOption("हवा"), QuizOption("पेड़")),
                    correctIndex = 0,
                    hintText = "ज + ल = जल!"
                ),
                LearningQuizItem(
                    prompt = "'बड़ा' का विलोम (उल्टा) शब्द कौन सा है?",
                    spokenPrompt = "बड़ा का विलोम शब्द कौन सा है?",
                    isHindi = true,
                    artKey = "elephant",
                    options = listOf(QuizOption("लंबा"), QuizOption("मोटा"), QuizOption("छोटा"), QuizOption("ऊँचा")),
                    correctIndex = 2,
                    hintText = "बड़ा के बिल्कुल उल्टा!"
                )
            )
        ),

        // 6. Numbers up to 10,000
        LearningLesson(
            id = "b_numbers_10000",
            orderIndex = 6,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Numbers up to 10,000",
            subtitle = "Place value: Ones, Tens, Hundreds, Thousands!",
            iconEmoji = "🏛️",
            accentColor = MeadowGreen,
            artKey = "star",
            cards = listOf(
                LearningCard("n10k_1", "1,000 — One Thousand", "10 Hundreds = 1,000", "One thousand! Four digits: one, zero, zero, zero.", false, "star", 0, MeadowGreen, "Smallest 4-digit number!"),
                LearningCard("n10k_2", "Place Value: 4,528", "4 Thousands • 5 Hundreds • 2 Tens • 8 Ones", "4,528 is four thousand, five hundred and twenty eight!", false, "book", 0, SkyPrimary, "4000 + 500 + 20 + 8 = 4,528"),
                LearningCard("n10k_3", "Comparing Big Numbers", "7,400 > 6,999", "Always compare the Thousands place first! 7,400 is greater than 6,999.", false, "rocket", 0, TangerineOrange, "7 Thousands beats 6 Thousands!"),
                LearningCard("n10k_4", "9,999 + 1 = 10,000", "Ten Thousand!", "Nine thousand nine hundred ninety nine plus one equals ten thousand!", false, "crown", 0, SunshineGold, "First 5-digit number: 10,000!")
            ),
            matchPairs = listOf(
                DragMatchPair("Smallest 4-Digit", "star", "1,000"),
                DragMatchPair("3000 + 400 + 5", "book", "3,405"),
                DragMatchPair("Largest 4-Digit", "rocket", "9,999"),
                DragMatchPair("9,999 + 1", "crown", "10,000")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("THOUSAND", "THO_SAND", "U", "star", "Thousand", false, listOf("U", "O", "A", "E")),
                SpellingChallengeItem("HUNDRED", "H_NDRED", "U", "book", "Hundred", false, listOf("U", "A", "E", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is the place value of 5 in 3,582?",
                    spokenPrompt = "What is the place value of five in three thousand five hundred eighty two?",
                    artKey = "star",
                    options = listOf(QuizOption("50"), QuizOption("500"), QuizOption("5,000"), QuizOption("5")),
                    correctIndex = 1,
                    hintText = "5 is in the Hundreds spot!"
                ),
                LearningQuizItem(
                    prompt = "Which number equals 6,000 + 200 + 40 + 7?",
                    spokenPrompt = "Which number equals six thousand plus two hundred plus forty plus seven?",
                    artKey = "book",
                    options = listOf(QuizOption("6,247"), QuizOption("6,427"), QuizOption("2,647"), QuizOption("6,274")),
                    correctIndex = 0,
                    hintText = "Put each digit in order: 6, 2, 4, 7!"
                ),
                LearningQuizItem(
                    prompt = "What comes right after 9,999?",
                    spokenPrompt = "What comes right after nine thousand nine hundred ninety nine?",
                    artKey = "crown",
                    options = listOf(QuizOption("9,990"), QuizOption("1,000"), QuizOption("10,000"), QuizOption("100,000")),
                    correctIndex = 2,
                    hintText = "Ten Thousand!"
                )
            )
        ),

        // 7. Addition & Subtraction (Multi-Digit)
        LearningLesson(
            id = "b_add_sub_adv",
            orderIndex = 7,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Mental Add & Subtract",
            subtitle = "Fast 2-digit & 3-digit mental math!",
            iconEmoji = "🧮",
            accentColor = TangerineOrange,
            artKey = "rocket",
            cards = listOf(
                LearningCard("asa_1", "45 + 35 = 80", "Add Tens, then Ones!", "40 plus 30 is 70, and 5 plus 5 is 10. 70 plus 10 is 80!", false, "star", 0, MeadowGreen, "Split numbers into easy tens!"),
                LearningCard("asa_2", "125 + 75 = 200", "Friendly 100 Pairs!", "25 plus 75 equals 100! So 125 plus 75 equals 200.", false, "rocket", 0, SkyPrimary, "25 + 75 = 100 is a super shortcut!"),
                LearningCard("asa_3", "100 − 36 = 64", "Subtract Tens then Ones", "100 minus 30 is 70. 70 minus 6 is 64!", false, "balloon", 0, BerryPink, "Check: 64 + 36 = 100!"),
                LearningCard("asa_4", "500 − 150 = 350", "Mental Borrowing Trick", "500 minus 100 is 400. 400 minus 50 is 350!", false, "crown", 0, SunshineGold, "Step-by-step makes big sums easy!")
            ),
            matchPairs = listOf(
                DragMatchPair("45 + 35", "star", "80"),
                DragMatchPair("125 + 75", "rocket", "200"),
                DragMatchPair("100 − 36", "balloon", "64"),
                DragMatchPair("500 − 150", "crown", "350")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("SUM", "S_M", "U", "star", "Sum", false, listOf("U", "A", "O", "E")),
                SpellingChallengeItem("TOTAL", "TO_AL", "T", "rocket", "Total", false, listOf("T", "D", "P", "L"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is 64 + 26?",
                    spokenPrompt = "What is sixty four plus twenty six?",
                    artKey = "star",
                    options = listOf(QuizOption("80"), QuizOption("90"), QuizOption("88"), QuizOption("92")),
                    correctIndex = 1,
                    hintText = "60 + 20 = 80, and 4 + 6 = 10!"
                ),
                LearningQuizItem(
                    prompt = "What is 250 − 80?",
                    spokenPrompt = "What is two hundred fifty minus eighty?",
                    artKey = "rocket",
                    options = listOf(QuizOption("170"), QuizOption("180"), QuizOption("160"), QuizOption("190")),
                    correctIndex = 0,
                    hintText = "250 − 50 = 200, then take away 30 more!"
                ),
                LearningQuizItem(
                    prompt = "What is 340 + 160?",
                    spokenPrompt = "What is three hundred forty plus one hundred sixty?",
                    artKey = "crown",
                    options = listOf(QuizOption("400"), QuizOption("480"), QuizOption("500"), QuizOption("520")),
                    correctIndex = 2,
                    hintText = "40 + 60 = 100, plus 300 + 100!"
                )
            )
        ),

        // 8. Multiplication & Division
        LearningLesson(
            id = "b_mult_div",
            orderIndex = 8,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Multiply & Divide",
            subtitle = "Equal groups & fair sharing superpowers!",
            iconEmoji = "✖️",
            accentColor = GrapeViolet,
            artKey = "star",
            cards = listOf(
                LearningCard("md_1", "4 × 3 = 12", "4 groups of 3 = 12", "Multiplication is super fast repeated addition! Four times three equals twelve.", false, "apple", 0, BerryPink, "3 + 3 + 3 + 3 = 12!"),
                LearningCard("md_2", "6 × 5 = 30", "Skip Count by 5s!", "Six times five equals thirty! 5, 10, 15, 20, 25, 30.", false, "star", 0, SunshineGold, "5-times answers always end in 0 or 5!"),
                LearningCard("md_3", "20 ÷ 4 = 5", "Fair Sharing Division", "Twenty divided by four equals five! Share 20 coins among 4 friends.", false, "balloon", 0, SkyPrimary, "Check: 4 × 5 = 20!"),
                LearningCard("md_4", "36 ÷ 6 = 6", "Inverse of Multiply", "Thirty six divided by six equals six!", false, "rocket", 0, MeadowGreen, "Because 6 × 6 = 36!")
            ),
            matchPairs = listOf(
                DragMatchPair("4 × 3", "apple", "12"),
                DragMatchPair("6 × 5", "star", "30"),
                DragMatchPair("20 ÷ 4", "balloon", "5"),
                DragMatchPair("36 ÷ 6", "rocket", "6")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("TIMES", "TI_ES", "M", "star", "Times", false, listOf("M", "N", "R", "L")),
                SpellingChallengeItem("SHARE", "SH_RE", "A", "apple", "Share", false, listOf("A", "E", "O", "I"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is 7 × 6?",
                    spokenPrompt = "What is seven times six?",
                    artKey = "star",
                    options = listOf(QuizOption("36"), QuizOption("42"), QuizOption("48"), QuizOption("40")),
                    correctIndex = 1,
                    hintText = "6 × 6 is 36, add one more 6!"
                ),
                LearningQuizItem(
                    prompt = "Share 24 apples equally among 4 kids. How many each?",
                    spokenPrompt = "Share twenty four apples equally among four kids. How many each?",
                    artKey = "apple",
                    options = listOf(QuizOption("6"), QuizOption("5"), QuizOption("8"), QuizOption("4")),
                    correctIndex = 0,
                    hintText = "4 times what number equals 24?"
                ),
                LearningQuizItem(
                    prompt = "What is 45 ÷ 5?",
                    spokenPrompt = "What is forty five divided by five?",
                    artKey = "rocket",
                    options = listOf(QuizOption("7"), QuizOption("8"), QuizOption("9"), QuizOption("10")),
                    correctIndex = 2,
                    hintText = "5 × 9 = 45!"
                )
            )
        ),

        // 9. Multiplication Tables 1-20 (Interactive 1-20 Tables Explorer!)
        LearningLesson(
            id = "b_tables_1_20",
            orderIndex = 9,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Tables 1 to 20",
            subtitle = "Interactive voice tables from 1×1 to 20×10!",
            iconEmoji = "📊",
            accentColor = SkyPrimary,
            artKey = "crown",
            specialTool = LessonSpecialTool.TABLES_1_TO_20,
            cards = listOf(
                LearningCard("tb_1", "Table of 2 & 5", "Fastest Tables to Master!", "Count by twos: 2, 4, 6, 8, 10! Tap any table from 1 to 20 below!", false, "star", 0, SkyPrimary, "Every multiple of 2 is an even number!"),
                LearningCard("tb_2", "Table of 9 Magic", "Digits always add up to 9!", "9 times 2 is 18, and 1 plus 8 is 9! 9 times 5 is 45, and 4 plus 5 is 9!", false, "rocket", 0, GrapeViolet, "18 (1+8=9), 27 (2+7=9), 36 (3+6=9)!"),
                LearningCard("tb_3", "Table of 12", "12 = One Dozen!", "Twelve times one is 12, twelve times two is 24, twelve times five is 60!", false, "clock", 0, TangerineOrange, "12 months in a year, 12 hours on a clock!"),
                LearningCard("tb_4", "Table of 15 & 20", "Pro Math Champion!", "Fifteen times four is sixty. Twenty times five is one hundred!", false, "crown", 0, SunshineGold, "20 times any number = double it and add 0!")
            ),
            matchPairs = listOf(
                DragMatchPair("9 × 7", "star", "63"),
                DragMatchPair("12 × 5", "clock", "60"),
                DragMatchPair("15 × 4", "rocket", "60"),
                DragMatchPair("20 × 5", "crown", "100")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("TABLE", "TA_LE", "B", "book", "Table", false, listOf("B", "P", "D", "T")),
                SpellingChallengeItem("DOZEN", "DO_EN", "Z", "clock", "Dozen", false, listOf("Z", "S", "X", "C"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is 12 × 4?",
                    spokenPrompt = "What is twelve times four?",
                    artKey = "clock",
                    options = listOf(QuizOption("36"), QuizOption("48"), QuizOption("44"), QuizOption("52")),
                    correctIndex = 1,
                    hintText = "10 × 4 = 40, plus 2 × 4 = 8!"
                ),
                LearningQuizItem(
                    prompt = "What is 15 × 3?",
                    spokenPrompt = "What is fifteen times three?",
                    artKey = "rocket",
                    options = listOf(QuizOption("45"), QuizOption("35"), QuizOption("55"), QuizOption("40")),
                    correctIndex = 0,
                    hintText = "15 + 15 + 15!"
                ),
                LearningQuizItem(
                    prompt = "What is 19 × 2?",
                    spokenPrompt = "What is nineteen times two?",
                    artKey = "crown",
                    options = listOf(QuizOption("34"), QuizOption("36"), QuizOption("38"), QuizOption("40")),
                    correctIndex = 2,
                    hintText = "20 × 2 is 40, take away 2!"
                )
            )
        ),

        // 10. Fractions
        LearningLesson(
            id = "b_fractions",
            orderIndex = 10,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Fractions Fun",
            subtitle = "Halves, thirds & quarters with visual pies!",
            iconEmoji = "🍕",
            accentColor = BerryPink,
            artKey = "fraction_1_2",
            cards = listOf(
                LearningCard("fr_1", "1/2 — One Half", "1 out of 2 equal parts", "One half! Cut a pizza into two equal slices and take one.", false, "fraction_1_2", 0, BerryPink, "Top = Numerator, Bottom = Denominator!"),
                LearningCard("fr_2", "1/3 — One Third", "1 out of 3 equal parts", "One third! One slice out of three equal slices.", false, "fraction_1_3", 0, SkyPrimary, "Three thirds make 1 whole (3/3 = 1)!"),
                LearningCard("fr_3", "1/4 — One Quarter", "1 out of 4 equal parts", "One quarter or one fourth! One of four equal slices.", false, "fraction_1_4", 0, MeadowGreen, "Two quarters equal one half (2/4 = 1/2)!"),
                LearningCard("fr_4", "3/4 — Three Quarters", "3 out of 4 equal parts", "Three quarters! Almost a whole pie — 3 out of 4 slices!", false, "fraction_3_4", 0, TangerineOrange, "Only 1/4 left to make a whole!")
            ),
            matchPairs = listOf(
                DragMatchPair("Half (1/2)", "fraction_1_2", "1 of 2"),
                DragMatchPair("Third (1/3)", "fraction_1_3", "1 of 3"),
                DragMatchPair("Quarter (1/4)", "fraction_1_4", "1 of 4"),
                DragMatchPair("Three Fourths", "fraction_3_4", "3 of 4")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("HALF", "HA_F", "L", "fraction_1_2", "Half", false, listOf("L", "R", "N", "T")),
                SpellingChallengeItem("WHOLE", "WH_LE", "O", "fraction_3_4", "Whole", false, listOf("O", "A", "E", "U"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which fraction shows ONE HALF of a pie?",
                    spokenPrompt = "Which fraction shows one half of a pie?",
                    artKey = "fraction_1_2",
                    options = listOf(QuizOption("1/2", "fraction_1_2"), QuizOption("1/3", "fraction_1_3"), QuizOption("1/4", "fraction_1_4"), QuizOption("3/4", "fraction_3_4")),
                    correctIndex = 0,
                    hintText = "1 slice out of 2 equal halves!"
                ),
                LearningQuizItem(
                    prompt = "Which fraction is BIGGER: 1/2 or 1/4?",
                    spokenPrompt = "Which fraction is bigger, one half or one quarter?",
                    artKey = "fraction_1_2",
                    options = listOf(QuizOption("1/4"), QuizOption("1/2"), QuizOption("They are equal"), QuizOption("1/8")),
                    correctIndex = 1,
                    hintText = "Sharing a pizza with 2 friends gives bigger slices than sharing with 4!"
                ),
                LearningQuizItem(
                    prompt = "What is 1/4 + 2/4?",
                    spokenPrompt = "What is one fourth plus two fourths?",
                    artKey = "fraction_3_4",
                    options = listOf(QuizOption("2/4"), QuizOption("1/2"), QuizOption("3/4"), QuizOption("4/4")),
                    correctIndex = 2,
                    hintText = "Add the top numbers: 1 + 2 = 3!"
                )
            )
        ),

        // 11. Basic Geometry
        LearningLesson(
            id = "b_geometry",
            orderIndex = 11,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Basic Geometry",
            subtitle = "Angles, polygons, symmetry & perimeter!",
            iconEmoji = "📐",
            accentColor = MeadowGreen,
            artKey = "angle_right",
            cards = listOf(
                LearningCard("geo_1", "Right Angle (90°)", "Like the corner of a book!", "A right angle measures exactly ninety degrees, like an L corner!", false, "angle_right", 0, SkyPrimary, "Squares and rectangles have 4 right angles!"),
                LearningCard("geo_2", "Acute Angle (< 90°)", "Small & sharp angle", "An acute angle is smaller than ninety degrees — a cute little angle!", false, "shape_triangle", 0, MeadowGreen, "Tip: 'A-cute' little angle!"),
                LearningCard("geo_3", "Perimeter", "Distance AROUND a shape", "Perimeter is the total length around all sides of a shape!", false, "shape_square", 0, TangerineOrange, "Square with side 5 cm → Perimeter = 5+5+5+5 = 20 cm!"),
                LearningCard("geo_4", "Hexagon & Pentagon", "5 sides & 6 sides", "A pentagon has five sides. A hexagon has six sides like a honeycomb!", false, "shape_hexagon", 0, GrapeViolet, "Bees build hexagonal honeycombs!")
            ),
            matchPairs = listOf(
                DragMatchPair("90° Corner", "angle_right", "Right Angle"),
                DragMatchPair("3-Sided Polygon", "shape_triangle", "Triangle"),
                DragMatchPair("6-Sided Honeycomb", "shape_hexagon", "Hexagon"),
                DragMatchPair("4 Equal Sides", "shape_square", "Square")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("ANGLE", "AN_LE", "G", "angle_right", "Angle", false, listOf("G", "C", "K", "T")),
                SpellingChallengeItem("SIDE", "S_DE", "I", "shape_square", "Side", false, listOf("I", "E", "A", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "How many degrees is a Right Angle?",
                    spokenPrompt = "How many degrees is a right angle?",
                    artKey = "angle_right",
                    options = listOf(QuizOption("45°"), QuizOption("90°"), QuizOption("180°"), QuizOption("60°")),
                    correctIndex = 1,
                    hintText = "Shaped like a neat letter L!"
                ),
                LearningQuizItem(
                    prompt = "A square has each side equal to 4 cm. What is its Perimeter?",
                    spokenPrompt = "A square has each side equal to four centimeters. What is its perimeter?",
                    artKey = "shape_square",
                    options = listOf(QuizOption("16 cm"), QuizOption("8 cm"), QuizOption("12 cm"), QuizOption("20 cm")),
                    correctIndex = 0,
                    hintText = "Add all 4 sides: 4 + 4 + 4 + 4!"
                ),
                LearningQuizItem(
                    prompt = "How many sides does a Hexagon have?",
                    spokenPrompt = "How many sides does a hexagon have?",
                    artKey = "shape_hexagon",
                    options = listOf(QuizOption("4"), QuizOption("5"), QuizOption("6"), QuizOption("8")),
                    correctIndex = 2,
                    hintText = "Think of 'Six' and 'Hex' — both have an X!"
                )
            )
        ),

        // 12. Science for Kids
        LearningLesson(
            id = "b_science_kids",
            orderIndex = 12,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Science for Kids",
            subtitle = "States of matter, magnets & water cycle!",
            iconEmoji = "🔬",
            accentColor = GrapeViolet,
            artKey = "atom",
            cards = listOf(
                LearningCard("sc_1", "Solid, Liquid & Gas", "3 States of Matter", "Ice is a solid, water is a liquid, and steam is a gas!", false, "atom", 0, SkyPrimary, "Heat changes ice → water → steam!"),
                LearningCard("sc_2", "Magnets", "North & South Poles", "Opposite poles attract and like poles push away!", false, "magnet", 0, BerryPink, "Magnets attract iron and steel!"),
                LearningCard("sc_3", "Water Cycle", "Evaporation → Clouds → Rain", "The sun warms water into vapor, forming clouds that bring rain!", false, "umbrella", 0, SkyPrimary, "Nature recycles Earth's water!"),
                LearningCard("sc_4", "Gravity", "Keeps Feet on Earth!", "Gravity is the invisible pull that keeps us and apples falling down to Earth.", false, "apple", 0, MeadowGreen, "Isaac Newton studied gravity!")
            ),
            matchPairs = listOf(
                DragMatchPair("Pulls Iron", "magnet", "Magnet"),
                DragMatchPair("Brings Rain", "umbrella", "Water Cycle"),
                DragMatchPair("Pulls Downward", "apple", "Gravity"),
                DragMatchPair("Tiny Particles", "atom", "Matter")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("MAGNET", "MA_NET", "G", "magnet", "Magnet", false, listOf("G", "C", "K", "T")),
                SpellingChallengeItem("SOLID", "SO_ID", "L", "atom", "Solid", false, listOf("L", "R", "N", "D"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What state of matter is ICE?",
                    spokenPrompt = "What state of matter is ice?",
                    artKey = "atom",
                    options = listOf(QuizOption("Solid"), QuizOption("Liquid"), QuizOption("Gas"), QuizOption("Light")),
                    correctIndex = 0,
                    hintText = "Ice holds its own firm shape!"
                ),
                LearningQuizItem(
                    prompt = "Which material will stick to a magnet?",
                    spokenPrompt = "Which material will stick to a magnet?",
                    artKey = "magnet",
                    options = listOf(QuizOption("Wood"), QuizOption("Iron Nail"), QuizOption("Rubber"), QuizOption("Paper")),
                    correctIndex = 1,
                    hintText = "Magnets love magnetic metals!"
                ),
                LearningQuizItem(
                    prompt = "What invisible force pulls a dropped apple down to the ground?",
                    spokenPrompt = "What invisible force pulls a dropped apple down to the ground?",
                    artKey = "apple",
                    options = listOf(QuizOption("Wind"), QuizOption("Friction"), QuizOption("Gravity"), QuizOption("Electricity")),
                    correctIndex = 2,
                    hintText = "Starts with G — Earth's pull!"
                )
            )
        ),

        // 13. Solar System & Planets
        LearningLesson(
            id = "b_solar_system",
            orderIndex = 13,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Solar System & Space",
            subtitle = "Explore the Sun & all 8 amazing planets!",
            iconEmoji = "🪐",
            accentColor = GrapeViolet,
            artKey = "saturn",
            cards = listOf(
                LearningCard("ss_1", "The Sun", "Star at the Center", "The Sun is a huge glowing star that gives Earth heat and light!", false, "sun", 0, SunshineGold, "All 8 planets orbit around the Sun!"),
                LearningCard("ss_2", "Mercury & Venus", "Closest & Hottest Planets", "Mercury is the closest planet to the Sun. Venus is the hottest planet!", false, "mars", 0, TangerineOrange, "Venus shines brightest in our sky!"),
                LearningCard("ss_3", "Earth", "The Blue Planet — Our Home!", "Earth is the third planet from the Sun and the only known planet with life!", false, "earth", 0, SkyPrimary, "71% of Earth is covered by water!"),
                LearningCard("ss_4", "Mars", "The Red Planet", "Mars is called the Red Planet because of rusty red dust on its ground!", false, "mars", 0, BerryPink, "Space rovers explore Mars!"),
                LearningCard("ss_5", "Jupiter", "Biggest Planet!", "Jupiter is the largest planet in our Solar System with a Giant Red Spot!", false, "jupiter", 0, TangerineOrange, "Over 1,300 Earths could fit inside Jupiter!"),
                LearningCard("ss_6", "Saturn", "Lord of the Rings!", "Saturn is famous for its dazzling icy rings around its middle!", false, "saturn", 0, SunshineGold, "Saturn is so light it could float in a giant ocean!"),
                LearningCard("ss_7", "Uranus & Neptune", "Ice Giants", "Uranus spins on its side, and Neptune is the windiest blue planet!", false, "rocket", 0, SkyPrimary, "8 planets total: M-V-E-M-J-S-U-N!")
            ),
            matchPairs = listOf(
                DragMatchPair("Home with Life", "earth", "Earth"),
                DragMatchPair("The Red Planet", "mars", "Mars"),
                DragMatchPair("Dazzling Rings", "saturn", "Saturn"),
                DragMatchPair("Center Star", "sun", "The Sun")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("EARTH", "EA_TH", "R", "earth", "Earth", false, listOf("R", "L", "N", "S")),
                SpellingChallengeItem("SATURN", "SA_URN", "T", "saturn", "Saturn", false, listOf("T", "D", "P", "R"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which planet is famous for its bright rings?",
                    spokenPrompt = "Which planet is famous for its bright rings?",
                    artKey = "saturn",
                    options = listOf(QuizOption("Mars", "mars"), QuizOption("Saturn", "saturn"), QuizOption("Earth", "earth"), QuizOption("Mercury", "sun")),
                    correctIndex = 1,
                    hintText = "Look at the ringed beauty in space!"
                ),
                LearningQuizItem(
                    prompt = "Which planet is called the 'Red Planet'?",
                    spokenPrompt = "Which planet is called the Red Planet?",
                    artKey = "mars",
                    options = listOf(QuizOption("Mars", "mars"), QuizOption("Earth", "earth"), QuizOption("Jupiter", "jupiter"), QuizOption("Saturn", "saturn")),
                    correctIndex = 0,
                    hintText = "Covered in red iron-rich dust!"
                ),
                LearningQuizItem(
                    prompt = "Which is the LARGEST planet in our Solar System?",
                    spokenPrompt = "Which is the largest planet in our solar system?",
                    artKey = "jupiter",
                    options = listOf(QuizOption("Earth"), QuizOption("Venus"), QuizOption("Jupiter"), QuizOption("Mars")),
                    correctIndex = 2,
                    hintText = "Starts with J — a giant striped planet!"
                )
            )
        ),

        // 14. Human Body
        LearningLesson(
            id = "b_human_body",
            orderIndex = 14,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Amazing Human Body",
            subtitle = "Brain, heart, lungs, bones & 5 senses!",
            iconEmoji = "🫀",
            accentColor = BerryPink,
            artKey = "heart",
            cards = listOf(
                LearningCard("hb_1", "The Brain", "Control Center", "Your brain controls thinking, memory, movement, and dreams!", false, "brain", 0, GrapeViolet, "Never stops working even while you sleep!"),
                LearningCard("hb_2", "The Heart", "Super Blood Pump", "Your heart beats around 100,000 times every single day!", false, "heart", 0, BerryPink, "Pumps oxygen-rich blood to every cell!"),
                LearningCard("hb_3", "The Lungs", "Breathing Pair", "Two spongy lungs breathe in fresh oxygen and breathe out carbon dioxide.", false, "lungs", 0, SkyPrimary, "Protected by your rib cage!"),
                LearningCard("hb_4", "Skeleton (206 Bones)", "Body Framework", "An adult skeleton has 206 strong bones that give our body shape.", false, "hand", 0, SunshineGold, "Calcium in milk keeps bones strong!")
            ),
            matchPairs = listOf(
                DragMatchPair("Control Center", "brain", "Brain"),
                DragMatchPair("Pumps Blood", "heart", "Heart"),
                DragMatchPair("Helps Breathe", "lungs", "Lungs"),
                DragMatchPair("Sense of Sight", "eye", "Eyes")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("HEART", "HE_RT", "A", "heart", "Heart", false, listOf("A", "E", "O", "U")),
                SpellingChallengeItem("BRAIN", "BR_IN", "A", "brain", "Brain", false, listOf("A", "E", "I", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which organ pumps blood throughout the whole body?",
                    spokenPrompt = "Which organ pumps blood throughout the whole body?",
                    artKey = "heart",
                    options = listOf(QuizOption("Lungs", "lungs"), QuizOption("Heart", "heart"), QuizOption("Eyes", "eye"), QuizOption("Ears", "ear")),
                    correctIndex = 1,
                    hintText = "Put your hand on your chest to feel it beat!"
                ),
                LearningQuizItem(
                    prompt = "Which organs help us breathe fresh air?",
                    spokenPrompt = "Which organs help us breathe fresh air?",
                    artKey = "lungs",
                    options = listOf(QuizOption("Lungs", "lungs"), QuizOption("Brain", "brain"), QuizOption("Heart", "heart"), QuizOption("Hands", "hand")),
                    correctIndex = 0,
                    hintText = "A pair inside your chest that fill like balloons!"
                ),
                LearningQuizItem(
                    prompt = "How many bones are in an adult human body?",
                    spokenPrompt = "How many bones are in an adult human body?",
                    artKey = "brain",
                    options = listOf(QuizOption("100"), QuizOption("150"), QuizOption("206"), QuizOption("500")),
                    correctIndex = 2,
                    hintText = "Just over two hundred — 206!"
                )
            )
        ),

        // 15. Plants & Nature
        LearningLesson(
            id = "b_plants_nature",
            orderIndex = 15,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Plants & Nature",
            subtitle = "Roots, leaves, photosynthesis & oxygen!",
            iconEmoji = "🌿",
            accentColor = MeadowGreen,
            artKey = "tree",
            cards = listOf(
                LearningCard("pn_1", "Photosynthesis", "Leaves Make Food!", "Green leaves use sunlight, water, and air to make food for the plant!", false, "leaf", 0, MeadowGreen, "Chlorophyll makes leaves green!"),
                LearningCard("pn_2", "Roots", "Underground Anchors", "Roots hold the plant firmly in soil and drink up water and minerals.", false, "tree", 0, TangerineOrange, "Carrots are yummy roots we eat!"),
                LearningCard("pn_3", "Flowers & Seeds", "Growing New Plants", "Flowers attract butterflies and bees and make seeds for baby plants!", false, "flower", 0, BerryPink, "Bees help pollinate flowers!"),
                LearningCard("pn_4", "Fresh Oxygen", "Trees Are Earth's Lungs", "Plants release clean oxygen that humans and animals breathe every day!", false, "sun", 0, SkyPrimary, "Plant more trees to keep Earth cool!")
            ),
            matchPairs = listOf(
                DragMatchPair("Makes Food", "leaf", "Green Leaf"),
                DragMatchPair("Attracts Bees", "flower", "Flower"),
                DragMatchPair("Gives Sunlight", "sun", "Sun"),
                DragMatchPair("Gives Oxygen", "tree", "Tree")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("LEAF", "LE_F", "A", "leaf", "Leaf", false, listOf("A", "E", "I", "O")),
                SpellingChallengeItem("ROOT", "RO_T", "O", "tree", "Root", false, listOf("O", "A", "U", "E"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which part of a plant makes food using sunlight?",
                    spokenPrompt = "Which part of a plant makes food using sunlight?",
                    artKey = "leaf",
                    options = listOf(QuizOption("Leaves", "leaf"), QuizOption("Roots", "carrot"), QuizOption("Soil", "earth"), QuizOption("Bark", "tree")),
                    correctIndex = 0,
                    hintText = "They are flat and green — the plant's kitchen!"
                ),
                LearningQuizItem(
                    prompt = "What gas do plants release that we need to breathe?",
                    spokenPrompt = "What gas do plants release that we need to breathe?",
                    artKey = "tree",
                    options = listOf(QuizOption("Smoke"), QuizOption("Oxygen"), QuizOption("Helium"), QuizOption("Steam")),
                    correctIndex = 1,
                    hintText = "Starts with the letter O!"
                ),
                LearningQuizItem(
                    prompt = "Which part drinks water from the soil?",
                    spokenPrompt = "Which part of a plant drinks water from the soil?",
                    artKey = "flower",
                    options = listOf(QuizOption("Petals"), QuizOption("Seeds"), QuizOption("Roots"), QuizOption("Fruit")),
                    correctIndex = 2,
                    hintText = "They grow underground!"
                )
            )
        ),

        // 16. General Knowledge
        LearningLesson(
            id = "b_general_knowledge",
            orderIndex = 16,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.WORLD_GK,
            title = "World General Knowledge",
            subtitle = "Continents, oceans, wonders & fun facts!",
            iconEmoji = "🌍",
            accentColor = SkyPrimary,
            artKey = "globe",
            cards = listOf(
                LearningCard("gk_1", "7 Continents", "Asia is the Biggest!", "Earth has seven continents: Asia, Africa, North America, South America, Antarctica, Europe, and Australia!", false, "globe", 0, SkyPrimary, "India is in Asia!"),
                LearningCard("gk_2", "5 Oceans", "Pacific is the Largest!", "The five great oceans are Pacific, Atlantic, Indian, Southern, and Arctic.", false, "boat", 0, SkyPrimary, "Pacific Ocean covers 1/3 of Earth!"),
                LearningCard("gk_3", "Mount Everest", "Highest Mountain Peak", "Mount Everest in the Himalayas is the tallest mountain on Earth!", false, "tree", 0, MeadowGreen, "8,849 meters tall!"),
                LearningCard("gk_4", "Rainbow Colors", "VIBGYOR — 7 Colors!", "Violet, Indigo, Blue, Green, Yellow, Orange, and Red!", false, "sun", 0, BerryPink, "Appears when sunlight shines through raindrops!")
            ),
            matchPairs = listOf(
                DragMatchPair("7 Landmasses", "globe", "Continents"),
                DragMatchPair("Biggest Ocean", "boat", "Pacific"),
                DragMatchPair("7 Sky Colors", "sun", "Rainbow"),
                DragMatchPair("Tallest Peak", "tree", "Everest")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("ASIA", "AS_A", "I", "globe", "Asia", false, listOf("I", "E", "A", "O")),
                SpellingChallengeItem("OCEAN", "OC_AN", "E", "boat", "Ocean", false, listOf("E", "A", "I", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "How many continents are there on Earth?",
                    spokenPrompt = "How many continents are there on Earth?",
                    artKey = "globe",
                    options = listOf(QuizOption("5"), QuizOption("7"), QuizOption("9"), QuizOption("12")),
                    correctIndex = 1,
                    hintText = "Asia, Africa, Europe, Australia, Antarctica, and the two Americas!"
                ),
                LearningQuizItem(
                    prompt = "Which is the LARGEST ocean in the world?",
                    spokenPrompt = "Which is the largest ocean in the world?",
                    artKey = "boat",
                    options = listOf(QuizOption("Pacific Ocean"), QuizOption("Arctic Ocean"), QuizOption("Indian Ocean"), QuizOption("Atlantic Ocean")),
                    correctIndex = 0,
                    hintText = "Starts with P!"
                ),
                LearningQuizItem(
                    prompt = "How many colors are in a rainbow?",
                    spokenPrompt = "How many colors are in a rainbow?",
                    artKey = "sun",
                    options = listOf(QuizOption("5"), QuizOption("6"), QuizOption("7"), QuizOption("8")),
                    correctIndex = 2,
                    hintText = "Count the letters in V-I-B-G-Y-O-R!"
                )
            )
        ),

        // 17. Basic Computer Knowledge
        LearningLesson(
            id = "b_computer_basics",
            orderIndex = 17,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.WORLD_GK,
            title = "Computer Basics",
            subtitle = "CPU, Monitor, Keyboard, Mouse & Coding!",
            iconEmoji = "💻",
            accentColor = SkyPrimary,
            artKey = "computer",
            cards = listOf(
                LearningCard("cb_1", "CPU — The Brain", "Central Processing Unit", "The CPU is the brain of the computer that solves instructions!", false, "computer", 0, GrapeViolet, "Processes millions of steps per second!"),
                LearningCard("cb_2", "Monitor", "Output Display Screen", "The monitor shows pictures, videos, and games on screen.", false, "computer", 0, SkyPrimary, "Like a smart TV screen!"),
                LearningCard("cb_3", "Keyboard", "Typing Input Device", "We use the keyboard to type letters, numbers, and commands.", false, "keyboard", 0, MeadowGreen, "Has Spacebar, Enter, and A–Z keys!"),
                LearningCard("cb_4", "Mouse", "Point & Click Device", "The mouse moves the cursor to click buttons and drag items!", false, "mouse_pc", 0, TangerineOrange, "Left click selects, scroll wheel moves pages!")
            ),
            matchPairs = listOf(
                DragMatchPair("Computer Brain", "brain", "CPU"),
                DragMatchPair("Shows Screen", "computer", "Monitor"),
                DragMatchPair("Types Letters", "keyboard", "Keyboard"),
                DragMatchPair("Clicks & Drags", "mouse_pc", "Mouse")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("MOUSE", "MO_SE", "U", "mouse_pc", "Mouse", false, listOf("U", "O", "A", "E")),
                SpellingChallengeItem("CODE", "C_DE", "O", "computer", "Code", false, listOf("O", "A", "E", "U"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which part is called the 'Brain' of a computer?",
                    spokenPrompt = "Which part is called the brain of a computer?",
                    artKey = "computer",
                    options = listOf(QuizOption("Mouse"), QuizOption("CPU"), QuizOption("Monitor"), QuizOption("Speaker")),
                    correctIndex = 1,
                    hintText = "Stands for Central Processing Unit!"
                ),
                LearningQuizItem(
                    prompt = "Which device do you use to type your name?",
                    spokenPrompt = "Which device do you use to type your name?",
                    artKey = "keyboard",
                    options = listOf(QuizOption("Keyboard", "keyboard"), QuizOption("Mouse", "mouse_pc"), QuizOption("Monitor", "computer"), QuizOption("Printer", "book")),
                    correctIndex = 0,
                    hintText = "Full of letter and number keys!"
                ),
                LearningQuizItem(
                    prompt = "Which device moves the arrow pointer on the screen?",
                    spokenPrompt = "Which device moves the arrow pointer on the screen?",
                    artKey = "mouse_pc",
                    options = listOf(QuizOption("Keyboard"), QuizOption("CPU"), QuizOption("Mouse"), QuizOption("Scanner")),
                    correctIndex = 2,
                    hintText = "Named after a cute little animal!"
                )
            )
        ),

        // 18. Logical Reasoning
        LearningLesson(
            id = "b_logical_reasoning",
            orderIndex = 18,
            ageGroup = AgeGroup.SMART_LEARNERS,
            subject = LearningSubject.WORLD_GK,
            title = "Logical Reasoning",
            subtitle = "Number patterns, analogies & smart riddles!",
            iconEmoji = "🧠",
            accentColor = GrapeViolet,
            artKey = "brain",
            cards = listOf(
                LearningCard("lr_1", "Number Sequences", "2, 4, 8, 16, ... → 32!", "Look for the hidden rule! Each number doubles, so after 16 comes 32!", false, "brain", 0, GrapeViolet, "Rule: Multiply by 2 each step!"),
                LearningCard("lr_2", "Word Analogies", "Bird : Fly :: Fish : Swim", "Birds fly in the sky, just like fish swim in the water!", false, "fish", 0, SkyPrimary, "Match the same relationship!"),
                LearningCard("lr_3", "Odd One Out", "Apple, Mango, Car, Banana", "Car is the odd one out because the other three are fruits!", false, "car", 0, BerryPink, "Group things by what they share!"),
                LearningCard("lr_4", "Direction Sense", "North ↑ South ↓ East → West ←", "If you face North and turn right, you face East!", false, "globe", 0, MeadowGreen, "N-E-S-W: Never Eat Soggy Waffles!")
            ),
            matchPairs = listOf(
                DragMatchPair("Bird → Fly, Fish → ?", "fish", "Swim"),
                DragMatchPair("Day → Sun, Night → ?", "moon", "Moon"),
                DragMatchPair("Odd: Apple, Mango, Car", "car", "Car"),
                DragMatchPair("2, 4, 6, 8, ?", "star", "10")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("LOGIC", "LO_IC", "G", "brain", "Logic", false, listOf("G", "J", "K", "C")),
                SpellingChallengeItem("RULE", "R_LE", "U", "star", "Rule", false, listOf("U", "O", "A", "E"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What comes next in the pattern: 5, 10, 15, 20, ___?",
                    spokenPrompt = "What comes next in the pattern: five, ten, fifteen, twenty?",
                    artKey = "brain",
                    options = listOf(QuizOption("22"), QuizOption("25"), QuizOption("30"), QuizOption("24")),
                    correctIndex = 1,
                    hintText = "Add 5 each time!"
                ),
                LearningQuizItem(
                    prompt = "Find the ODD ONE OUT:",
                    spokenPrompt = "Find the odd one out: Apple, Banana, Rocket, Mango.",
                    artKey = "rocket",
                    options = listOf(QuizOption("Rocket", "rocket"), QuizOption("Apple", "apple"), QuizOption("Banana", "banana"), QuizOption("Mango", "mango")),
                    correctIndex = 0,
                    hintText = "Three of them are yummy fruits!"
                ),
                LearningQuizItem(
                    prompt = "Complete the analogy: Sun is to Day as Moon is to ___?",
                    spokenPrompt = "Complete the analogy: Sun is to Day as Moon is to what?",
                    artKey = "moon",
                    options = listOf(QuizOption("Morning"), QuizOption("Summer"), QuizOption("Night"), QuizOption("Cloud")),
                    correctIndex = 2,
                    hintText = "When does the Moon shine?"
                )
            )
        )
    )
}
