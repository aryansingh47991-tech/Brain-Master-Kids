package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Hindi-First Voice Learning Engine using Android TextToSpeech.
 * Defaults to warm, clear Hindi (hi-IN) voice for all instructions, phonics,
 * stories, studios, and celebrations with graceful fallback if TTS is unavailable.
 */
class VoiceEngine(context: Context) {

    @Volatile
    var isEnabled: Boolean = true

    @Volatile
    var forceHindi: Boolean = true

    @Volatile
    private var isReady: Boolean = false

    @Volatile
    private var lastText: String = ""

    @Volatile
    private var lastIsHindi: Boolean = true

    private var tts: TextToSpeech? = null
    private val hindiIndiaLocale = Locale("hi", "IN")
    private val hindiGenericLocale = Locale("hi")

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    isReady = true
                    runCatching {
                        tts?.setSpeechRate(0.90f) // Gentle, clear kid-friendly pace
                        tts?.setPitch(1.06f)      // Warm friendly tone
                        applyPreferredLocale(useHindi = true)
                    }
                }
            }
        }
    }

    private fun applyPreferredLocale(useHindi: Boolean) {
        val engine = tts ?: return
        if (useHindi) {
            when {
                engine.isLanguageAvailable(hindiIndiaLocale) >= TextToSpeech.LANG_AVAILABLE -> {
                    engine.language = hindiIndiaLocale
                }
                engine.isLanguageAvailable(hindiGenericLocale) >= TextToSpeech.LANG_AVAILABLE -> {
                    engine.language = hindiGenericLocale
                }
                else -> {
                    engine.language = Locale.getDefault()
                }
            }
        } else {
            if (engine.isLanguageAvailable(Locale.US) >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = Locale.US
            } else {
                engine.language = Locale.getDefault()
            }
        }
    }

    fun speak(text: String, isHindi: Boolean = true) {
        if (text.isBlank()) return
        val useHindi = forceHindi || isHindi
        val spokenOutput = if (useHindi) HindiVoiceHelper.toHindiSpeech(text) else text
        lastText = spokenOutput
        lastIsHindi = useHindi
        if (!isEnabled || !isReady) return

        runCatching {
            val engine = tts ?: return@runCatching
            applyPreferredLocale(useHindi = useHindi)
            engine.speak(spokenOutput, TextToSpeech.QUEUE_FLUSH, null, "bmk_voice_${System.currentTimeMillis()}")
        }
    }

    fun speakEnglish(text: String) = speak(text, isHindi = forceHindi)

    fun speakHindi(text: String) = speak(text, isHindi = true)

    fun repeatLast(): Boolean {
        if (lastText.isBlank()) return false
        speak(lastText, lastIsHindi)
        return true
    }

    fun stop() {
        runCatching { tts?.stop() }
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
            tts = null
            isReady = false
        }
    }
}
