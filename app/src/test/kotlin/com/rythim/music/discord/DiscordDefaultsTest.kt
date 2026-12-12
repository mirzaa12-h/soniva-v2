package com.rythim.music.discord

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import java.net.URI

class DiscordDefaultsTest {
    @Test
    fun `default community button points to valid Soniva repository URL`() {
        val uri = URI(DiscordDefaults.BUTTON2_URL)

        assertEquals("https", uri.scheme)
        assertEquals("github.com", uri.host)
        assertEquals("/mirzaa12-h/soniva-v2", uri.path)
        assertFalse(DiscordDefaults.BUTTON2_URL.contains(' '))
        assertEquals("Visit Soniva", DiscordDefaults.BUTTON2_LABEL)
    }
}
