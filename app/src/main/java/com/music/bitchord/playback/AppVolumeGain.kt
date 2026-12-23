package com.music.bitchord.playback

/**
 * In-app playback gain, independent of the phone's media stream volume.
 *
 * Device volume can stay at 100% while this sits at 50%, and only BitChord
 * plays quieter. Crossfade, Automix and the sleep timer still write
 * [androidx.media3.common.Player.volume] as 0..1 fade gains; this stage is
 * applied afterwards in the DSP chain so those fades keep working.
 *
 * Bit-perfect / exclusive USB never enters that chain, so this gain is not
 * applied there — volume stays with the DAC.
 */
object AppVolumeGain {
    @Volatile
    var gain: Float = 1f
        private set

    fun set(value: Float) {
        gain = value.coerceIn(0f, 1f)
    }

    fun apply(samples: FloatArray, sampleCount: Int) {
        val g = gain
        if (g >= 0.9999f || sampleCount <= 0) return
        if (g <= 0.0001f) {
            samples.fill(0f, 0, sampleCount)
            return
        }
        for (i in 0 until sampleCount) {
            samples[i] *= g
        }
    }
}
