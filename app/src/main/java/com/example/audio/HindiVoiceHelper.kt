package com.example.audio

import com.example.model.MascotCharacter

/**
 * Provides natural, child-friendly Hindi (hi-IN) voice phrases, counting (1–100),
 * multiplication tables (pahada), mascot greetings, and automatic Hindi voice adaptation
 * for educational flashcards & quizzes.
 */
object HindiVoiceHelper {

    private val hindiNumbers1To100 = arrayOf(
        "शून्य",
        "एक", "दो", "तीन", "चार", "पाँच", "छह", "सात", "आठ", "नौ", "दस",
        "ग्यारह", "बारह", "तेरह", "चौदह", "पंद्रह", "सोलह", "सत्रह", "अठारह", "उन्नीस", "बीस",
        "इक्कीस", "बाईस", "तेईस", "चौबीस", "पच्चीस", "छब्बीस", "सत्ताईस", "अट्ठाईस", "उनतीस", "तीस",
        "इकतीस", "बत्तीस", "तैंतीस", "चौंतीस", "पैंतीस", "छत्तीस", "सैंतीस", "अड़तीस", "उनतालीस", "चालीस",
        "इकतालीस", "बयालीस", "तैंतालीस", "चवालीस", "पैंतालीस", "छियालीस", "सैंतालीस", "अड़तालीस", "उनचास", "पचास",
        "इक्यावन", "बावन", "तिरपन", "चौवन", "पचपन", "छप्पन", "सत्तावन", "अट्ठावन", "उनसठ", "साठ",
        "इकसठ", "बासठ", "तिरसठ", "चौंसठ", "पैंसठ", "छियासठ", "सड़सठ", "अड़सठ", "उनहत्तर", "सत्तर",
        "इकहत्तर", "बहत्तर", "तिहत्तर", "चौहत्तर", "पचहत्तर", "छिहत्तर", "सतहत्तर", "अठहत्तर", "उनासी", "अस्सी",
        "इक्यासी", "बयासी", "तिरासी", "चौरासी", "पचासी", "छियासी", "सतासी", "अठासी", "नवासी", "नब्बे",
        "इक्यानवे", "बानवे", "तिरानवे", "चौरानवे", "पचानवे", "छियानवे", "सत्तानवे", "अट्ठानवे", "निन्यानवे", "सौ"
    )

    fun numberToHindiWord(n: Int): String {
        return if (n in 0..100) hindiNumbers1To100[n] else n.toString()
    }

    fun tableHeaderHindi(table: Int): String = "${numberToHindiWord(table)} का पहाड़ा"

    fun tableStepHindi(table: Int, multiplier: Int, answer: Int): String =
        "$table गुणा $multiplier बराबर $answer"

    fun mascotGreetingHindi(mascot: MascotCharacter): String = when (mascot) {
        MascotCharacter.FUZZY -> "नमस्ते दोस्त! मैं फ़ज़ी हूँ, चलो मज़ेदार पज़ल खेलते हैं!"
        MascotCharacter.PANDI -> "नमस्ते! मैं पांडी हूँ, चलो साथ मिलकर खेलें और सीखें!"
        MascotCharacter.BOBO -> "हाय दोस्त! मैं बोबो हूँ, चलो नया खेल शुरू करें!"
        MascotCharacter.LEO -> "दहाड़! मैं लियो हूँ, तुम एक सुपर ब्रेन मास्टर हो!"
    }

    fun containsDevanagari(text: String): Boolean =
        text.any { it in '\u0900'..'\u097F' }

    /**
     * Converts English educational phonics/sentences into natural Hindi-accented / Devanagari
     * spoken phrasing so the Hindi TTS voice reads everything smoothly and warmly.
     */
    fun toHindiSpeech(raw: String): String {
        val text = raw.trim()
        if (text.isEmpty() || containsDevanagari(text)) return text

        // Handle "A for Apple." phonics pattern cleanly in Devanagari
        val phonicsMatch = Regex("^([A-Za-z])\\s+for\\s+([A-Za-z ]+).*$").find(text)
        if (phonicsMatch != null) {
            val letter = phonicsMatch.groupValues[1].uppercase()
            val word = phonicsMatch.groupValues[2].trim()
            val hindiWord = commonWordToHindi(word)
            return "$letter फॉर $hindiWord"
        }

        // Handle simple single-word / short labels
        val directWord = commonWordToHindi(text.trimEnd('.', '!', '?'))
        if (directWord != text.trimEnd('.', '!', '?')) {
            return directWord
        }

        // Convert common math & quiz connectors for smooth Hindi TTS delivery
        return text
            .replace("plus", "जमा", ignoreCase = true)
            .replace("minus", "घटा", ignoreCase = true)
            .replace("times", "गुणा", ignoreCase = true)
            .replace("equals", "बराबर", ignoreCase = true)
            .replace("divided by", "भाग", ignoreCase = true)
            .replace("What is", "बताओ", ignoreCase = true)
            .replace("Which picture starts with", "कौन सा चित्र शुरू होता है", ignoreCase = true)
            .replace("Which animal", "कौन सा जानवर", ignoreCase = true)
            .replace("Which shape", "कौन सा आकार", ignoreCase = true)
            .replace("Which fruit", "कौन सा फल", ignoreCase = true)
            .replace("Which body part", "शरीर का कौन सा अंग", ignoreCase = true)
            .replace("How many", "कितने", ignoreCase = true)
            .replace("is for what", "से क्या होता है", ignoreCase = true)
            .replace("the letter", "अक्षर", ignoreCase = true)
    }

    private fun commonWordToHindi(word: String): String = when (word.lowercase()) {
        "apple" -> "एप्पल, यानी सेब"
        "ball" -> "बॉल, यानी गेंद"
        "cat" -> "कैट, यानी बिल्ली"
        "dog" -> "डॉग, यानी कुत्ता"
        "elephant" -> "एलीफेंट, यानी हाथी"
        "fish" -> "फिश, यानी मछली"
        "grapes" -> "ग्रेप्स, यानी अंगूर"
        "hat" -> "हैट, यानी टोपी"
        "ice cream" -> "आइसक्रीम"
        "jug" -> "जग"
        "kite" -> "काइट, यानी पतंग"
        "lion" -> "लायन, यानी शेर"
        "mango" -> "मैंगो, यानी आम"
        "nest" -> "नेस्ट, यानी घोंसला"
        "orange" -> "ऑरेंज, यानी संतरा"
        "parrot" -> "पैरेट, यानी तोता"
        "queen" -> "क्वीन, यानी रानी"
        "rabbit" -> "रैबिट, यानी खरगोश"
        "sun" -> "सन, यानी सूरज"
        "tiger" -> "टाइगर, यानी बाघ"
        "umbrella" -> "अम्ब्रेला, यानी छाता"
        "van" -> "वैन"
        "watch" -> "वॉच, यानी घड़ी"
        "xylophone" -> "ज़ाइलोफ़ोन"
        "yak" -> "याक"
        "zebra" -> "ज़ेब्रा"
        "red" -> "लाल रंग"
        "blue" -> "नीला रंग"
        "yellow" -> "पीला रंग"
        "green" -> "हरा रंग"
        "purple" -> "बैंगनी रंग"
        "pink" -> "गुलाबी रंग"
        "circle" -> "गोलाकार, यानी सर्कल"
        "square" -> "वर्ग, यानी स्क्वायर"
        "triangle" -> "त्रिभुज, यानी ट्रायंगल"
        "star" -> "तारा, यानी स्टार"
        "banana" -> "केला"
        "carrot" -> "गाजर"
        "tomato" -> "टमाटर"
        "watermelon" -> "तरबूज़"
        "flower" -> "फूल"
        "butterfly" -> "तितली"
        "tree" -> "पेड़"
        "moon" -> "चाँद"
        "earth" -> "पृथ्वी"
        "saturn" -> "शनि ग्रह"
        "rocket" -> "रॉकेट"
        "book" -> "किताब"
        "car" -> "कार"
        "boat" -> "नाव"
        else -> word
    }
}
