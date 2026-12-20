# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | **Deutsch** | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator ist ein kostenloser Open-Source-Übersetzer für Smartwatches mit Wear OS (Wear OS 3 oder neuer). Die App läuft für sich auf der Uhr: keine Telefon-App, kein Konto, keine Werbung und keine Analysen. Wähle ein Sprachpaar, tippe Text über die Tastatur der Uhr ein oder diktiere ihn per Sprache, tippe auf **Übersetzen** und höre dir die Eingabe oder die Übersetzung mit der Sprachausgabe der Uhr an.

Die Übersetzung übernimmt Google ML Kit direkt auf der Uhr. Sobald die Sprachmodelle heruntergeladen sind, funktioniert die App auch offline.

## Screenshots

| Hauptbildschirm | Übersetzung | Einstellungen |
|---|---|---|
| ![Hauptbildschirm](docs/screenshots/main.png) | ![Übersetzung](docs/screenshots/translation.png) | ![Einstellungen](docs/screenshots/settings.png) |

## Funktionen

Google ML Kit Translate übersetzt 59 Sprachen auf dem Gerät und braucht keinen Cloud-Dienst. Jedes Sprachpaar ist möglich. Oben in der Sprachliste stehen die Bereiche Favoriten und Zuletzt verwendet, die Taste ⇄ tauscht die Sprachen, und als Ausgangssprache lässt sich Sprache erkennen wählen. Dafür nutzt die App ML Kit Language Identification auf dem Gerät.

Text gibst du über die Tastatur der Uhr ein (mit einer Löschtaste) oder diktierst ihn über die Spracherkennung des Systems. Ist Automatisch übersetzen aktiv, geht erkannte Sprache direkt in die Übersetzung. Die Sprachausgabe (TTS) liest den eingegebenen Text in der Ausgangssprache und die Übersetzung in der Zielsprache vor. Tippe auf die Lautsprecher-Taste zum Abspielen und noch einmal zum Stoppen. Ein Wechsel zur anderen Lautsprecher-Taste ersetzt die Wiedergabe; eine Änderung von Text oder Sprachpaar oder das Verlassen der App stoppt sie.

Der Dialogmodus ist ein eigener Bildschirm mit einer großen Taste pro Sprache. Tippe eine Sprache an, sprich, und die Übersetzung erscheint und wird automatisch vorgelesen. Die Dialog-Taste auf dem Hauptbildschirm lässt sich in den Einstellungen ausblenden.

Der Verlauf speichert die letzten 30 erfolgreichen Übersetzungen auf der Uhr. Tippe einen Eintrag an, um Sprachpaar, Text und Ergebnis wiederherzustellen. Der Stern speichert einen Eintrag unter Lieblingsübersetzungen, die einen eigenen Bildschirm haben, und eine Taste löscht den ganzen Verlauf. Jede Übersetzung lässt sich außerdem im Vollbild groß und zentriert anzeigen, praktisch, wenn du sie jemandem zeigen willst.

Übersetzungsmodelle werden beim ersten Gebrauch automatisch geladen (~30 MB pro Sprache, über jedes Netz) oder vorab in den Einstellungen. Auf demselben Bildschirm kannst du ein Modell oder alle geladenen Modelle löschen, jeweils mit Bestätigung. Englisch ist in ML Kit integriert. Das Vorlesen nutzt die System-Sprachausgabe der Uhr und speichert keine Modelle in der App.

Eine Wear-OS-Kachel bietet zwei Verknüpfungen: Übersetzen öffnet den Hauptbildschirm, Dialog führt direkt in den Dialogmodus. Hauptaktionen (Übersetzen, Tauschen, Auswählen, Favoriten, Vorlesen und Fehler) geben eine kurze Vibration, die sich in den Einstellungen abschalten oder auf eine von drei Stärken einstellen lässt. Die Oberfläche gibt es in 14 Sprachen: Englisch, Russisch, Spanisch, Deutsch, Französisch, Italienisch, Portugiesisch, vereinfachtes Chinesisch, Japanisch, Koreanisch, Türkisch, Ukrainisch, Polnisch und Indonesisch. Standardmäßig folgt sie der Sprache der Uhr, eine manuelle Auswahl gilt sofort. Einstellungen, gewählte Sprachen, zuletzt verwendete und Lieblingssprachen sowie der Verlauf werden lokal auf der Uhr gespeichert.

## Schnellstart

1. Tippe auf dem Hauptbildschirm auf die Ausgangs- oder Zielsprache und wähle ein Paar. Die Taste ⇄ tauscht beide.
2. Gib Text über die Tastatur der Uhr ein oder tippe auf das Mikrofon und sag einen Satz.
3. Tippe auf Übersetzen. Die erste Übersetzung in eine neue Sprache lädt deren Modell herunter (~30 MB pro Sprache). Währenddessen läuft ein unbestimmter Fortschrittskreis ohne Prozentangabe.
4. Sobald die Übersetzung erscheint, kannst du sie mit der Lautsprecher-Taste anhören, mit dem Stern in den Favoriten speichern oder mit der Vollbild-Taste groß anzeigen.

## Einstellungen

| Einstellung | Was sie macht | Standard |
|---|---|---|
| Mikrofon-Taste | Zeigt oder versteckt das Mikrofon auf dem Hauptbildschirm | An |
| Dialog-Taste | Zeigt oder versteckt die Dialog-Taste auf dem Hauptbildschirm | An |
| Haptisches Feedback | Kurze Vibration bei Hauptaktionen | An |
| Vibrationsstärke | Leicht, Mittel oder Stark | Mittel |
| Automatisch übersetzen | Startet die Übersetzung direkt nach der Spracheingabe | Aus |
| Vorlesen-Taste | Wo die Lautsprecher-Tasten erscheinen: Eingabe und Übersetzung, Nur Eingabe, Nur Übersetzung oder Ausblenden | Eingabe und Übersetzung |
| Sprache der Oberfläche | Wie im System oder eine der 14 Sprachen; gilt sofort | Wie im System |
| Heruntergeladene Modelle | Liste der geladenen Modelle; vorab laden oder löschen | — |
| Über | App-Version, Datenschutz, Lizenzen und Link zum Quellcode | — |

Änderungen werden sofort gespeichert.

## Übersetzungsmodelle

ML Kit übersetzt auf dem Gerät, deshalb braucht jede Sprache außer Englisch ein eigenes Modell mit etwa 30 MB. Englisch ist in ML Kit enthalten und muss nicht extra geladen werden. Die App verlangt kein WLAN: Modelle werden über WLAN oder den Hotspot eines Telefons geladen.

Modelle lassen sich bei der ersten Übersetzung laden oder vorab unter Einstellungen → Heruntergeladene Modelle. Auf demselben Bildschirm kannst du ein Modell oder alle geladenen Modelle löschen; bei der nächsten Übersetzung in diese Sprache wird es erneut geladen. Das Löschen von Modellen lässt Einstellungen, Verlauf und Favoriten unangetastet.

## Datenschutz

Die Übersetzung läuft auf der Uhr, dein Text wird an keinen Server geschickt. Konten, Werbung, Analysen und Absturzberichte gibt es nicht. Das Internet wird nur zum Herunterladen der ML-Kit-Sprachmodelle verwendet.

Das Vorlesen übernimmt die System-Sprachausgabe der Uhr; die App schickt den Text dafür nirgendwohin. Spracheingabe und Vorlesen hängen von den Sprachdiensten des Systems auf der Uhr ab, brauchen also möglicherweise eine Verbindung, und ob sie online oder offline arbeiten, liegt an der Uhr und ihren System-Apps. Hat die Uhr für eine Sprache keine Spracherkennung oder keine Sprachausgabe, zeigt die App eine klare Fehlermeldung. Die Mikrofon-Taste lässt sich in den Einstellungen ausblenden.

## Installation

Lade die neueste APK von [GitHub Releases](../../releases) herunter. Release-Builds sind mit R8 optimiert und auf der Uhr deutlich schneller als Debug-Builds.

### Installation auf einer Wear-OS-Uhr über adb

1. Aktiviere auf der Uhr **Entwickleroptionen → ADB-Debugging → Drahtloses Debugging**.
2. Koppel den Computer einmalig mit der Uhr:
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Verbinde dich mit der IP und dem **Verbindungsport** aus dem drahtlosen Debugging:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Installiere die APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

Uhr und Computer müssen im selben WLAN sein (oder über den Hotspot eines Telefons verbunden). Erforderlich ist Wear OS 3 oder neuer.

Wenn die Uhr keine Verbindung aufbaut, hilft [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) weiter; die Schritt-für-Schritt-Anleitung zum drahtlosen Debugging ist auf Russisch.

## Aus dem Quellcode bauen

Voraussetzungen: JDK 21 und Android SDK mit Plattform `android-37.1` (compileSdk 37.1).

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

Die Debug-APK landet in `app/build/outputs/apk/debug/app-debug.apk`. Sie ist nur für die Entwicklung gedacht: Compose im Debug-Build ist auf der Uhr spürbar langsamer, für den Alltag und Leistungstests also einen Release-Build verwenden (`./gradlew assembleRelease`, signiert mit deinem Release-Schlüssel oder einem temporären lokalen Keystore).

Weitere Entwicklerdokumente: [AGENTS.md](AGENTS.md) enthält Projektspezifikation, Architektur, Regeln und Test-Checkliste (auf Russisch); [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) erklärt, wie du eine Wear-OS-Uhr per WLAN verbindest (auf Russisch); und [docs/RELEASING.md](docs/RELEASING.md) behandelt Signatur-Secrets und das Veröffentlichen einer Version (auf Russisch).

## Technik

Die App ist in Kotlin mit Jetpack Compose for Wear OS Material 3 geschrieben. Die Navigation nutzt Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`), die Kachel Wear OS Tiles mit ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). Übersetzung und Spracherkennung laufen auf dem Gerät über Google ML Kit Translate und ML Kit Language Identification. Gewählte Sprachen, Einstellungen, zuletzt verwendete und Lieblingssprachen sowie der Verlauf mit Favoriten liegen in DataStore Preferences. Sprache zu Text läuft über den System-`RecognizerIntent`, die Sprachausgabe über Android-`TextToSpeech` (ohne Cloud-Dienst und ohne zusätzliche Berechtigungen) und die Vibration über `VibratorManager`/`Vibrator` mit Amplitudensteuerung, wo vorhanden.

## Gestaltung

Die Oberfläche nutzt native Wear-OS-Material-3-Komponenten mit einer dunklen, kontrastreichen Palette, abgerundeten Ecken und einem monochromen Schalter im OpenCode-Stil, inspiriert von der OpenCode-App (Hintergrund `#0C0C0C`, Karten `#161616`, Text `#FAFAFA`, Akzent `#6B8FFF`).

Überschriften, Tasten und Beschriftungen verwenden die offizielle Schrift **OpenMono** (OpenMono 1.001, von Anomaly auf Basis von Iosevka, SIL Open Font License 1.1). Fließtext und Übersetzungen nutzen die System-Sans-Serif, damit jede Sprache sauber dargestellt wird. Die Schriftlizenz liegt in [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) und in der APK unter `assets/licenses/`.

## Lizenz

MIT, siehe [LICENSE](LICENSE).
