package com.blazify.music.constants

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.URI

class AimlApiProviderTest {
    @Test
    fun keyIsSentOnlyToTheAimlApiHostOverHttps() {
        val uri = URI(AimlApiBaseUrl)
        assertEquals("https", uri.scheme)
        // Exact host: the shared API key must not reach a look-alike or another provider's host
        assertEquals("api.aimlapi.com", uri.host)
        assertEquals(-1, uri.port)
        assertEquals("/v1/chat/completions", uri.path)
        assertEquals(null, uri.query)
        assertEquals(null, uri.userInfo)
    }

    @Test
    fun providerHasItsOwnNameAndDoesNotReplaceOpenRouter() {
        assertEquals("AI/ML API", AimlApiProviderName)
        assertNotEquals("OpenRouter", AimlApiProviderName)
        assertNotEquals(OpenRouterDefaultBaseUrl, AimlApiBaseUrl)
        assertEquals("https://openrouter.ai/api/v1/chat/completions", OpenRouterDefaultBaseUrl)
    }

    @Test
    fun modelListIsUsableForTranslation() {
        assertFalse(AimlApiModels.isEmpty())
        assertEquals(AimlApiModels.size, AimlApiModels.toSet().size)
        // The first entry is what the settings screen picks when the provider is selected
        assertEquals("google/gemini-2.5-flash-lite", AimlApiModels.first())
        AimlApiModels.forEach { model ->
            assertTrue(model, model.matches(Regex("^[a-z0-9-]+/[A-Za-z0-9._-]+$")))
        }
    }
}
