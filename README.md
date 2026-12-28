# GhostMax – Maximum All-in-One AI Chat App

**Android AI-Chat-Client mit 12 Providern, verifiziertem Modell-Katalog, unzensierten Modellen, Persönlichkeits-Manager, lokaler Inferenz und Tor-Support.**

[![Android CI](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml/badge.svg)](https://github.com/Herbertkickelt/AiExInMax/actions/workflows/android-ci.yml)

## Features
- 🤖 **12 eingebaute Provider**: OpenRouter, Groq, Cerebras, Mistral, Cohere, Perplexity, DeepSeek, Gemini/Google, OpenAI, Anthropic, LocalLLM
- 🔞 **Unzensierte Modelle** (Dolphin Venice, Cydonia, UnslopNemo, Skyfall, MythoMax, Lunaris) – eigene Kategorie im Dropdown
- 🆓 **11 kostenlose Modelle**, live gegen die OpenRouter-API verifiziert (`scripts/verify_catalog.py` läuft in der CI)
- 🗂️ **Dropdown-Filter** „No Filter / Filtered" mit Erklärung, Kategorie-Icons (🔞 💻 🧮 🖼️ 🤖) und 🆓-Markierung
- 🧠 **Eigene Persönlichkeiten** speichern (Name, Prompt, Temperatur, Provider) – 10 vordefiniert
- 🕵️ **Geheim-Modus**: Verlauf wird nie gespeichert und beim Aktivieren gelöscht; optional Tor (Orbot) oder eigener Proxy; localhost geht immer direkt
- 🖥️ **Lokaler Server** per Button starten/stoppen (llama.cpp in Termux)
- 🔒 API-Keys in `EncryptedSharedPreferences` (Android Keystore), kein Cloud-Backup, HTTPS erzwungen außer für localhost
- ⚙️ **Einstellungen** mit beschrifteten Optionen: Temperatur, Tokens, Historie, Fallback, Dark Mode, Schriftgröße, Auto-Löschen …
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

## Versionierung
`version.txt` im Format `<versionName>|<versionCode>` (z. B. `8|8`) – `app/build.gradle` liest beide daraus.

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
