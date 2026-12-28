# GhostMax – Maximum All-in-One AI Chat App

**Android AI-Chat-Client mit 38 Providern (davon 20 mit Gratis-Tier), 141 Modellen im live verifizierten Katalog, unzensierten Modellen, Code-Boxen mit Kopier-Button, Persönlichkeits-Manager, lokaler Inferenz und Tor-Support.**

[![Android CI](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml/badge.svg)](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml)

## Features
- 🤖 **38 eingebaute Provider** in einem Register (URL, Modell, Protokoll, Key-Link, Gratis-Info) – OpenAI-kompatibel, Gemini nativ, Anthropic, llama.cpp, Uncensored.ai
- 🚀 **Sofort nutzbar ohne Key**: Pollinations (`openai-fast`, 1 Antwort/45 s) – kein Account nötig
- 🆓 **20 Provider mit Gratis-Tier**: OpenRouter (:free), NVIDIA NIM, SambaNova, GitHub Models, HuggingFace, Groq, Cerebras, Mistral, Cohere, Chutes, Glama ($0-Modelle), Synthetic, Inference.net, Z.ai, DashScope, ModelScope, SiliconFlow, Venice, Featherless, ElectronHub, NagaAI, Scaleway
- 🔞 **35 unzensierte Modelle** (Cydonia, Dolphin Venice, UnslopNemo, Skyfall, MythoMax, Lunaris, Lexi Uncensored, Muse-Glimmer, DeepSeek/GLM/Qwen „UNCENSORED", Gemma Heretic …) – eigene Kategorie im Dropdown
- 🔓 **Uncensored.ai** integriert: Gratis-Account (3 Antworten/Tag), Login im App mit `email:passwort`, SSE-Streaming-Protokoll reverse-engineered; **nofilter.ai** als OpenAI-kompatibler Provider (Business-Zugang)
- 📋 **Code-Boxen mit Kopier-Button**: Code-Blöcke in Antworten (``` und ~~~, auch nicht geschlossen) erscheinen als eigene dunkle Box mit Sprache, Zeilenzahl und 📋 Kopieren; Markdown (**fett**, `inline`, Überschriften, Listen) wird dargestellt; Langen-Druck auf eine Antwort kopiert sie komplett
- 🗂️ **Dropdown-Filter** „No Filter / Filtered" mit Erklärung, Kategorie-Icons (🔞 💻 🧮 🖼️ 🤖) und 🆓-Markierung
- 🧠 **Eigene Persönlichkeiten** speichern (Name, Prompt, Temperatur, Provider) – 10 vordefiniert
- 🕵️ **Geheim-Modus**: Verlauf wird nie gespeichert und beim Aktivieren gelöscht; optional Tor (Orbot) oder eigener Proxy; localhost geht immer direkt
- 🖥️ **Lokaler Server** per Button starten/stoppen (llama.cpp in Termux)
- ➕ **Eigene Provider** anlegen/bearbeiten/löschen mit Protokoll-Auswahl (OpenAI-kompatibel, Gemini, Anthropic, llama.cpp, Uncensored.ai)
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
| `ModelCatalogTest` | 141 Einträge: URLs, Enums, eindeutige Namen, keyless-Regel, Sortierung, Abgleich Katalog ↔ ApiClient-Register |
| `ApiClientTest` | `normalizeUrl` für openai/gemini/anthropic/local/uai, Register-Vollständigkeit (Key-Link, Gratis-Info, Protokoll) |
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
