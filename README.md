# Wear Translator

**English** | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator is a free, open-source translator for Wear OS smartwatches (Wear OS 3 or newer). It runs entirely on the watch: no phone app, no account, no ads and no analytics. Pick a language pair, type text on the watch keyboard or dictate it by voice, tap **Translate**, and listen to the input or the translation with the watch's built-in speech output.

Translation is done on the watch by Google ML Kit. Once the language models are downloaded, the app works offline.

## Screenshots

| Main screen | Translation | Settings |
|---|---|---|
| ![Main screen](docs/screenshots/main.png) | ![Translation](docs/screenshots/translation.png) | ![Settings](docs/screenshots/settings.png) |

## Features

- On-device translation with Google ML Kit Translate: 59 languages, no cloud service.
- Any language pair. Favorites and Recent sections sit at the top of the language list, the ⇄ button swaps the languages, and the source language can be set to Detect language (on-device ML Kit Language Identification).
- Text input from the watch keyboard with a quick clear button, plus voice input through the watch's system speech recognizer. The optional Auto translate setting sends recognized speech straight to translation.
- Speech output (TTS) reads the typed text in the source language and the translation in the target language. Tap a speaker button to play, tap it again to stop. Switching to the other speaker button replaces playback; changing the text or language pair, or leaving the app, stops it.
- Dialogue mode is a separate screen with a big button for each language: tap one, speak, and the translation is shown and read aloud automatically. The Dialogue button on the main screen can be hidden in Settings.
- History keeps the last 30 successful translations on the watch. Tap an entry to restore the language pair, text and result. Star any entry to save it in Favorite translations, or clear the whole history with one button.
- Full-screen view opens the translation large and centered, so you can show it to someone.
- Translation models download automatically on first use (~30 MB per language, any network) or ahead of time from Settings. There you can delete a single language model or all of them at once, with confirmation. English is built into ML Kit. Speech output uses the system text-to-speech engine and stores no models in the app.
- Wear OS tile with two shortcuts: Translate (main screen) and Dialogue.
- Haptic feedback on main actions (translate, swap, select, favorite, speech, errors), with an on/off switch and three strength levels in Settings.
- 14 interface languages: English, Russian, Spanish, German, French, Italian, Portuguese, Simplified Chinese, Japanese, Korean, Turkish, Ukrainian, Polish and Indonesian. By default the app follows the watch language; you can also pick any of them in Settings, and the change applies immediately.
- Settings, language pairs, recent and favorite languages, and history are stored locally on the watch.

## Quick start

1. On the main screen, tap the source or target language to pick a pair. The ⇄ button swaps them.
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

ML Kit translates on the device, so each non-English language needs its own model of about 30 MB. English is built into ML Kit and takes no separate download. The app does not require Wi-Fi: models download over Wi-Fi or a phone hotspot.

Models can be downloaded on first use or ahead of time in Settings → Downloaded models. The same screen lets you delete one model or all downloaded models; the next translation with that language downloads the model again. Deleting models does not touch your settings, history or favorites.

## Privacy

- Translation happens on the watch. Your text is not sent to any server.
- No accounts, no ads, no analytics, no crash reporters.
- Internet access is used only to download ML Kit language models.
- Speech output is performed by the watch's system text-to-speech engine; the app does not send the text anywhere for it.
- Voice input and speech output rely on the watch's system speech services; their online/offline behavior depends on the watch and its system apps.

## FAQ

**Does it work without a phone?** Yes. Wear Translator is a standalone watch app and needs no companion app.

**Does it work offline?** Yes, once the needed language models are downloaded. Voice input and speech output are system services and may need a connection depending on your watch.

**Why is speech output or voice input unavailable?** Both use the watch's system services. If the watch has no speech recognizer or text-to-speech engine for that language, the app shows a clear error. You can hide the microphone button in Settings.

**Are my translations sent anywhere?** No. Translation runs on the watch through ML Kit, and history and favorites stay in local storage.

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

More developer docs:
- [AGENTS.md](AGENTS.md) — project spec, architecture, rules and testing checklist.
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) — connecting a Wear OS watch over Wi-Fi (in Russian).
- [docs/RELEASING.md](docs/RELEASING.md) — release signing secrets and publishing a version (in Russian).

## Tech stack

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Wear OS Tiles + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (on-device models) and ML Kit Language Identification (on-device)
- DataStore Preferences for the selected languages, settings, recent/favorite languages and translation history with favorites
- System `RecognizerIntent` for speech-to-text
- System Android `TextToSpeech` for speech output (no cloud service, no extra permissions)
- Android `VibratorManager`/`Vibrator` for haptic feedback (with optional amplitude control)

## Design

The UI uses native Wear OS Material 3 components with a dark, high-contrast palette, rounded corners and a monochrome OpenCode-style switch, inspired by the OpenCode app (`#0C0C0C` background, `#161616` cards, `#FAFAFA` text, `#6B8FFF` accent).

Headings, buttons and labels use the official **OpenMono** typeface (OpenMono 1.001, built by Anomaly on Iosevka, SIL Open Font License 1.1). Body text and translations use the system sans-serif font so every language renders correctly. The font license is included in [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) and bundled in the APK under `assets/licenses/`.

## License

MIT — see [LICENSE](LICENSE).
