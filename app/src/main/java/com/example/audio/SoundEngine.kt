package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Child-friendly procedural audio synthesizer using Android AudioTrack.
 * Features:
 * 1) Cheerful looping music-box background melody with independent mute & app-lifecycle pause/resume.
 * 2) Crisp xylophone button pops, chimes, gentle error boings, level-unlock sparkles, and victory fanfares.
 */
class SoundEngine {

    @Volatile
    var isEnabled: Boolean = true

    @Volatile
    var isMusicEnabled: Boolean = true

    @Volatile
    private var isAppForeground: Boolean = true

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sampleRate = 22050
    private var musicJob: Job? = null

    fun setAppForeground(foreground: Boolean) {
        isAppForeground = foreground
        syncBackgroundMusic()
    }

    fun updateMusicEnabled(enabled: Boolean) {
        isMusicEnabled = enabled
        syncBackgroundMusic()
    }

    @Synchronized
    fun syncBackgroundMusic() {
        if (isMusicEnabled && isAppForeground) {
            if (musicJob?.isActive != true) {
                startBackgroundMusicLoop()
            }
        } else {
            musicJob?.cancel()
            musicJob = null
        }
    }

    private fun startBackgroundMusicLoop() {
        // Gentle cheerful fantasy music-box loop in C major pentatonic (soft volume so SFX shine!)
        val melody = listOf(
            523.25 to 360, // C5
            659.25 to 360, // E5
            783.99 to 360, // G5
            659.25 to 360, // E5
            587.33 to 360, // D5
            659.25 to 360, // E5
            523.25 to 540, // C5
            0.0 to 180,    // rest
            587.33 to 360, // D5
            783.99 to 360, // G5
            880.00 to 360, // A5
            783.99 to 360, // G5
            659.25 to 360, // E5
            587.33 to 360, // D5
            523.25 to 560, // C5
            0.0 to 200     // rest
        )

        musicJob = scope.launch {
            var track: AudioTrack? = null
            try {
                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                )
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(maxOf(minBuf * 2, sampleRate / 2))
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                track.play()

                var idx = 0
                while (isActive && isMusicEnabled && isAppForeground) {
                    val (freq, ms) = melody[idx % melody.size]
                    val bassFreq = if ((idx / 4) % 2 == 0) 261.63 else 196.00 // soft C4 / G3 accompaniment
                    val count = (sampleRate * ms) / 1000
                    val buf = ShortArray(count)
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val norm = i.toDouble() / count.coerceAtLeast(1)
                        val env = (norm * 18.0).coerceAtMost(1.0) * exp(-2.8 * norm)
                        val melodyWave = if (freq > 0.0) {
                            (sin(2.0 * PI * freq * t) * 0.78 + sin(2.0 * PI * freq * 2.0 * t) * 0.22) * env
                        } else 0.0
                        val bassEnv = (norm * 10.0).coerceAtMost(1.0) * exp(-1.6 * norm)
                        val bassWave = sin(2.0 * PI * bassFreq * t) * bassEnv * 0.35
                        val mixed = (melodyWave + bassWave) * 0.14 * Short.MAX_VALUE
                        buf[i] = mixed.toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                    track.write(buf, 0, buf.size)
                    idx++
                }
            } catch (_: Throwable) {
                // Gracefully ignore audio errors on headless/restricted devices
            } finally {
                runCatching {
                    track?.pause()
                    track?.flush()
                    track?.stop()
                    track?.release()
                }
            }
        }
    }

    fun playTap() = playNotes(
        listOf(Note(660.0, 55, 0.35f))
    )

    fun playFlip() = playNotes(
        listOf(Note(440.0, 45, 0.28f), Note(587.3, 55, 0.30f))
    )

    fun playMatch() = playNotes(
        listOf(Note(523.25, 75, 0.38f), Note(659.25, 95, 0.42f))
    )

    fun playCorrect() = playNotes(
        listOf(
            Note(523.25, 70, 0.40f),
            Note(659.25, 70, 0.40f),
            Note(783.99, 120, 0.45f)
        )
    )

    fun playWrong() = playNotes(
        listOf(
            Note(310.0, 95, 0.32f),
            Note(245.0, 130, 0.28f)
        )
    )

    fun playHint() = playNotes(
        listOf(
            Note(783.99, 65, 0.35f),
            Note(987.77, 65, 0.35f),
            Note(1174.66, 130, 0.40f)
        )
    )

    fun playCoin() = playNotes(
        listOf(
            Note(987.77, 60, 0.35f),
            Note(1318.51, 140, 0.40f)
        )
    )

    fun playUnlock() = playNotes(
        listOf(
            Note(659.25, 70, 0.38f),
            Note(880.00, 70, 0.40f),
            Note(1046.50, 90, 0.44f),
            Note(1318.51, 170, 0.48f)
        )
    )

    fun playVictory() = playNotes(
        listOf(
            Note(523.25, 90, 0.42f),
            Note(659.25, 90, 0.42f),
            Note(783.99, 90, 0.42f),
            Note(1046.50, 140, 0.48f),
            Note(783.99, 80, 0.38f),
            Note(1046.50, 260, 0.50f)
        )
    )

    fun playPianoNote(freqHz: Double, durationMs: Int = 260) = playNotes(
        listOf(Note(freqHz, durationMs, 0.46f))
    )

    fun playDrumBeat(high: Boolean = false) = playNotes(
        listOf(Note(if (high) 220.0 else 135.0, 90, 0.50f))
    )

    private data class Note(
        val freqHz: Double,
        val durationMs: Int,
        val amplitude: Float
    )

    private fun playNotes(notes: List<Note>) {
        if (!isEnabled) return
        scope.launch {
            runCatching {
                val totalSamples = notes.sumOf { (sampleRate * it.durationMs) / 1000 }
                if (totalSamples <= 0) return@runCatching
                val pcm = ShortArray(totalSamples)
                var offset = 0
                for (note in notes) {
                    val count = (sampleRate * note.durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val normPos = i.toDouble() / count.coerceAtLeast(1)
                        val attack = (normPos * 14.0).coerceAtMost(1.0)
                        val decay = exp(-3.2 * normPos)
                        val env = attack * decay
                        val wave = sin(2.0 * PI * note.freqHz * t) * 0.8 +
                            sin(2.0 * PI * note.freqHz * 2.0 * t) * 0.2
                        val sample = (wave * env * note.amplitude * Short.MAX_VALUE)
                            .toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        if (offset + i < pcm.size) {
                            pcm[offset + i] = sample.toShort()
                        }
                    }
                    offset += count
                }

                val byteCount = pcm.size * 2
                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                )
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(maxOf(byteCount, minBuf))
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val totalMs = notes.sumOf { it.durationMs }.toLong() + 80L
                kotlinx.coroutines.delay(totalMs)
                track.stop()
                track.release()
            }
        }
    }
}
