package com.ghostmax;

import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** #16: Provider-Register und URL-Normalisierung - die Logik, die jede Anfrage durchlaeuft. */
public class ApiClientTest {

    private static final Set<String> TYPES = new HashSet<>(Arrays.asList("openai", "gemini", "anthropic", "local", "uai"));

    // ---------- normalizeUrl ----------

    @Test public void openaiBaseGetsEndpointAppended() {
        assertEquals("https://api.example.com/v1/chat/completions", ApiClient.normalizeUrl("https://api.example.com/v1", "openai"));
        assertEquals("https://api.example.com/v1/chat/completions", ApiClient.normalizeUrl("https://api.example.com/v1/", "openai"));
    }

    @Test public void openaiFullUrlUnchanged() {
        String u = "https://openrouter.ai/api/v1/chat/completions";
        assertEquals(u, ApiClient.normalizeUrl(u, "openai"));
    }

    @Test public void geminiBaseGetsGenerateContent() {
        assertEquals("https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent",
                ApiClient.normalizeUrl("https://generativelanguage.googleapis.com/v1beta", "gemini"));
        // bereits vollstaendig: unveraendert
        String full = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";
        assertEquals(full, ApiClient.normalizeUrl(full, "gemini"));
    }

    @Test public void anthropicBaseGetsMessages() {
        assertEquals("https://api.anthropic.com/v1/messages", ApiClient.normalizeUrl("https://api.anthropic.com/v1", "anthropic"));
        assertEquals("https://api.anthropic.com/v1/messages", ApiClient.normalizeUrl("https://api.anthropic.com/v1/messages", "anthropic"));
    }

    @Test public void localBaseGetsCompletion() {
        assertEquals("http://127.0.0.1:8080/completion", ApiClient.normalizeUrl("http://127.0.0.1:8080", "local"));
        assertEquals("http://127.0.0.1:8080/chat/completions", ApiClient.normalizeUrl("http://127.0.0.1:8080/chat/completions", "local"));
    }

    @Test public void uaiBaseIsReducedToProjectRoot() {
        String root = "https://xpasfhcxsldtjymqemey.supabase.co";
        assertEquals(root, ApiClient.normalizeUrl(root, "uai"));
        assertEquals(root, ApiClient.normalizeUrl(root + "/functions/v1", "uai"));
        assertEquals(root, ApiClient.normalizeUrl(root + "/functions/v1/chat-streaming", "uai"));
    }

    @Test public void nullAndEmptyPassThrough() {
        assertNull(ApiClient.normalizeUrl(null, "openai"));
        assertEquals("", ApiClient.normalizeUrl("   ", "openai"));
    }

    // ---------- Register ----------

    @Test public void registerHasExpectedSize() {
        assertTrue(ApiClient.ALL_PROVIDERS.length >= 38);
        assertEquals(ApiClient.ALL_PROVIDERS.length, ApiClient.getBuiltinNames().size());
    }

    @Test public void registerEntriesAreComplete() {
        for (String name : ApiClient.ALL_PROVIDERS) {
            ProviderInfo p = ApiClient.getBuiltin(name);
            assertNotNull(name, p);
            assertEquals(name, p.name);
            assertTrue(name + ": baseUrl leer", p.baseUrl.startsWith("http://") || p.baseUrl.startsWith("https://"));
            assertTrue(name + ": type " + p.type, TYPES.contains(p.type));
            assertTrue(name + ": freeInfo leer", p.freeInfo != null && !p.freeInfo.isEmpty());
            if (!"LocalLLM".equals(name)) assertFalse(name + ": model leer", p.model.isEmpty());
            if (p.needsKey) {
                assertTrue(name + ": keyHint leer", p.keyHint != null && !p.keyHint.isEmpty());
                assertTrue(name + ": keyUrl leer", p.keyUrl != null && !p.keyUrl.isEmpty());
            } else {
                assertTrue(name + " braucht keinen Key, hat aber einen Typ mit Key-Pflicht: " + p.type,
                        p.type.equals("openai") || p.type.equals("local"));
                assertEquals(name + ": keyUrl sollte leer sein", "", p.keyUrl);
            }
        }
    }

    @Test public void protocolTypesAreConsistent() {
        assertEquals("openai", ApiClient.getBuiltin("OpenRouter").type);
        assertEquals("gemini", ApiClient.getBuiltin("Google").type);
        assertEquals("gemini", ApiClient.getBuiltin("Gemini").type);
        assertEquals("anthropic", ApiClient.getBuiltin("Anthropic").type);
        assertEquals("local", ApiClient.getBuiltin("LocalLLM").type);
        assertEquals("uai", ApiClient.getBuiltin("Uncensored.ai").type);
        assertFalse(ApiClient.getBuiltin("Pollinations").needsKey);
        assertFalse(ApiClient.getBuiltin("LocalLLM").needsKey);
        assertEquals("email:passwort", ApiClient.getBuiltin("Uncensored.ai").keyHint);
    }

    @Test public void freeProvidersAreMarkedFree() {
        for (String p : new String[]{"Pollinations", "OpenRouter", "Groq", "GitHub Models", "NVIDIA NIM", "HuggingFace",
                "SambaNova", "Z.ai", "DashScope", "ModelScope", "SiliconFlow", "Chutes", "Glama", "Synthetic",
                "Inference.net", "Venice AI", "Featherless", "ElectronHub", "NagaAI", "Cerebras", "Mistral", "Cohere", "Scaleway"}) {
            ProviderInfo b = ApiClient.getBuiltin(p);
            assertNotNull(p, b);
            assertTrue(p + ": freeInfo sollte 'Gratis' enthalten: " + b.freeInfo, b.freeInfo.toLowerCase(Locale.GERMAN).contains("gratis"));
        }
    }

    @Test public void defaultsDelegateToRegister() {
        for (String name : ApiClient.ALL_PROVIDERS) {
            assertEquals(ApiClient.getBuiltin(name).baseUrl, ApiClient.getDefaultUrl(name));
            assertEquals(ApiClient.getBuiltin(name).model, ApiClient.getDefaultModel(name));
        }
        assertEquals("", ApiClient.getDefaultUrl("Gibt es nicht"));
    }

    @Test public void everyCatalogProviderIsRegistered() {
        for (String p : ModelCatalog.getProviders()) assertTrue("nicht registriert: " + p, Arrays.asList(ApiClient.ALL_PROVIDERS).contains(p));
    }
}
