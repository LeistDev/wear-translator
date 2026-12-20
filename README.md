# Wear Translator

English | [Русский](README.ru.md)

A free, open-source, standalone translator for Wear OS smartwatches. Pick a language pair,
type text on the watch keyboard or dictate it with voice input, tap **Translate**, and listen
to the input or the translation with the watch's built-in speech output.
Translation runs entirely on the watch using Google ML Kit — no accounts, no ads, no analytics.

## Features

- **On-device translation** powered by Google ML Kit Translate (59 languages).
- **Any language pair**: choose source and target languages manually (with **Favorites** and **Recent** sections at the top of the list), swap them with one tap, or pick **Detect language** for the source language (on-device ML Kit Language Identification).
- **Text input** with the watch keyboard and a quick clear button.
- **Voice input** through the watch's system speech recognizer. The optional **Auto translate** setting (off by default) sends recognized speech straight to translation.
- **Speech output (TTS)**: hear the entered text (in the source language) or the translation (in the target language) spoken by the watch's built-in text-to-speech engine. Tap the speaker button to play, tap it again to stop; switching buttons replaces playback, and playback stops when the text or language pair changes or the app goes to the background.
- **Dialogue mode**: a two-way conversation screen with a button for each language — speak, get the translation, and have it spoken aloud automatically; the dialogue button on the main screen can be hidden in Settings.
- **History & favorites**: the last 30 successful translations are stored on the watch; tap an entry to restore the language pair, text and result, star the ones you want in **Favorite translations**, or clear the history at once.
- **Full-screen translation view**: open the result large and centered to show it to someone.
- **Automatic and manual model download**: models download on first use (~30 MB per language, any network) or ahead of time from Settings; manage downloaded translation models in Settings — delete unused language models one by one or all at once, with confirmation. English is built into ML Kit. Speech output uses the watch's system text-to-speech engine and stores no models in the app.
- **Wear OS Tile**: quick-launch tile with **Translate** and **Dialogue** actions.
- **Haptic feedback**: subtle vibration on main actions (translate, swap, select, favorite, speech, errors), with an on/off switch and three strength levels in Settings.
- **Settings**: show or hide the voice input and dialogue buttons, toggle haptic feedback and choose its strength (light, medium, strong), toggle auto-translate after voice input, choose how the speak buttons are shown (input and translation by default, input only, translation only, or hidden), choose the interface language, manage downloaded models, plus an About screen with privacy and licenses. Everything is saved locally.
- **Multilingual UI**: English, Russian, Spanish, German, French, Italian, Portuguese, Simplified Chinese, Japanese, Korean, Turkish, Ukrainian, Polish and Indonesian. The language follows the watch system by default and can also be chosen manually in Settings (System default or any of the 14 languages), applied instantly without restarting; English is the fallback.
- **Offline after models are downloaded.**

## Screenshots

| Main screen | Translation | Settings |
|---|---|---|
| ![Main screen](docs/screenshots/main.png) | ![Translation](docs/screenshots/translation.png) | ![Settings](docs/screenshots/settings.png) |

## Installation

Download the latest APK from [GitHub Releases](../../releases). Release builds are optimized
with R8 and are much faster on a watch than debug builds.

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

The watch and computer must be on the same Wi-Fi network (or connected through a phone hotspot).
Wear OS 3 or newer is required.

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

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. It is intended for
development only: Compose debug builds are noticeably slower on a watch, so use a release APK
for real use and performance checks (`./gradlew assembleRelease`, signed with your release key
or a temporary local keystore).

## Tech stack

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Wear OS Tiles + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (on-device models) and ML Kit Language Identification (on-device)
- DataStore Preferences for the selected languages, settings, recent/favorite languages and translation history with favorites
- System `RecognizerIntent` for speech-to-text
- System Android `TextToSpeech` for speech output (no cloud service, no extra permissions)
- Android `VibratorManager`/`Vibrator` for haptic feedback (with optional amplitude control)

## Privacy

- Translation happens on the watch. Your text is not sent to any server.
- No accounts, no ads, no analytics, no crash reporters.
- Internet access is used only to download ML Kit language models.
- Speech output is performed by the watch's system text-to-speech engine; the app does not send the text anywhere for it.
- Voice input and speech output rely on the watch's system speech services; their online/offline behavior depends on the watch and its system apps.

## Design

The UI uses native Wear OS Material 3 components with a dark, high-contrast palette, rounded
corners and a monochrome OpenCode-style switch, inspired by the OpenCode app (`#0C0C0C`
background, `#161616` cards, `#FAFAFA` text, `#6B8FFF` accent).

Headings, buttons and labels use the official **OpenMono** typeface (OpenMono 1.001, built by
Anomaly on Iosevka, SIL Open Font License 1.1). Body text and translations use the system
sans-serif font so every language renders correctly. The font license is included in
[`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) and bundled in the APK under
`assets/licenses/`.

## License

MIT — see [LICENSE](LICENSE).
