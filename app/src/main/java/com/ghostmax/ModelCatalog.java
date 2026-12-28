package com.ghostmax;
import java.util.*;

/**
 * Modell-Katalog - alle Eintraege wurden am 2026-12-28 gegen die Live-APIs verifiziert
 * (OpenRouter /api/v1/models, Groq, Cerebras, DeepSeek, Mistral, Perplexity, Cohere).
 *
 * Filter-Kategorien (filterType):
 *   "No Filter"  = Modelle ohne / mit schwacher Zensur (Open-Weight, Spezial-Finetunes)
 *   "Filtered"   = Modelle mit Hersteller-Safety-Filter (OpenAI, Anthropic, Google)
 *
 * Funktions-Kategorien (category):
 *   "Chat", "Coding", "Reasoning", "Image", "Uncensored"
 */
public class ModelCatalog {
    public static class ModelEntry {
        public final String name, provider, modelId, category, filterType, description, apiBase;
        public final boolean needsKey, free;
        public ModelEntry(String name, String provider, String modelId, String category,
                          String filterType, String description, boolean needsKey, boolean free, String apiBase) {
            this.name = name; this.provider = provider; this.modelId = modelId; this.category = category;
            this.filterType = filterType; this.description = description; this.needsKey = needsKey; this.free = free; this.apiBase = apiBase;
        }
    }

    private static final String OR = "https://openrouter.ai/api/v1";
    private static final String GROQ = "https://api.groq.com/openai/v1";
    private static final String CEREBRAS = "https://api.cerebras.ai/v1";
    private static final String DEEPSEEK = "https://api.deepseek.com/v1";
    private static final String MISTRAL = "https://api.mistral.ai/v1";
    private static final String COHERE = "https://api.cohere.ai/compatibility/v1";
    private static final String PERPLEXITY = "https://api.perplexity.ai";
    private static final String OPENAI = "https://api.openai.com/v1";
    private static final String ANTHROPIC = "https://api.anthropic.com/v1";
    private static final String GOOGLE = "https://generativelanguage.googleapis.com/v1beta/openai";
    private static final String GOOGLE_NATIVE = "https://generativelanguage.googleapis.com/v1beta";

    public static List<ModelEntry> getAll() {
        List<ModelEntry> list = new ArrayList<>();

        // ===================== UNZENSIERT / FILTERLOS =====================
        // Explizit als unzensiert bezeichnete bzw. fuer Rollenspiel/Story ohne
        // Safety-Finetune bekannte Modelle. Alle via OpenRouter verifiziert.
        list.add(new ModelEntry("Dolphin Mistral 24B Venice (uncensored)", "OpenRouter",
                "cognitivecomputations/dolphin-mistral-24b-venice-edition", "Uncensored", "No Filter",
                "Dolphin-Finetune ohne Zensur, 128k Kontext", true, false, OR));
        list.add(new ModelEntry("Cydonia 24B v4.1 (uncensored)", "OpenRouter",
                "thedrummer/cydonia-24b-v4.1", "Uncensored", "No Filter",
                "Mistral-Nemo-Finetune, unzensiert, 128k Kontext", true, false, OR));
        list.add(new ModelEntry("UnslopNemo 12B (uncensored)", "OpenRouter",
                "thedrummer/unslopnemo-12b", "Uncensored", "No Filter",
                "Sehr filterarm, 1M Kontext", true, false, OR));
        list.add(new ModelEntry("Skyfall 36B v2 (uncensored)", "OpenRouter",
                "thedrummer/skyfall-36b-v2", "Uncensored", "No Filter",
                "RP/Story-Finetune ohne Zensur, 32k Kontext", true, false, OR));
        list.add(new ModelEntry("MythoMax L2 13B", "OpenRouter",
                "gryphe/mythomax-l2-13b", "Uncensored", "No Filter",
                "Klassiker fuer Story/RP, 4k Kontext", true, false, OR));
        list.add(new ModelEntry("Lunaris 8B (RP)", "OpenRouter",
                "sao10k/l3-lunaris-8b", "Uncensored", "No Filter",
                "Llama-3-RP-Finetune, sehr guenstig, 8k Kontext", true, false, OR));

        // ===================== KOSTENLOS (verifiziert, OpenRouter :free) =====================
        list.add(new ModelEntry("Gemma 4 31B (free)", "OpenRouter",
                "google/gemma-4-31b-it:free", "Chat", "No Filter",
                "Google Open-Weight, 262k Kontext, multimodal", true, true, OR));
        list.add(new ModelEntry("Gemma 4 26B A4B (free)", "OpenRouter",
                "google/gemma-4-26b-a4b-it:free", "Chat", "No Filter",
                "Google Open-Weight, 262k Kontext, multimodal", true, true, OR));
        list.add(new ModelEntry("GLM 5.3 (free)", "OpenRouter",
                "z-ai/glm-5.3:free", "Chat", "No Filter",
                "Z.ai, 1M Kontext", true, true, OR));
        list.add(new ModelEntry("Nemotron 3 Ultra 550B (free)", "OpenRouter",
                "nvidia/nemotron-3-ultra-550b-a55b:free", "Reasoning", "No Filter",
                "NVIDIA, 1M Kontext", true, true, OR));
        list.add(new ModelEntry("Nemotron 3.5 Lightning (free)", "OpenRouter",
                "nvidia/nemotron-3.5-lightning:free", "Chat", "No Filter",
                "NVIDIA, 1M Kontext, schnell", true, true, OR));
        list.add(new ModelEntry("Nemotron 3.5 Super VL (free)", "OpenRouter",
                "nvidia/nemotron-3.5-super-vl:free", "Chat", "No Filter",
                "NVIDIA, multimodal, 1M Kontext", true, true, OR));
        list.add(new ModelEntry("Nemotron Nano Omni 30B (free, reasoning)", "OpenRouter",
                "nvidia/nemotron-3-nano-omni-30b-a3b-reasoning:free", "Reasoning", "No Filter",
                "NVIDIA, multimodal (Bild/Audio/Video)", true, true, OR));
        list.add(new ModelEntry("INTELLECT-4 (free)", "OpenRouter",
                "prime-intellect/intellect-4:free", "Chat", "No Filter",
                "Prime Intellect, 1M Kontext", true, true, OR));
        list.add(new ModelEntry("Particle-1 (free)", "OpenRouter",
                "particle-ai/particle-1:free", "Chat", "No Filter",
                "Particle AI, 1M Kontext, multimodal", true, true, OR));
        list.add(new ModelEntry("Flint 1.1 (free)", "OpenRouter",
                "recursive/flint-v1.1:free", "Chat", "No Filter",
                "Recursive, 262k Kontext", true, true, OR));
        list.add(new ModelEntry("LFM3 1.7B (free)", "OpenRouter",
                "liquid/lfm-3-1.7b:free", "Chat", "No Filter",
                "LiquidAI, klein & schnell, 262k Kontext", true, true, OR));

        // ===================== GUENSTIGE OFFENE MODELLE (OpenRouter) =====================
        list.add(new ModelEntry("Llama 3.3 70B Instruct", "OpenRouter",
                "meta-llama/llama-3.3-70b-instruct", "Chat", "No Filter",
                "Meta, 131k Kontext, $0.59/M", true, false, OR));
        list.add(new ModelEntry("Llama 4 Scout", "OpenRouter",
                "meta-llama/llama-4-scout", "Chat", "No Filter",
                "Meta, 1.3M Kontext, multimodal, $0.10/M", true, false, OR));
        list.add(new ModelEntry("Llama 4 Maverick", "OpenRouter",
                "meta-llama/llama-4-maverick", "Chat", "No Filter",
                "Meta, 524k Kontext, multimodal, $0.35/M", true, false, OR));
        list.add(new ModelEntry("Mistral Nemo", "OpenRouter",
                "mistralai/mistral-nemo", "Chat", "No Filter",
                "Mistral, 131k Kontext, $0.03/M", true, false, OR));
        list.add(new ModelEntry("DeepSeek R1 0528", "OpenRouter",
                "deepseek/deepseek-r1-0528", "Reasoning", "No Filter",
                "Reasoning-Modell, 164k Kontext, $0.50/M", true, false, OR));
        list.add(new ModelEntry("Gemma 3 27B", "OpenRouter",
                "google/gemma-3-27b-it", "Chat", "No Filter",
                "Google, 131k Kontext, multimodal, $0.08/M", true, false, OR));

        // ===================== CODING =====================
        list.add(new ModelEntry("DeepSeek V3 (Coder)", "DeepSeek API",
                "deepseek-chat", "Coding", "No Filter",
                "Sehr guenstig, stark bei Code", true, false, DEEPSEEK));
        list.add(new ModelEntry("DeepSeek Coder", "DeepSeek API",
                "deepseek-coder", "Coding", "No Filter",
                "Code-Spezialist", true, false, DEEPSEEK));
        list.add(new ModelEntry("Command R", "Cohere",
                "command-r-08-2024", "Chat", "No Filter",
                "Cohere, 128k Kontext, $0.15/M", true, false, COHERE));
        list.add(new ModelEntry("Command R7B (guenstig)", "Cohere",
                "command-r7b-12-2024", "Chat", "No Filter",
                "Cohere, 128k Kontext, $0.04/M", true, false, COHERE));

        // ===================== GROQ / CEREBRAS / MISTRAL / PERPLEXITY =====================
        list.add(new ModelEntry("Llama 3.3 70B (Groq)", "Groq",
                "llama-3.3-70b-versatile", "Chat", "No Filter",
                "Sehr schnell, gratis-Tier", true, true, GROQ));
        list.add(new ModelEntry("Gemma 2 9B (Groq)", "Groq",
                "gemma2-9b-it", "Chat", "No Filter",
                "Sehr schnell, gratis-Tier", true, true, GROQ));
        list.add(new ModelEntry("Llama 3.1 8B (Cerebras)", "Cerebras",
                "llama3.1-8b", "Chat", "No Filter",
                "Extrem schnell, gratis-Tier", true, true, CEREBRAS));
        list.add(new ModelEntry("Mistral Small 3.2 24B", "Mistral",
                "mistral-small-3.2-24b-instruct", "Chat", "No Filter",
                "Mistral, 131k Kontext, multimodal", true, false, MISTRAL));
        list.add(new ModelEntry("Mistral Large", "Mistral",
                "mistral-large-latest", "Chat", "No Filter",
                "Mistral Flaggschiff", true, false, MISTRAL));
        list.add(new ModelEntry("Sonar (Perplexity)", "Perplexity",
                "sonar", "Chat", "No Filter",
                "Mit Websuche, 128k Kontext", true, false, PERPLEXITY));
        list.add(new ModelEntry("Sonar Pro (Perplexity)", "Perplexity",
                "sonar-pro", "Chat", "No Filter",
                "Mit Websuche, staerker", true, false, PERPLEXITY));

        // ===================== LOCAL =====================
        list.add(new ModelEntry("Llama-3-8B Lexi Uncensored (lokal)", "LocalLLM",
                "", "Uncensored", "No Filter",
                "Eigener llama.cpp-Server auf dem Geraet", false, true, "http://127.0.0.1:8080/completion"));

        // ===================== GEFILTERT (kommerziell) =====================
        list.add(new ModelEntry("GPT-4o", "OpenAI", "gpt-4o", "Chat", "Filtered",
                "OpenAI", true, false, OPENAI));
        list.add(new ModelEntry("GPT-4o mini", "OpenAI", "gpt-4o-mini", "Chat", "Filtered",
                "OpenAI, guenstig", true, false, OPENAI));
        list.add(new ModelEntry("DALL-E 3", "OpenAI", "dall-e-3", "Image", "Filtered",
                "Bildgenerierung", true, false, OPENAI));
        list.add(new ModelEntry("Claude 3.5 Sonnet", "Anthropic", "claude-3-5-sonnet-20241022", "Chat", "Filtered",
                "Anthropic", true, false, ANTHROPIC));
        list.add(new ModelEntry("Claude 3 Haiku", "Anthropic", "claude-3-haiku-20240307", "Chat", "Filtered",
                "Anthropic, schnell", true, false, ANTHROPIC));
        list.add(new ModelEntry("Gemini 2.5 Flash", "Google", "gemini-2.5-flash", "Chat", "Filtered",
                "Google, gratis-Tier", true, true, GOOGLE));
        list.add(new ModelEntry("Gemini 2.0 Pro", "Google", "gemini-2.0-pro-exp", "Chat", "Filtered",
                "Google", true, false, GOOGLE));
        list.add(new ModelEntry("Imagen 3", "Google", "imagen-3.0-generate-002", "Image", "Filtered",
                "Bildgenerierung", true, false, GOOGLE_NATIVE));

        return list;
    }

    public static List<ModelEntry> getByFilterType(String filterType) {
        List<ModelEntry> result = new ArrayList<>();
        for (ModelEntry e : getAll()) if (e.filterType.equals(filterType)) result.add(e);
        // Sortierung: Uncensored zuerst, dann Gratis, dann Rest
        Collections.sort(result, (a, b) -> {
            int ua = "Uncensored".equals(a.category) ? 0 : 1, ub = "Uncensored".equals(b.category) ? 0 : 1;
            if (ua != ub) return ua - ub;
            return Boolean.compare(b.free, a.free);
        });
        return result;
    }

    public static List<String> getAllCategories(String filterType) {
        Set<String> set = new LinkedHashSet<>();
        for (ModelEntry e : getAll()) if (e.filterType.equals(filterType)) set.add(e.category);
        return new ArrayList<>(set);
    }
}
