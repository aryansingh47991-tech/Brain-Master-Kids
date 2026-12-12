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

object LittleLearnersCatalog {

    val lessons: List<LearningLesson> = listOf(
        // 1. ABC Alphabet A-Z (All 26 letters!)
        LearningLesson(
            id = "a_abc_az",
            orderIndex = 1,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "ABC Alphabet A–Z",
            subtitle = "A for Apple, B for Ball, C for Cat to Z!",
            iconEmoji = "🍎",
            accentColor = BerryPink,
            artKey = "apple",
            cards = listOf(
                LearningCard("abc_a", "A a — Apple", "A for Apple", "A for Apple.", false, "apple", 0, BerryPink, "Crunchy red fruit!"),
                LearningCard("abc_b", "B b — Ball", "B for Ball", "B for Ball.", false, "ball", 0, SkyPrimary, "Bounce and play!"),
                LearningCard("abc_c", "C c — Cat", "C for Cat", "C for Cat.", false, "cat", 0, TangerineOrange, "Meow! Cute furry pet."),
                LearningCard("abc_d", "D d — Dog", "D for Dog", "D for Dog.", false, "dog", 0, SunshineGold, "Woof! Loyal best friend."),
                LearningCard("abc_e", "E e — Elephant", "E for Elephant", "E for Elephant.", false, "elephant", 0, SkyPrimary, "Big ears and long trunk!"),
                LearningCard("abc_f", "F f — Fish", "F for Fish", "F for Fish.", false, "fish", 0, SkyPrimary, "Swims happily in water!"),
                LearningCard("abc_g", "G g — Grapes", "G for Grapes", "G for Grapes.", false, "grapes", 0, GrapeViolet, "Sweet purple bunch!"),
                LearningCard("abc_h", "H h — House", "H for House", "H for House.", false, "house", 0, TangerineOrange, "A cozy home for family."),
                LearningCard("abc_i", "I i — Ice Cream", "I for Ice Cream", "I for Ice Cream.", false, "icecream", 0, BerryPink, "Yummy cold treat!"),
                LearningCard("abc_j", "J j — Jug", "J for Jug", "J for Jug.", false, "jug", 0, SkyPrimary, "Holds fresh cool water."),
                LearningCard("abc_k", "K k — Kite", "K for Kite", "K for Kite.", false, "kite", 0, BerryPink, "Flies high in the breeze!"),
                LearningCard("abc_l", "L l — Lion", "L for Lion", "L for Lion.", false, "lion", 0, SunshineGold, "King of the jungle!"),
                LearningCard("abc_m", "M m — Mango", "M for Mango", "M for Mango.", false, "mango", 0, SunshineGold, "Juicy summer king of fruits!"),
                LearningCard("abc_n", "N n — Nest", "N for Nest", "N for Nest.", false, "nest", 0, MeadowGreen, "Little bird home in trees."),
                LearningCard("abc_o", "O o — Orange", "O for Orange", "O for Orange.", false, "orange", 0, TangerineOrange, "Bright citrus fruit!"),
                LearningCard("abc_p", "P p — Parrot", "P for Parrot", "P for Parrot.", false, "parrot", 0, MeadowGreen, "Colorful talking bird!"),
                LearningCard("abc_q", "Q q — Queen", "Q for Queen", "Q for Queen.", false, "crown", 0, SunshineGold, "Wears a sparkling crown!"),
                LearningCard("abc_r", "R r — Rocket", "R for Rocket", "R for Rocket.", false, "rocket", 0, BerryPink, "Zooms up into space!"),
                LearningCard("abc_s", "S s — Sun", "S for Sun", "S for Sun.", false, "sun", 0, SunshineGold, "Shines bright every morning!"),
                LearningCard("abc_t", "T t — Tree", "T for Tree", "T for Tree.", false, "tree", 0, MeadowGreen, "Gives shade and fresh air!"),
                LearningCard("abc_u", "U u — Umbrella", "U for Umbrella", "U for Umbrella.", false, "umbrella", 0, GrapeViolet, "Keeps us dry in the rain!"),
                LearningCard("abc_v", "V v — Van", "V for Van", "V for Van.", false, "car", 0, SkyPrimary, "Rolls smoothly on wheels!"),
                LearningCard("abc_w", "W w — Watermelon", "W for Watermelon", "W for Watermelon.", false, "watermelon", 0, MeadowGreen, "Green outside, sweet red inside!"),
                LearningCard("abc_x", "X x — Xylophone", "X for Xylophone", "X for Xylophone.", false, "xylophone", 0, BerryPink, "Plays rainbow musical notes!"),
                LearningCard("abc_y", "Y y — Yacht", "Y for Yacht", "Y for Yacht.", false, "boat", 0, SkyPrimary, "Sails across blue waves!"),
                LearningCard("abc_z", "Z z — Zebra", "Z for Zebra", "Z for Zebra.", false, "zebra", 0, GrapeViolet, "Black and white stripes!")
            ),
            matchPairs = listOf(
                DragMatchPair("A", "apple", "Apple"),
                DragMatchPair("B", "ball", "Ball"),
                DragMatchPair("C", "cat", "Cat"),
                DragMatchPair("S", "sun", "Sun")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("APPLE", "_PPLE", "A", "apple", "Apple", false, listOf("A", "B", "M", "E")),
                SpellingChallengeItem("BALL", "_ALL", "B", "ball", "Ball", false, listOf("C", "B", "T", "D")),
                SpellingChallengeItem("CAT", "_AT", "C", "cat", "Cat", false, listOf("P", "S", "C", "R"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which picture starts with the letter A?",
                    spokenPrompt = "Which picture starts with the letter A?",
                    artKey = "apple",
                    options = listOf(QuizOption("Apple", "apple"), QuizOption("Ball", "ball"), QuizOption("Cat", "cat"), QuizOption("Fish", "fish")),
                    correctIndex = 0,
                    hintText = "A is for crunchy red Apple!"
                ),
                LearningQuizItem(
                    prompt = "B is for...?",
                    spokenPrompt = "B is for what?",
                    artKey = "ball",
                    options = listOf(QuizOption("Sun", "sun"), QuizOption("Ball", "ball"), QuizOption("Tree", "tree"), QuizOption("Kite", "kite")),
                    correctIndex = 1,
                    hintText = "You can bounce this round toy!"
                ),
                LearningQuizItem(
                    prompt = "Which animal starts with the letter C?",
                    spokenPrompt = "Which animal starts with the letter C?",
                    artKey = "cat",
                    options = listOf(QuizOption("Dog", "dog"), QuizOption("Elephant", "elephant"), QuizOption("Cat", "cat"), QuizOption("Lion", "lion")),
                    correctIndex = 2,
                    hintText = "It purrs and says Meow!"
                )
            )
        ),

        // 2. Capital & Small Letters
        LearningLesson(
            id = "a_capital_small",
            orderIndex = 2,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "Capital & Small Letters",
            subtitle = "Match BIG letters with little letters",
            iconEmoji = "🔤",
            accentColor = SkyPrimary,
            artKey = "book",
            cards = listOf(
                LearningCard("cs_1", "A  ↔  a", "Big A & Small a", "Capital A, small a. A for Apple.", false, "apple", 0, BerryPink, "Names start with a Capital letter!"),
                LearningCard("cs_2", "B  ↔  b", "Big B & Small b", "Capital B, small b. B for Ball.", false, "ball", 0, SkyPrimary, "Small b has a belly on the right."),
                LearningCard("cs_3", "D  ↔  d", "Big D & Small d", "Capital D, small d. D for Dog.", false, "dog", 0, TangerineOrange, "Small d has a round tummy on the left."),
                LearningCard("cs_4", "E  ↔  e", "Big E & Small e", "Capital E, small e. E for Elephant.", false, "elephant", 0, GrapeViolet, "Both make the sound eh!"),
                LearningCard("cs_5", "G  ↔  g", "Big G & Small g", "Capital G, small g. G for Grapes.", false, "grapes", 0, MeadowGreen, "Small g has a cute little tail!"),
                LearningCard("cs_6", "M  ↔  m", "Big M & Small m", "Capital M, small m. M for Mango.", false, "mango", 0, SunshineGold, "Big M has sharp peaks; small m has two humps!"),
                LearningCard("cs_7", "R  ↔  r", "Big R & Small r", "Capital R, small r. R for Rocket.", false, "rocket", 0, BerryPink, "Zoom into letters!"),
                LearningCard("cs_8", "T  ↔  t", "Big T & Small t", "Capital T, small t. T for Tree.", false, "tree", 0, MeadowGreen, "Tall like a tree!")
            ),
            matchPairs = listOf(
                DragMatchPair("Big A", "apple", "small a"),
                DragMatchPair("Big B", "ball", "small b"),
                DragMatchPair("Big D", "dog", "small d"),
                DragMatchPair("Big M", "mango", "small m")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("DOG", "D _ g", "o", "dog", "Dog", false, listOf("o", "a", "u", "e")),
                SpellingChallengeItem("SUN", "S _ n", "u", "sun", "Sun", false, listOf("i", "u", "o", "a"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is the small letter for BIG 'A'?",
                    spokenPrompt = "What is the small letter for big A?",
                    artKey = "apple",
                    options = listOf(QuizOption("a"), QuizOption("b"), QuizOption("d"), QuizOption("e")),
                    correctIndex = 0,
                    hintText = "A and a are best friends!"
                ),
                LearningQuizItem(
                    prompt = "Which is the BIG (Capital) letter for 'm'?",
                    spokenPrompt = "Which is the big capital letter for m?",
                    artKey = "mango",
                    options = listOf(QuizOption("W"), QuizOption("N"), QuizOption("M"), QuizOption("H")),
                    correctIndex = 2,
                    hintText = "M is for Mango!"
                ),
                LearningQuizItem(
                    prompt = "Match the pair: Big 'G' goes with...?",
                    spokenPrompt = "Match the pair. Big G goes with which small letter?",
                    artKey = "grapes",
                    options = listOf(QuizOption("q"), QuizOption("g"), QuizOption("p"), QuizOption("b")),
                    correctIndex = 1,
                    hintText = "Small g has a curved tail pointing left!"
                )
            )
        ),

        // 3. Hindi Swar (अ से अं)
        LearningLesson(
            id = "a_hindi_swar",
            orderIndex = 3,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.HINDI,
            title = "Hindi Swar (अ – अं)",
            subtitle = "अ से अनार, आ से आम, इ से इमली",
            iconEmoji = "🪷",
            accentColor = TangerineOrange,
            artKey = "pomegranate",
            cards = listOf(
                LearningCard("sw_1", "अ — अनार", "अ से अनार (Pomegranate)", "अ से अनार।", true, "pomegranate", 0, BerryPink, "लाल रसीला अनार!"),
                LearningCard("sw_2", "आ — आम", "आ से आम (Mango)", "आ से आम।", true, "mango", 0, SunshineGold, "फलों का राजा आम!"),
                LearningCard("sw_3", "इ — इमली", "इ से इमली (Tamarind)", "इ से इमली।", true, "leaf", 0, MeadowGreen, "खट्टी-मीठी इमली!"),
                LearningCard("sw_4", "ई — ईख", "ई से ईख (Sugarcane)", "ई से ईख।", true, "tree", 0, MeadowGreen, "मीठी-मीठी ईख!"),
                LearningCard("sw_5", "उ — उल्लू", "उ से उल्लू (Owl)", "उ से उल्लू।", true, "owl", 0, GrapeViolet, "रात को जागने वाला उल्लू!"),
                LearningCard("sw_6", "ऊ — ऊन", "ऊ से ऊन (Wool)", "ऊ से ऊन।", true, "ball", 0, BerryPink, "गरम स्वेटर बनाने का ऊन!"),
                LearningCard("sw_7", "ए — एड़ी", "ए से एड़ी (Heel)", "ए से एड़ी।", true, "foot", 0, SkyPrimary, "पैर की एड़ी!"),
                LearningCard("sw_8", "ऐ — ऐनक", "ऐ से ऐनक (Glasses)", "ऐ से ऐनक।", true, "glasses", 0, SkyPrimary, "दादाजी की ऐनक!"),
                LearningCard("sw_9", "ओ — ओखली", "ओ से ओखली (Mortar)", "ओ से ओखली।", true, "jug", 0, TangerineOrange, "मसाले कूटने की ओखली!"),
                LearningCard("sw_10", "औ — औरत", "औ से औरत (Woman)", "औ से औरत।", true, "flower", 0, BerryPink, "प्यारी माँ औरत!"),
                LearningCard("sw_11", "अं — अंगूर", "अं से अंगूर (Grapes)", "अं से अंगूर।", true, "grapes", 0, GrapeViolet, "मीठे-मीठे अंगूर!")
            ),
            matchPairs = listOf(
                DragMatchPair("अ", "pomegranate", "अनार", true),
                DragMatchPair("आ", "mango", "आम", true),
                DragMatchPair("उ", "owl", "उल्लू", true),
                DragMatchPair("अं", "grapes", "अंगूर", true)
            ),
            spellingItems = listOf(
                SpellingChallengeItem("अनार", "_नार", "अ", "pomegranate", "अनार", true, listOf("अ", "आ", "उ", "इ")),
                SpellingChallengeItem("आम", "_म", "आ", "mango", "आम", true, listOf("अ", "आ", "ए", "ओ")),
                SpellingChallengeItem("अंगूर", "_गूर", "अं", "grapes", "अंगूर", true, listOf("उ", "अं", "ई", "औ"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "अ से क्या होता है?",
                    spokenPrompt = "अ से क्या होता है?",
                    isHindi = true,
                    artKey = "pomegranate",
                    options = listOf(QuizOption("अनार", "pomegranate"), QuizOption("आम", "mango"), QuizOption("अंगूर", "grapes"), QuizOption("उल्लू", "owl")),
                    correctIndex = 0,
                    hintText = "लाल रंग का रसीला फल — अ से अनार!"
                ),
                LearningQuizItem(
                    prompt = "आ से कौन सा फल होता है?",
                    spokenPrompt = "आ से कौन सा फल होता है?",
                    isHindi = true,
                    artKey = "mango",
                    options = listOf(QuizOption("अंगूर", "grapes"), QuizOption("आम", "mango"), QuizOption("अनार", "pomegranate"), QuizOption("केला", "banana")),
                    correctIndex = 1,
                    hintText = "पीला मीठा फलों का राजा — आ से आम!"
                ),
                LearningQuizItem(
                    prompt = "उ से क्या होता है?",
                    spokenPrompt = "उ से क्या होता है?",
                    isHindi = true,
                    artKey = "owl",
                    options = listOf(QuizOption("कबूतर", "parrot"), QuizOption("ऐनक", "glasses"), QuizOption("उल्लू", "owl"), QuizOption("आम", "mango")),
                    correctIndex = 2,
                    hintText = "बड़ी आँखों वाला पक्षी — उ से उल्लू!"
                )
            )
        ),

        // 4. Hindi Vyanjan (क से ल)
        LearningLesson(
            id = "a_hindi_vyanjan",
            orderIndex = 4,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.HINDI,
            title = "Hindi Vyanjan (क – ज्ञ)",
            subtitle = "क से कबूतर, ख से खरगोश, ग से गमला",
            iconEmoji = "🕊️",
            accentColor = BerryPink,
            artKey = "parrot",
            cards = listOf(
                LearningCard("vy_1", "क — कबूतर", "क से कबूतर (Pigeon)", "क से कबूतर।", true, "parrot", 0, SkyPrimary, "शांति का प्यारा पक्षी!"),
                LearningCard("vy_2", "ख — खरगोश", "ख से खरगोश (Rabbit)", "ख से खरगोश।", true, "rabbit", 0, BerryPink, "तेज़ दौड़ने वाला खरगोश!"),
                LearningCard("vy_3", "ग — गमला", "ग से गमला (Flower Pot)", "ग से गमला।", true, "flower", 0, MeadowGreen, "फूलों से भरा गमला!"),
                LearningCard("vy_4", "घ — घर", "घ से घर (House)", "घ से घर।", true, "house", 0, TangerineOrange, "हमारा प्यारा घर!"),
                LearningCard("vy_5", "च — चम्मच", "च से चम्मच (Spoon)", "च से चम्मच।", true, "spoon", 0, SkyPrimary, "खाना खाने का चम्मच!"),
                LearningCard("vy_6", "छ — छतरी", "छ से छतरी (Umbrella)", "छ से छतरी।", true, "umbrella", 0, GrapeViolet, "बारिश से बचाए छतरी!"),
                LearningCard("vy_7", "ज — जहाज", "ज से जहाज (Ship)", "ज से जहाज।", true, "boat", 0, SkyPrimary, "पानी में चले जहाज!"),
                LearningCard("vy_8", "ट — टमाटर", "ट से टमाटर (Tomato)", "ट से टमाटर।", true, "tomato", 0, BerryPink, "लाल-लाल गोल टमाटर!"),
                LearningCard("vy_9", "त — तरबूज", "त से तरबूज (Watermelon)", "त से तरबूज।", true, "watermelon", 0, MeadowGreen, "मीठा रसीला तरबूज!"),
                LearningCard("vy_10", "प — पतंग", "प से पतंग (Kite)", "प से पतंग।", true, "kite", 0, SunshineGold, "आसमान में उड़े पतंग!"),
                LearningCard("vy_11", "म — मछली", "म से मछली (Fish)", "म से मछली।", true, "fish", 0, SkyPrimary, "मछली जल की रानी है!")
            ),
            matchPairs = listOf(
                DragMatchPair("ख", "rabbit", "खरगोश", true),
                DragMatchPair("घ", "house", "घर", true),
                DragMatchPair("प", "kite", "पतंग", true),
                DragMatchPair("म", "fish", "मछली", true)
            ),
            spellingItems = listOf(
                SpellingChallengeItem("घर", "_र", "घ", "house", "घर", true, listOf("घ", "क", "म", "प")),
                SpellingChallengeItem("मछली", "_छली", "म", "fish", "मछली", true, listOf("त", "म", "ज", "ट"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "प से आसमान में क्या उड़ती है?",
                    spokenPrompt = "प से आसमान में क्या उड़ती है?",
                    isHindi = true,
                    artKey = "kite",
                    options = listOf(QuizOption("पतंग", "kite"), QuizOption("घर", "house"), QuizOption("टमाटर", "tomato"), QuizOption("गमला", "flower")),
                    correctIndex = 0,
                    hintText = "रंग-बिरंगी प से पतंग!"
                ),
                LearningQuizItem(
                    prompt = "म से जल की रानी कौन है?",
                    spokenPrompt = "म से जल की रानी कौन है?",
                    isHindi = true,
                    artKey = "fish",
                    options = listOf(QuizOption("खरगोश", "rabbit"), QuizOption("मछली", "fish"), QuizOption("छतरी", "umbrella"), QuizOption("तरबूज", "watermelon")),
                    correctIndex = 1,
                    hintText = "पानी में तैरने वाली म से मछली!"
                ),
                LearningQuizItem(
                    prompt = "ट से कौन सी लाल सब्जी होती है?",
                    spokenPrompt = "ट से कौन सी लाल सब्जी होती है?",
                    isHindi = true,
                    artKey = "tomato",
                    options = listOf(QuizOption("तरबूज", "watermelon"), QuizOption("आम", "mango"), QuizOption("टमाटर", "tomato"), QuizOption("अनार", "pomegranate")),
                    correctIndex = 2,
                    hintText = "गोल और लाल — ट से टमाटर!"
                )
            )
        ),

        // 5. Numbers 1-100 (Interactive 1-100 Spoken Grid!)
        LearningLesson(
            id = "a_numbers_1_100",
            orderIndex = 5,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Numbers 1–100",
            subtitle = "Tap & hear every number from 1 to 100!",
            iconEmoji = "🔢",
            accentColor = MeadowGreen,
            artKey = "star",
            specialTool = LessonSpecialTool.NUMBERS_1_TO_100,
            cards = listOf(
                LearningCard("num_1", "1 — One", "Count: 1 Elephant", "One! One cute elephant.", false, "elephant", 1, SkyPrimary, "Tap the 1–100 board below to hear any number!"),
                LearningCard("num_2", "2 — Two", "Count: 2 Butterflies", "Two! Two colorful butterflies.", false, "butterfly", 2, BerryPink, "One plus one makes two!"),
                LearningCard("num_3", "3 — Three", "Count: 3 Apples", "Three! Three red apples.", false, "apple", 3, BerryPink, "One, two, three!"),
                LearningCard("num_5", "5 — Five", "Count: 5 Stars", "Five! Five bright stars.", false, "star", 5, SunshineGold, "Five fingers on one hand!"),
                LearningCard("num_10", "10 — Ten", "10 Fingers!", "Ten! Ten happy fingers.", false, "flower", 10, MeadowGreen, "Two hands make 10!"),
                LearningCard("num_20", "20 — Twenty", "Two Tens = 20", "Twenty! Two groups of ten.", false, "balloon", 0, SkyPrimary, "10 + 10 = 20"),
                LearningCard("num_50", "50 — Fifty", "Halfway to 100!", "Fifty! Five groups of ten.", false, "rocket", 0, TangerineOrange, "50 is halfway to 100!"),
                LearningCard("num_100", "100 — One Hundred", "Super Century!", "One Hundred! Amazing counting!", false, "crown", 0, SunshineGold, "Ten groups of 10 make 100!")
            ),
            matchPairs = listOf(
                DragMatchPair("1", "elephant", "One"),
                DragMatchPair("2", "butterfly", "Two"),
                DragMatchPair("3", "apple", "Three"),
                DragMatchPair("5", "star", "Five")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("ONE", "_NE", "O", "elephant", "One", false, listOf("O", "A", "E", "U")),
                SpellingChallengeItem("TWO", "T_O", "W", "butterfly", "Two", false, listOf("V", "W", "N", "M")),
                SpellingChallengeItem("TEN", "T_N", "E", "star", "Ten", false, listOf("A", "I", "E", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which number comes right after 19?",
                    spokenPrompt = "Which number comes right after nineteen?",
                    artKey = "star",
                    options = listOf(QuizOption("18"), QuizOption("20"), QuizOption("21"), QuizOption("10")),
                    correctIndex = 1,
                    hintText = "Count: 17, 18, 19, ...!"
                ),
                LearningQuizItem(
                    prompt = "What is the spelling of 5?",
                    spokenPrompt = "What is the spelling of five?",
                    artKey = "star",
                    options = listOf(QuizOption("FIVE"), QuizOption("FOUR"), QuizOption("NINE"), QuizOption("FINE")),
                    correctIndex = 0,
                    hintText = "F - I - V - E!"
                ),
                LearningQuizItem(
                    prompt = "Which number is the biggest?",
                    spokenPrompt = "Which number is the biggest?",
                    artKey = "crown",
                    options = listOf(QuizOption("45"), QuizOption("72"), QuizOption("100"), QuizOption("89")),
                    correctIndex = 2,
                    hintText = "Look for the three-digit century number!"
                )
            )
        ),

        // 6. Counting with Pictures (1-10)
        LearningLesson(
            id = "a_counting_pics",
            orderIndex = 6,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Counting with Pictures",
            subtitle = "1 elephant, 2 butterflies, 3 apples...",
            iconEmoji = "🐘",
            accentColor = SkyPrimary,
            artKey = "elephant",
            cards = listOf(
                LearningCard("cnt_1", "1 Elephant", "Count 1 big elephant", "One! One cute elephant.", false, "elephant", 1, SkyPrimary, "Just 1 friendly elephant!"),
                LearningCard("cnt_2", "2 Butterflies", "Count 2 pretty butterflies", "One, two! Two colorful butterflies.", false, "butterfly", 2, BerryPink, "Flutter, flutter — 2 wings pairs!"),
                LearningCard("cnt_3", "3 Apples", "Count 3 crunchy apples", "One, two, three! Three red apples.", false, "apple", 3, BerryPink, "1 + 1 + 1 = 3 apples!"),
                LearningCard("cnt_4", "4 Stars", "Count 4 glowing stars", "One, two, three, four! Four golden stars.", false, "star", 4, SunshineGold, "Count each twinkle!"),
                LearningCard("cnt_5", "5 Flowers", "Count 5 blooming flowers", "One, two, three, four, five! Five flowers.", false, "flower", 5, MeadowGreen, "A whole flower bouquet!"),
                LearningCard("cnt_6", "6 Balloons", "Count 6 party balloons", "Six colorful balloons floating up!", false, "balloon", 6, TangerineOrange, "6 happy balloons!"),
                LearningCard("cnt_7", "7 Fish", "Count 7 swimming fish", "Seven little fish swimming together!", false, "fish", 7, SkyPrimary, "Splash! 7 fish in the pond!"),
                LearningCard("cnt_8", "8 Rockets", "Count 8 space rockets", "Eight shiny rockets ready to launch!", false, "rocket", 8, GrapeViolet, "Blast off!")
            ),
            matchPairs = listOf(
                DragMatchPair("1 Cute Friend", "elephant", "1 Elephant"),
                DragMatchPair("2 Fluttering", "butterfly", "2 Butterflies"),
                DragMatchPair("3 Crunchy", "apple", "3 Apples"),
                DragMatchPair("4 Twinkling", "star", "4 Stars")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("FOUR", "FO_R", "U", "star", "Four", false, listOf("U", "O", "A", "E")),
                SpellingChallengeItem("FIVE", "FI_E", "V", "flower", "Five", false, listOf("F", "V", "B", "P"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "If you have 2 butterflies and 1 more flies in, how many butterflies?",
                    spokenPrompt = "If you have two butterflies and one more flies in, how many butterflies?",
                    artKey = "butterfly",
                    options = listOf(QuizOption("2"), QuizOption("3"), QuizOption("4"), QuizOption("5")),
                    correctIndex = 1,
                    hintText = "Count 2 and add 1 more!"
                ),
                LearningQuizItem(
                    prompt = "How many legs does 1 cute elephant have?",
                    spokenPrompt = "How many legs does one cute elephant have?",
                    artKey = "elephant",
                    options = listOf(QuizOption("2"), QuizOption("3"), QuizOption("4"), QuizOption("6")),
                    correctIndex = 2,
                    hintText = "Two in front and two in back!"
                ),
                LearningQuizItem(
                    prompt = "Count 5 flowers. If you pick 1 flower, how many are left?",
                    spokenPrompt = "Count five flowers. If you pick one flower, how many are left?",
                    artKey = "flower",
                    options = listOf(QuizOption("4"), QuizOption("5"), QuizOption("6"), QuizOption("3")),
                    correctIndex = 0,
                    hintText = "5 take away 1 leaves 4!"
                )
            )
        ),

        // 7. Basic Addition & Subtraction
        LearningLesson(
            id = "a_basic_add_sub",
            orderIndex = 7,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.MATHS,
            title = "Addition & Subtraction",
            subtitle = "Fun picture + and − sums!",
            iconEmoji = "➕",
            accentColor = TangerineOrange,
            artKey = "apple",
            cards = listOf(
                LearningCard("as_1", "2 + 1 = 3", "2 Apples + 1 Apple = 3 Apples", "Two plus one equals three!", false, "apple", 3, BerryPink, "Adding means putting together!"),
                LearningCard("as_2", "3 + 2 = 5", "3 Stars + 2 Stars = 5 Stars", "Three plus two equals five!", false, "star", 5, SunshineGold, "Count on from 3: 4, 5!"),
                LearningCard("as_3", "4 + 4 = 8", "4 Balloons + 4 Balloons = 8", "Four plus four equals eight!", false, "balloon", 8, SkyPrimary, "Double 4 makes 8!"),
                LearningCard("as_4", "5 − 2 = 3", "5 Flowers minus 2 = 3 left", "Five minus two equals three!", false, "flower", 3, MeadowGreen, "Subtracting means taking away!"),
                LearningCard("as_5", "6 − 1 = 5", "6 Fish minus 1 = 5 left", "Six minus one equals five!", false, "fish", 5, SkyPrimary, "One less than 6 is 5!"),
                LearningCard("as_6", "10 − 5 = 5", "10 minus 5 equals 5", "Ten minus five equals five!", false, "star", 5, GrapeViolet, "Half of 10 is 5!")
            ),
            matchPairs = listOf(
                DragMatchPair("2 + 2", "star", "4"),
                DragMatchPair("3 + 2", "apple", "5"),
                DragMatchPair("6 − 3", "flower", "3"),
                DragMatchPair("5 + 5", "balloon", "10")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("PLUS", "PL_S", "U", "star", "Plus", false, listOf("U", "A", "O", "E")),
                SpellingChallengeItem("ADD", "A_D", "D", "apple", "Add", false, listOf("B", "D", "T", "P"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "What is 3 + 4?",
                    spokenPrompt = "What is three plus four?",
                    artKey = "apple",
                    options = listOf(QuizOption("6"), QuizOption("7"), QuizOption("8"), QuizOption("5")),
                    correctIndex = 1,
                    hintText = "Count 4 fingers after 3: 4, 5, 6, 7!"
                ),
                LearningQuizItem(
                    prompt = "What is 8 − 3?",
                    spokenPrompt = "What is eight minus three?",
                    artKey = "balloon",
                    options = listOf(QuizOption("4"), QuizOption("6"), QuizOption("5"), QuizOption("3")),
                    correctIndex = 2,
                    hintText = "Count backward 3 steps from 8: 7, 6, 5!"
                ),
                LearningQuizItem(
                    prompt = "5 + 4 = ?",
                    spokenPrompt = "Five plus four equals what?",
                    artKey = "star",
                    options = listOf(QuizOption("9"), QuizOption("8"), QuizOption("10"), QuizOption("7")),
                    correctIndex = 0,
                    hintText = "One less than 10!"
                )
            )
        ),

        // 8. Colors & Shapes
        LearningLesson(
            id = "a_colors_shapes",
            orderIndex = 8,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.WORLD_GK,
            title = "Colors & Shapes",
            subtitle = "Rainbow colors, circles, squares & stars!",
            iconEmoji = "🎨",
            accentColor = GrapeViolet,
            artKey = "shape_star",
            cards = listOf(
                LearningCard("col_1", "Red", "Red like an Apple", "Red! Red like a juicy apple.", false, "color_red", 0, BerryPink, "Stop lights and strawberries are red!"),
                LearningCard("col_2", "Blue", "Blue like the Sky", "Blue! Blue like the bright sky.", false, "color_blue", 0, SkyPrimary, "Oceans and blueberries are blue!"),
                LearningCard("col_3", "Yellow", "Yellow like the Sun", "Yellow! Yellow like the warm sun.", false, "color_yellow", 0, SunshineGold, "Bananas and sunflowers are yellow!"),
                LearningCard("col_4", "Green", "Green like Grass", "Green! Green like fresh leaves.", false, "color_green", 0, MeadowGreen, "Trees and frogs are green!"),
                LearningCard("shp_1", "Circle", "Round with 0 corners", "Circle! Round like a ball.", false, "shape_circle", 0, BerryPink, "Wheels and coins are circles!"),
                LearningCard("shp_2", "Square", "4 equal sides & 4 corners", "Square! Four equal sides.", false, "shape_square", 0, SkyPrimary, "Chessboard tiles are squares!"),
                LearningCard("shp_3", "Triangle", "3 sides & 3 corners", "Triangle! Three straight sides.", false, "shape_triangle", 0, MeadowGreen, "Pizza slices look like triangles!"),
                LearningCard("shp_4", "Star", "Sparkling 5-point shape", "Star! Shining bright in the sky.", false, "shape_star", 0, SunshineGold, "Twinkle, twinkle little star!")
            ),
            matchPairs = listOf(
                DragMatchPair("Round Shape", "shape_circle", "Circle"),
                DragMatchPair("3 Sides", "shape_triangle", "Triangle"),
                DragMatchPair("4 Equal Sides", "shape_square", "Square"),
                DragMatchPair("Shines at Night", "shape_star", "Star")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("RED", "R_D", "E", "color_red", "Red", false, listOf("E", "A", "I", "O")),
                SpellingChallengeItem("STAR", "ST_R", "A", "shape_star", "Star", false, listOf("A", "E", "O", "U"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which shape has 3 sides?",
                    spokenPrompt = "Which shape has three sides?",
                    artKey = "shape_triangle",
                    options = listOf(QuizOption("Circle", "shape_circle"), QuizOption("Triangle", "shape_triangle"), QuizOption("Square", "shape_square"), QuizOption("Star", "shape_star")),
                    correctIndex = 1,
                    hintText = "'Tri' means three!"
                ),
                LearningQuizItem(
                    prompt = "What color is the bright Sun?",
                    spokenPrompt = "What color is the bright sun?",
                    artKey = "sun",
                    options = listOf(QuizOption("Yellow", "color_yellow"), QuizOption("Blue", "color_blue"), QuizOption("Green", "color_green"), QuizOption("Purple", "grapes")),
                    correctIndex = 0,
                    hintText = "Warm golden sunshine color!"
                ),
                LearningQuizItem(
                    prompt = "Which shape has 4 equal sides?",
                    spokenPrompt = "Which shape has four equal sides?",
                    artKey = "shape_square",
                    options = listOf(QuizOption("Circle", "shape_circle"), QuizOption("Triangle", "shape_triangle"), QuizOption("Square", "shape_square"), QuizOption("Star", "shape_star")),
                    correctIndex = 2,
                    hintText = "Look for 4 neat corners!"
                )
            )
        ),

        // 9. Animals & Birds
        LearningLesson(
            id = "a_animals_birds",
            orderIndex = 9,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Animals & Birds",
            subtitle = "Meet cute pets, wild friends & birds!",
            iconEmoji = "🦁",
            accentColor = MeadowGreen,
            artKey = "lion",
            cards = listOf(
                LearningCard("ani_1", "Lion", "Wild Animal • Roar!", "Lion! The Lion is the king of the jungle.", false, "lion", 0, SunshineGold, "Lions live in groups called prides."),
                LearningCard("ani_2", "Elephant", "Biggest Land Animal", "Elephant! Elephants drink water with their trunk.", false, "elephant", 0, SkyPrimary, "Elephants never forget!"),
                LearningCard("ani_3", "Cat", "Cute Pet • Meow!", "Cat! Cats love to nap and play.", false, "cat", 0, TangerineOrange, "Cats can jump very high!"),
                LearningCard("ani_4", "Dog", "Friendly Pet • Woof!", "Dog! Dogs wag their tails when happy.", false, "dog", 0, BerryPink, "Dogs have a super sense of smell!"),
                LearningCard("ani_5", "Parrot", "Colorful Bird", "Parrot! Parrots have bright green feathers.", false, "parrot", 0, MeadowGreen, "Some parrots can mimic words!"),
                LearningCard("ani_6", "Owl", "Wise Night Bird", "Owl! Owls have big round eyes.", false, "owl", 0, GrapeViolet, "Owls fly silently at night!"),
                LearningCard("ani_7", "Fish", "Water Animal", "Fish! Fish breathe underwater with gills.", false, "fish", 0, SkyPrimary, "Fish have fins to swim fast!")
            ),
            matchPairs = listOf(
                DragMatchPair("Roars Loudly", "lion", "Lion"),
                DragMatchPair("Long Trunk", "elephant", "Elephant"),
                DragMatchPair("Green Bird", "parrot", "Parrot"),
                DragMatchPair("Swims in Water", "fish", "Fish")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("LION", "LI_N", "O", "lion", "Lion", false, listOf("O", "A", "E", "U")),
                SpellingChallengeItem("OWL", "O_L", "W", "owl", "Owl", false, listOf("W", "M", "V", "N"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which animal is the King of the Jungle?",
                    spokenPrompt = "Which animal is the king of the jungle?",
                    artKey = "lion",
                    options = listOf(QuizOption("Cat", "cat"), QuizOption("Lion", "lion"), QuizOption("Rabbit", "rabbit"), QuizOption("Fish", "fish")),
                    correctIndex = 1,
                    hintText = "It has a big golden mane and roars!"
                ),
                LearningQuizItem(
                    prompt = "Which one is a bird that flies at night?",
                    spokenPrompt = "Which one is a bird that flies at night?",
                    artKey = "owl",
                    options = listOf(QuizOption("Owl", "owl"), QuizOption("Dog", "dog"), QuizOption("Elephant", "elephant"), QuizOption("Cat", "cat")),
                    correctIndex = 0,
                    hintText = "It says Hoot-Hoot!"
                ),
                LearningQuizItem(
                    prompt = "Which animal has a long trunk?",
                    spokenPrompt = "Which animal has a long trunk?",
                    artKey = "elephant",
                    options = listOf(QuizOption("Parrot", "parrot"), QuizOption("Dog", "dog"), QuizOption("Elephant", "elephant"), QuizOption("Lion", "lion")),
                    correctIndex = 2,
                    hintText = "The biggest land animal!"
                )
            )
        ),

        // 10. Fruits & Vegetables
        LearningLesson(
            id = "a_fruits_veg",
            orderIndex = 10,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "Fruits & Vegetables",
            subtitle = "Yummy healthy foods that make you strong!",
            iconEmoji = "🍓",
            accentColor = BerryPink,
            artKey = "watermelon",
            cards = listOf(
                LearningCard("fv_1", "Apple", "Healthy Red Fruit", "Apple! An apple a day keeps the doctor away.", false, "apple", 0, BerryPink, "Crisp and full of fiber!"),
                LearningCard("fv_2", "Mango", "Sweet Summer Fruit", "Mango! Sweet and juicy yellow mango.", false, "mango", 0, SunshineGold, "National fruit of India!"),
                LearningCard("fv_3", "Banana", "Energy Fruit", "Banana! Yellow bananas give quick energy.", false, "banana", 0, SunshineGold, "Monkeys love bananas too!"),
                LearningCard("fv_4", "Grapes", "Juicy Bunch Fruit", "Grapes! Little sweet berries in a bunch.", false, "grapes", 0, GrapeViolet, "Comes in purple and green!"),
                LearningCard("fv_5", "Watermelon", "Cool Summer Fruit", "Watermelon! Full of refreshing water.", false, "watermelon", 0, MeadowGreen, "92% water — great for hot days!"),
                LearningCard("fv_6", "Carrot", "Crunchy Orange Vegetable", "Carrot! Carrots help keep your eyes sharp.", false, "carrot", 0, TangerineOrange, "Grows underground as a root!"),
                LearningCard("fv_7", "Tomato", "Juicy Red Garden Food", "Tomato! Bright red and rich in vitamins.", false, "tomato", 0, BerryPink, "Used in yummy soups and salads!")
            ),
            matchPairs = listOf(
                DragMatchPair("Crunchy Root", "carrot", "Carrot"),
                DragMatchPair("Purple Bunch", "grapes", "Grapes"),
                DragMatchPair("Yellow Peel", "banana", "Banana"),
                DragMatchPair("Red & Green Giant", "watermelon", "Watermelon")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("MANGO", "MA_GO", "N", "mango", "Mango", false, listOf("N", "M", "R", "T")),
                SpellingChallengeItem("CARROT", "CA_ROT", "R", "carrot", "Carrot", false, listOf("R", "L", "S", "P"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which crunchy orange vegetable is great for your eyes?",
                    spokenPrompt = "Which crunchy orange vegetable is great for your eyes?",
                    artKey = "carrot",
                    options = listOf(QuizOption("Carrot", "carrot"), QuizOption("Banana", "banana"), QuizOption("Grapes", "grapes"), QuizOption("Mango", "mango")),
                    correctIndex = 0,
                    hintText = "Rabbits love to munch on this!"
                ),
                LearningQuizItem(
                    prompt = "Which fruit grows in a purple bunch?",
                    spokenPrompt = "Which fruit grows in a purple bunch?",
                    artKey = "grapes",
                    options = listOf(QuizOption("Apple", "apple"), QuizOption("Grapes", "grapes"), QuizOption("Tomato", "tomato"), QuizOption("Watermelon", "watermelon")),
                    correctIndex = 1,
                    hintText = "Small round berries hanging together!"
                ),
                LearningQuizItem(
                    prompt = "Which yellow fruit do you peel before eating?",
                    spokenPrompt = "Which yellow fruit do you peel before eating?",
                    artKey = "banana",
                    options = listOf(QuizOption("Carrot", "carrot"), QuizOption("Apple", "apple"), QuizOption("Banana", "banana"), QuizOption("Tomato", "tomato")),
                    correctIndex = 2,
                    hintText = "Curved like a happy yellow smile!"
                )
            )
        ),

        // 11. Body Parts
        LearningLesson(
            id = "a_body_parts",
            orderIndex = 11,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.SCIENCE,
            title = "My Body Parts",
            subtitle = "Eyes, ears, nose, hands, heart & more!",
            iconEmoji = "👀",
            accentColor = SkyPrimary,
            artKey = "eye",
            cards = listOf(
                LearningCard("bp_1", "Eyes", "We SEE with our eyes", "Eyes! We have two eyes to see the colorful world.", false, "eye", 0, SkyPrimary, "Blink to keep eyes clean!"),
                LearningCard("bp_2", "Ears", "We HEAR with our ears", "Ears! We hear music and voices with our ears.", false, "ear", 0, TangerineOrange, "Two ears on both sides of our head!"),
                LearningCard("bp_3", "Hands", "We HOLD & WAVE with hands", "Hands! We have ten fingers on two hands.", false, "hand", 0, MeadowGreen, "Always wash hands before meals!"),
                LearningCard("bp_4", "Heart", "Pumps blood inside us", "Heart! Your heart beats boom-boom all day.", false, "heart", 0, BerryPink, "About the size of your fist!"),
                LearningCard("bp_5", "Brain", "Helps us THINK & LEARN", "Brain! Your super brain solves puzzles!", false, "brain", 0, GrapeViolet, "Protected safely inside your head!"),
                LearningCard("bp_6", "Feet", "Helps us WALK & JUMP", "Feet! Two feet carry us everywhere.", false, "foot", 0, SunshineGold, "Each foot has 5 little toes!")
            ),
            matchPairs = listOf(
                DragMatchPair("Helps us See", "eye", "Eyes"),
                DragMatchPair("Helps us Hear", "ear", "Ears"),
                DragMatchPair("Helps us Clap", "hand", "Hands"),
                DragMatchPair("Helps us Think", "brain", "Brain")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("EYE", "E_E", "Y", "eye", "Eye", false, listOf("Y", "A", "I", "O")),
                SpellingChallengeItem("HAND", "HA_D", "N", "hand", "Hand", false, listOf("N", "M", "R", "L"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which body part helps us see rainbows?",
                    spokenPrompt = "Which body part helps us see rainbows?",
                    artKey = "eye",
                    options = listOf(QuizOption("Eyes", "eye"), QuizOption("Ears", "ear"), QuizOption("Feet", "foot"), QuizOption("Hands", "hand")),
                    correctIndex = 0,
                    hintText = "They are above your nose!"
                ),
                LearningQuizItem(
                    prompt = "Which body part helps us listen to music?",
                    spokenPrompt = "Which body part helps us listen to music?",
                    artKey = "ear",
                    options = listOf(QuizOption("Hands", "hand"), QuizOption("Ears", "ear"), QuizOption("Eyes", "eye"), QuizOption("Feet", "foot")),
                    correctIndex = 1,
                    hintText = "Sound goes right into them!"
                ),
                LearningQuizItem(
                    prompt = "How many fingers do we have on BOTH hands together?",
                    spokenPrompt = "How many fingers do we have on both hands together?",
                    artKey = "hand",
                    options = listOf(QuizOption("5"), QuizOption("8"), QuizOption("10"), QuizOption("12")),
                    correctIndex = 2,
                    hintText = "5 on the left + 5 on the right!"
                )
            )
        ),

        // 12. Days & Months
        LearningLesson(
            id = "a_days_months",
            orderIndex = 12,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.WORLD_GK,
            title = "Days & Months",
            subtitle = "7 days in a week & 12 months in a year!",
            iconEmoji = "📅",
            accentColor = SunshineGold,
            artKey = "calendar",
            cards = listOf(
                LearningCard("dm_1", "7 Days in a Week", "Mon • Tue • Wed • Thu • Fri • Sat • Sun", "Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday!", false, "calendar", 0, SkyPrimary, "Sunday is a fun holiday!"),
                LearningCard("dm_2", "Monday", "Day 1 of School Week", "Monday! Fresh start to a happy week.", false, "sun", 0, SunshineGold, "Monday comes after Sunday."),
                LearningCard("dm_3", "Saturday & Sunday", "The Weekend!", "Saturday and Sunday are the weekend days!", false, "balloon", 0, BerryPink, "Time for play and family fun!"),
                LearningCard("dm_4", "January", "Month 1 of the Year", "January is the very first month of the year!", false, "calendar", 0, SkyPrimary, "Happy New Year begins in January!"),
                LearningCard("dm_5", "July & August", "Rainy & Summer Fun", "July and August are right in the middle of the year.", false, "umbrella", 0, GrapeViolet, "12 months make 1 full year!"),
                LearningCard("dm_6", "December", "Month 12 — Last Month", "December is the twelfth and last month of the year!", false, "star", 0, MeadowGreen, "Winter fun and twinkling stars!")
            ),
            matchPairs = listOf(
                DragMatchPair("7 in a Week", "calendar", "Days"),
                DragMatchPair("First Month", "sun", "January"),
                DragMatchPair("Last Month", "star", "December"),
                DragMatchPair("Rainy Month Fun", "umbrella", "Monsoon")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("DAY", "D_Y", "A", "sun", "Day", false, listOf("A", "E", "O", "U")),
                SpellingChallengeItem("WEEK", "WE_K", "E", "calendar", "Week", false, listOf("E", "A", "I", "O"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "How many days are there in one week?",
                    spokenPrompt = "How many days are there in one week?",
                    artKey = "calendar",
                    options = listOf(QuizOption("5"), QuizOption("7"), QuizOption("10"), QuizOption("12")),
                    correctIndex = 1,
                    hintText = "Count Monday through Sunday!"
                ),
                LearningQuizItem(
                    prompt = "Which month is the FIRST month of the year?",
                    spokenPrompt = "Which month is the first month of the year?",
                    artKey = "calendar",
                    options = listOf(QuizOption("January"), QuizOption("March"), QuizOption("June"), QuizOption("December")),
                    correctIndex = 0,
                    hintText = "It starts with the letter J!"
                ),
                LearningQuizItem(
                    prompt = "How many months are in one full year?",
                    spokenPrompt = "How many months are in one full year?",
                    artKey = "star",
                    options = listOf(QuizOption("7"), QuizOption("10"), QuizOption("12"), QuizOption("24")),
                    correctIndex = 2,
                    hintText = "From January all the way to December!"
                )
            )
        ),

        // 13. Basic English Words
        LearningLesson(
            id = "a_basic_words",
            orderIndex = 13,
            ageGroup = AgeGroup.LITTLE_LEARNERS,
            subject = LearningSubject.ENGLISH,
            title = "Basic English Words",
            subtitle = "Read & speak everyday picture words!",
            iconEmoji = "📖",
            accentColor = GrapeViolet,
            artKey = "book",
            cards = listOf(
                LearningCard("bw_1", "SUN", "S - U - N", "Sun! The sun shines in the sky.", false, "sun", 0, SunshineGold, "3-letter sight word!"),
                LearningCard("bw_2", "BOOK", "B - O - O - K", "Book! I love reading a story book.", false, "book", 0, SkyPrimary, "Books take us on adventures!"),
                LearningCard("bw_3", "HOME", "H - O - M - E", "Home! Home sweet home.", false, "house", 0, TangerineOrange, "Where our family lives!"),
                LearningCard("bw_4", "TREE", "T - R - E - E", "Tree! A tall green tree.", false, "tree", 0, MeadowGreen, "Birds build nests in trees!"),
                LearningCard("bw_5", "CAR", "C - A - R", "Car! The red car zooms down the road.", false, "car", 0, BerryPink, "Beep beep!"),
                LearningCard("bw_6", "BOAT", "B - O - A - T", "Boat! The boat floats on blue water.", false, "boat", 0, SkyPrimary, "Row, row, row your boat!")
            ),
            matchPairs = listOf(
                DragMatchPair("Read Stories", "book", "BOOK"),
                DragMatchPair("Green Leaves", "tree", "TREE"),
                DragMatchPair("Sails on Water", "boat", "BOAT"),
                DragMatchPair("Drives on Road", "car", "CAR")
            ),
            spellingItems = listOf(
                SpellingChallengeItem("BOOK", "BO_K", "O", "book", "Book", false, listOf("O", "A", "E", "U")),
                SpellingChallengeItem("TREE", "TR_E", "E", "tree", "Tree", false, listOf("E", "A", "I", "O")),
                SpellingChallengeItem("CAR", "C_R", "A", "car", "Car", false, listOf("A", "O", "U", "E"))
            ),
            quizItems = listOf(
                LearningQuizItem(
                    prompt = "Which word matches the picture of a glowing sky star?",
                    spokenPrompt = "Which word matches the picture of the sun?",
                    artKey = "sun",
                    options = listOf(QuizOption("SUN", "sun"), QuizOption("CAR", "car"), QuizOption("BOOK", "book"), QuizOption("BOAT", "boat")),
                    correctIndex = 0,
                    hintText = "S - U - N!"
                ),
                LearningQuizItem(
                    prompt = "What do you read to enjoy stories?",
                    spokenPrompt = "What do you read to enjoy stories?",
                    artKey = "book",
                    options = listOf(QuizOption("TREE", "tree"), QuizOption("BOOK", "book"), QuizOption("CAR", "car"), QuizOption("SUN", "sun")),
                    correctIndex = 1,
                    hintText = "It has pages and starts with B!"
                ),
                LearningQuizItem(
                    prompt = "Which vehicle floats on water?",
                    spokenPrompt = "Which vehicle floats on water?",
                    artKey = "boat",
                    options = listOf(QuizOption("CAR", "car"), QuizOption("HOME", "house"), QuizOption("BOAT", "boat"), QuizOption("TREE", "tree")),
                    correctIndex = 2,
                    hintText = "B - O - A - T!"
                )
            )
        )
    )
}
