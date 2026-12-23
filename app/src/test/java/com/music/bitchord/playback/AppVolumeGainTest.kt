package com.music.bitchord.playback

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class AppVolumeGainTest {

    @After
    fun restoreUnity() {
        AppVolumeGain.set(1f)
    }

    @Test
    fun `half gain scales every sample`() {
        AppVolumeGain.set(0.5f)
        val samples = floatArrayOf(0.8f, -0.4f, 0.2f, -1f)
        AppVolumeGain.apply(samples, samples.size)
        assertEquals(0.4f, samples[0], 1e-6f)
        assertEquals(-0.2f, samples[1], 1e-6f)
        assertEquals(0.1f, samples[2], 1e-6f)
        assertEquals(-0.5f, samples[3], 1e-6f)
    }

    @Test
    fun `unity gain leaves samples unchanged`() {
        AppVolumeGain.set(1f)
        val samples = floatArrayOf(0.8f, -0.4f)
        AppVolumeGain.apply(samples, samples.size)
        assertEquals(0.8f, samples[0], 0f)
        assertEquals(-0.4f, samples[1], 0f)
    }

    @Test
    fun `zero gain silences the block`() {
        AppVolumeGain.set(0f)
        val samples = floatArrayOf(0.8f, -0.4f)
        AppVolumeGain.apply(samples, samples.size)
        assertEquals(0f, samples[0], 0f)
        assertEquals(0f, samples[1], 0f)
    }
}
