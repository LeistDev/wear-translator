# Contributing to Wear Translator

Thanks for wanting to help. Issues and pull requests are welcome.

## Reporting bugs

Open an issue using the bug report template. Please include:

- what happened and what you expected;
- steps to reproduce;
- watch model, Wear OS version, app version (Settings → About) and the language pair;
- logs or screenshots if you have them.

## Suggesting features

Open an issue using the feature request template and describe the problem you want to solve. Wear Translator is a small, offline-first watch app: cloud translation services, accounts, analytics, ads and phone companion apps are outside its scope.

## Building and testing

Requirements: JDK 21 and Android SDK with platform `android-37.1` (compileSdk 37.1).

Windows (PowerShell):
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```

Linux/macOS:
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

Use a release build when checking UI performance on a watch: debug Compose builds are much slower.

## Making changes

- Keep changes focused. One fix or feature per pull request.
- Add or update JVM unit tests for behavior changes; they run with fakes and need no emulator.
- Put all user-visible text in string resources. When you add or change a string, update all 14 locales in `app/src/main/res/values*/strings.xml`; `LocalizationTest` checks that keys and placeholders match.
- Follow the existing architecture: one `:app` module, manual dependency wiring, MVVM with `StateFlow`, no Hilt, Room or cloud APIs.
- If behavior, architecture or rules change, update `AGENTS.md` together with the code.
- Use Conventional Commits in English, for example `fix: handle offline model download error`.

## Release signing

Never commit a keystore, passwords or other secrets. Release signing uses GitHub Secrets; see [docs/RELEASING.md](docs/RELEASING.md) (in Russian).
