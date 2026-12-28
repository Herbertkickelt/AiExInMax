# GhostMax – Maximum All-in-One AI Chat App

**Android AI-Chat-Client mit 39 Providern (davon 20 mit Gratis-Tier), 142 Modellen im live verifizierten Katalog, unzensierten Modellen (1 davon komplett anonym), Code-Boxen mit Kopier-Button, Persönlichkeits-Manager, lokaler Inferenz und Tor-Support.**

[![Android CI](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml/badge.svg)](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml)

## Features
- 🤖 **39 eingebaute Provider** in einem Register (URL, Modell, Protokoll, Key-Link, Gratis-Info) – OpenAI-kompatibel, Gemini nativ, Anthropic, llama.cpp, Uncensored.ai, HF-Spaces (Gradio)
- 🚀 **Sofort nutzbar ohne Key**: Pollinations (`openai-fast`, 1 Antwort/45 s) – kein Account nötig
- 🕶️ **Anonym & unzensiert ohne Key und ohne Registrierung**: „Gemma 4 31B Unzensiert (HF Space, ANONYM)“ – Gradio-Protokoll (`gradio`) direkt aus der App, kontingiert mit 180 s GPU/Tag pro IP (~6–8 Antworten, danach 24 h); optionaler gratis HF-Token = mehr Kontingent
- 🔁 **Kein Key? Kein toter Endpunkt:** Wird ein Key-Provider ohne Key angewählt (z. B. NoFilter), antwortet automatisch ein anonymer Gratis-Provider (bei „Uncensored“ zuerst der HF-Space, sonst Pollinations) – mit transparentem Hinweis, wer geantwortet hat
- 🆓 **20 Provider mit Gratis-Tier**: OpenRouter (:free), NVIDIA NIM, SambaNova, GitHub Models, HuggingFace, Groq, Cerebras, Mistral, Cohere, Chutes, Glama ($0-Modelle), Synthetic, Inference.net, Z.ai, DashScope, ModelScope, SiliconFlow, Venice, Featherless, ElectronHub, NagaAI, Scaleway
- 🔞 **36 unzensierte Modelle** (Cydonia, Dolphin Venice, UnslopNemo, Skyfall, MythoMax, Lunaris, Lexi Uncensored, Muse-Glimmer, DeepSeek/GLM/Qwen „UNCENSORED“, Gemma Heretic, **Gemma 4 31B unzensiert anonym** …) – eigene Kategorie im Dropdown
- 🔓 **Uncensored.ai** integriert: Gratis-Account (3 Antworten/Tag), Login im App mit `email:passwort`, SSE-Streaming-Protokoll reverse-engineered; **nofilter.ai** als OpenAI-kompatibler Provider – **nur Business-Kunden ($79/Monat), kein anonymer Zugang** (Server antwortet 401 ohne Key; live geprüft 2026-12-28)
- 📋 **Code-Boxen mit Kopier-Button**: Code-Blöcke in Antworten (``` und ~~~, auch nicht geschlossen) erscheinen als eigene dunkle Box mit Sprache, Zeilenzahl und 📋 Kopieren; Markdown (**fett**, `inline`, Überschriften, Listen) wird dargestellt; Langen-Druck auf eine Antwort kopiert sie komplett
- 🗂️ **Dropdown-Filter** „No Filter / Filtered" mit Erklärung, Kategorie-Icons (🔞 💻 🧮 🖼️ 🤖) und 🆓-Markierung
- 🧠 **Eigene Persönlichkeiten** speichern (Name, Prompt, Temperatur, Provider) – 10 vordefiniert
- 🕵️ **Geheim-Modus**: Verlauf wird nie gespeichert und beim Aktivieren gelöscht; optional Tor (Orbot) oder eigener Proxy; localhost geht immer direkt
- 🖥️ **Lokaler Server** per Button starten/stoppen (llama.cpp in Termux)
- ➕ **Eigene Provider** anlegen/bearbeiten/löschen mit Protokoll-Auswahl (OpenAI-kompatibel, Gemini, Anthropic, llama.cpp, Uncensored.ai, HF-Space/Gradio)
- 🔒 API-Keys in `EncryptedSharedPreferences` (Android Keystore), kein Cloud-Backup, HTTPS erzwungen außer für localhost
- ⚙️ **Einstellungen**: Provider-Liste mit Key-Status, pro Provider ein Dialog (Key/URL/Modell/Key-Link) statt 100+ Felder; Temperatur, Tokens, Historie, Fallback, Dark Mode, Schriftgröße (jetzt wirklich wirksam), Auto-Löschen …
- ⏹️ **Stop-Button** bricht laufende HTTP-Anfragen wirklich ab

## Installation
Die CI baut bei jedem Push eine Debug- und Release-APK:
**[Actions → neuester Run → Artifacts](https://github.com/Herbertkickelt/AiExInMax/actions)** → `GhostMax-debug-APK` herunterladen und auf dem Gerät installieren („Unbekannte Quellen" erlauben).

## Lokal bauen (Termux)
```bash
pkg install openjdk-17 android-sdk gradle
sdkmanager "platforms;android-34" "build-tools;34.0.0"
sh gradlew assembleDebug
```

## Tests
Unit-Tests (JVM, ohne Gerät/Emulator) laufen lokal mit `sh gradlew testDebugUnitTest` und in der CI bei jedem Push **blockierend** vor dem APK-Bau. Der Report liegt als Artifact `GhostMax-unit-test-report` bereit.

| Testklasse | Deckt ab |
|---|---|
| `CodeBlockParserTest` | Zäune (``` / ~~~ / nicht geschlossen), Inline-Code, CRLF, mehrere Blöcke |
| `MarkdownFormatterTest` | **fett**, `inline`, Überschriften, Listen, Span-Indizes |
| `ModelCatalogTest` | 142 Einträge: URLs, Enums, eindeutige Namen, keyless-Regel (nur Pollinations/LocalLLM/HF-Space), Sortierung, Abgleich Katalog ↔ ApiClient-Register |
| `ApiClientTest` | `normalizeUrl` für openai/gemini/anthropic/local/uai/gradio, Register-Vollständigkeit (39 Provider: Key-Link, Gratis-Info, Protokoll), Gradio-Parser/Quota-Fehler, No-Key-Hinweise, Gratis-Provider markiert |
| `CustomProviderTest` | JSON-Round-Trip inkl. `type`, Alt-Dateien ohne `type` |
| `PersonalityManagerTest` | Defaults vollständig, verweisen nur auf registrierte Provider, Round-Trip |
| `PrefsTest` | Auto-Löschen des Verlaufs (`filterHistoryByAge`) |

## Versionierung
`version.txt` im Format `<versionName>|<versionCode>` (z. B. `9|9`) – `app/build.gradle` liest beide daraus.

## Struktur
```
app/src/main/java/com/ghostmax/
  ApiClient.java         Provider-Logik, Fallback, Proxy, Cancel
  MainActivity.java      UI, Chat, Geheim-Modus, Einstellungen
  ModelCatalog.java      Verifizierter Modell-Katalog
  PersonalityManager.java / Prefs.java / CryptoHelper.java / ChatAdapter.java
scripts/verify_catalog.py   Modell-Check gegen Live-API (CI)
.github/workflows/android-ci.yml   Build bei jedem Push
```
