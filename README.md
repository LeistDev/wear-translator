# Wear Translator

**English** | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator is a free, open-source translator for Wear OS 3 and newer. It runs on the watch by itself: no phone app, no account, no ads and no analytics. Pick a language pair, type on the watch keyboard or dictate with your voice, tap **Translate**, and then listen to the input or the translation through the watch's built-in speech output.

Translation uses Google ML Kit on the watch. After the language models are downloaded, the app works offline.

## Screenshots

| Main screen | Translation | Settings |
|---|---|---|
| ![Main screen](docs/screenshots/main.png) | ![Translation](docs/screenshots/translation.png) | ![Settings](docs/screenshots/settings.png) |

## Features

Google ML Kit Translate handles 59 languages on the device and needs no cloud service. Any language pair works. Favorites and Recent sections sit at the top of the language list, the ⇄ button swaps the languages, and the source language can be set to Detect language, which uses on-device ML Kit Language Identification.

You can type text on the watch keyboard (there is a clear button) or dictate it through the watch's system speech recognizer. With Auto translate turned on, recognized speech goes straight to translation. Speech output (TTS) reads the typed text in the source language and the translation in the target language. Tap a speaker button to play, tap it again to stop. Switching to the other speaker button replaces playback, and changing the text or language pair, or leaving the app, stops it.

Dialogue mode is its own screen with a large button for each language. Tap a language, speak, and the translation appears and is read aloud automatically. The Dialogue button on the main screen can be hidden in Settings.

History keeps the last 30 successful translations on the watch. Tap an entry to restore its language pair, text and result. The star saves an entry under Favorite translations, which has its own screen, and one button clears the whole history. Any translation can also be opened full screen in large centered type, which is handy when showing it to someone else.

Translation models download automatically on first use (~30 MB per language, over any network) or ahead of time from Settings. The same screen lets you delete one model or all downloaded models, with a confirmation first. English is built into ML Kit. Speech output uses the watch's system text-to-speech engine and keeps no models in the app.

A Wear OS tile offers two shortcuts: Translate opens the main screen, and Dialogue goes straight to Dialogue mode. Main actions (translate, swap, select, favorite, speech and errors) give a short vibration, which can be turned off or set to one of three strengths in Settings. The interface is available in 14 languages: English, Russian, Spanish, German, French, Italian, Portuguese, Simplified Chinese, Japanese, Korean, Turkish, Ukrainian, Polish and Indonesian. It follows the watch language by default, and a manual choice applies immediately. Settings, the chosen languages, recent and favorite languages, and history are stored locally on the watch.

## Quick start

1. Tap the source or target language on the main screen and pick a pair. The ⇄ button swaps them.
2. Type text on the watch keyboard, or tap the microphone and say a phrase.
3. Tap Translate. The first translation into a new language downloads its model (~30 MB per language). An indeterminate spinner shows while this happens.
4. When the translation appears, use the speaker button to hear it, the star to save it to favorites, or the full-screen button to show it large.

## Settings

| Setting | What it does | Default |
|---|---|---|
| Mic button | Shows or hides the microphone button on the main screen | On |
| Dialogue button | Shows or hides the Dialogue button on the main screen | On |
| Haptic feedback | Short vibration on main actions | On |
| Vibration strength | Light, Medium or Strong | Medium |
| Auto translate | Starts translation right after voice input | Off |
| Speak button | Where to show the speaker buttons: Input and translation, Input only, Translation only or Hidden | Input and translation |
| Interface language | System default or any of 14 languages; applies immediately | System default |
| Downloaded models | Shows downloaded translation models; lets you pre-download or delete them | — |
| About | App version, privacy notes, licenses and a link to the source code | — |

All changes are saved straight away.

## Translation models

ML Kit translates on the device, so every language except English needs its own model of about 30 MB. English is built into ML Kit and takes no separate download. The app does not require Wi-Fi: models download over Wi-Fi or a phone hotspot.

Models can be downloaded on first use or ahead of time in Settings → Downloaded models. The same screen lets you delete one model or all downloaded models; the next translation with that language downloads the model again. Deleting models does not touch your settings, history or favorites.

## Privacy

Translation happens on the watch, and your text is not sent to any server. There are no accounts, ads, analytics or crash reporters. Internet access is used only to download ML Kit language models.

Speech output runs through the watch's system text-to-speech engine; the app does not send text anywhere for it. Voice input and speech output rely on the watch's system speech services, so they may need a connection and their online or offline behavior depends on the watch and its system apps. If the watch has no speech recognizer or text-to-speech engine for a language, the app shows a clear error. You can hide the microphone button in Settings.

## Installation

Download the latest APK from [GitHub Releases](../../releases). Release builds are optimized with R8 and are much faster on a watch than debug builds.

### Installing on a Wear OS watch via adb

1. Enable **Developer options → ADB debugging → Wireless debugging** on the watch.
2. Pair the computer with the watch (once):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Connect using the IP and **connection** port shown in Wireless debugging:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Install the APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

The watch and computer must be on the same Wi-Fi network (or connected through a phone hotspot). Wear OS 3 or newer is required.

If the watch does not connect, see [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) for a step-by-step wireless debugging guide (in Russian).

## Building from source

Requirements: JDK 21 and Android SDK with platform `android-37.1` (compileSdk 37.1).

Windows (PowerShell):
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Linux/macOS:
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. It is intended for development only: Compose debug builds are noticeably slower on a watch, so use a release APK for real use and performance checks (`./gradlew assembleRelease`, signed with your release key or a temporary local keystore).

More developer docs: [AGENTS.md](AGENTS.md) covers the spec, architecture, rules and testing checklist; [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) is a step-by-step wireless debugging guide (in Russian); and [docs/RELEASING.md](docs/RELEASING.md) explains release signing secrets and publishing (in Russian).

## Tech stack

The app is written in Kotlin with Jetpack Compose for Wear OS Material 3. Navigation uses Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`), and the tile uses Wear OS Tiles with ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). Translation and language identification run on the device through Google ML Kit Translate and ML Kit Language Identification. Selected languages, settings, recent and favorite languages, and history with favorites live in DataStore Preferences. Speech recognition uses the system `RecognizerIntent`, speech output uses Android `TextToSpeech` (no cloud service and no extra permissions), and haptics use `VibratorManager`/`Vibrator` with amplitude control where supported.

## Design

The interface uses native Wear OS Material 3 components with a dark, high-contrast palette, rounded corners and a monochrome OpenCode-style switch (background `#0C0C0C`, cards `#161616`, text `#FAFAFA`, accent `#6B8FFF`).

Headings, buttons and labels use the official **OpenMono** typeface (OpenMono 1.001, built by Anomaly on Iosevka, SIL Open Font License 1.1). Body text and translations use the system sans-serif font so every language renders correctly. The font license is included in [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) and bundled in the APK under `assets/licenses/`.

## License

MIT. See [LICENSE](LICENSE).
