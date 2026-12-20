# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | **Polski** | [Bahasa Indonesia](README.id.md)

Wear Translator to darmowy tłumacz open source na smartwatche z Wear OS (wymaga Wear OS 3 lub nowszego). Działa w całości na zegarku: bez aplikacji w telefonie, bez konta, bez reklam i analityki. Wybierz parę języków, wpisz tekst z klawiatury zegarka albo podyktuj go głosem, dotknij **Przetłumacz** i posłuchaj tekstu lub tłumaczenia przez wbudowaną syntezę mowy zegarka.

Tłumaczenie wykonuje Google ML Kit bezpośrednio na zegarku. Po pobraniu modeli językowych aplikacja działa też offline.

## Zrzuty ekranu

| Ekran główny | Tłumaczenie | Ustawienia |
|---|---|---|
| ![Ekran główny](docs/screenshots/main.png) | ![Tłumaczenie](docs/screenshots/translation.png) | ![Ustawienia](docs/screenshots/settings.png) |

## Funkcje

- Tłumaczenie na urządzeniu z Google ML Kit Translate: 59 języków, bez usług w chmurze.
- Dowolna para języków. Na górze listy języków są sekcje Ulubione i Ostatnie, przycisk ⇄ zamienia języki miejscami, a jako język źródłowy można wybrać Wykryj język (ML Kit Language Identification na urządzeniu).
- Wprowadzanie tekstu z klawiatury zegarka z przyciskiem szybkiego czyszczenia oraz wprowadzanie głosowe przez systemowe rozpoznawanie mowy. Opcjonalne ustawienie Tłumacz od razu wysyła rozpoznaną mowę prosto do tłumaczenia.
- Czytanie na głos (TTS) odczytuje wpisany tekst w języku źródłowym, a tłumaczenie w języku docelowym. Dotknij przycisku głośnika, aby odsłuchać, i dotknij ponownie, aby zatrzymać. Przełączenie na drugi głośnik zastępuje odtwarzanie; zmiana tekstu lub pary języków albo wyjście z aplikacji je zatrzymuje.
- Tryb dialogu to osobny ekran z dużym przyciskiem dla każdego języka: dotknij języka, mów, a tłumaczenie pojawi się i zostanie automatycznie odczytane. Przycisk dialogu na ekranie głównym można ukryć w ustawieniach.
- Historia zapisuje na zegarku ostatnie 30 udanych tłumaczeń. Dotknij wpisu, aby przywrócić parę języków, tekst i wynik. Gwiazdka zapisuje wpis w Ulubionych tłumaczeniach, a całą historię czyści się jednym przyciskiem.
- Widok pełnoekranowy pokazuje tłumaczenie duże i wyśrodkowane, żeby można je było komuś pokazać.
- Modele tłumaczenia pobierają się automatycznie przy pierwszym użyciu (~30 MB na język, dowolna sieć) albo wcześniej z ustawień. Tam można usunąć jeden model lub wszystkie naraz, z potwierdzeniem. Angielski jest wbudowany w ML Kit. Czytanie korzysta z systemowego syntezatora mowy zegarka i nie zapisuje modeli w aplikacji.
- Kafelek Wear OS z dwoma skrótami: Przetłumacz (ekran główny) i Dialog.
- Wibracje przy głównych działaniach (tłumaczenie, zamiana, wybór, ulubione, czytanie, błędy), z przełącznikiem i trzema poziomami siły w ustawieniach.
- 14 języków interfejsu: angielski, rosyjski, hiszpański, niemiecki, francuski, włoski, portugalski, chiński uproszczony, japoński, koreański, turecki, ukraiński, polski i indonezyjski. Domyślnie aplikacja idzie za językiem zegarka; można też wybrać dowolny w ustawieniach, a zmiana działa od razu.
- Ustawienia, pary języków, ostatnie i ulubione języki oraz historia są zapisywane lokalnie na zegarku.

## Szybki start

1. Na ekranie głównym dotknij języka źródłowego lub docelowego i wybierz parę. Przycisk ⇄ zamienia je miejscami.
2. Wpisz tekst z klawiatury zegarka albo dotknij mikrofonu i wypowiedz zdanie.
3. Dotknij Przetłumacz. Pierwsze tłumaczenie na nowy język pobiera jego model (~30 MB na język). W tym czasie widać wskaźnik bez procentów.
4. Gdy pojawi się tłumaczenie, możesz je odsłuchać przyciskiem głośnika, zapisać w ulubionych gwiazdką albo pokazać w dużym rozmiarze przyciskiem pełnego ekranu.

## Ustawienia

| Ustawienie | Co robi | Domyślnie |
|---|---|---|
| Przycisk mikrofonu | Pokazuje lub ukrywa mikrofon na ekranie głównym | Wł. |
| Przycisk dialogu | Pokazuje lub ukrywa przycisk Dialog na ekranie głównym | Wł. |
| Wibracje | Krótka wibracja przy głównych działaniach | Wł. |
| Siła wibracji | Słaba, Średnia lub Silna | Średnia |
| Tłumacz od razu | Zaczyna tłumaczenie zaraz po wprowadzeniu głosowym | Wył. |
| Przycisk czytania | Gdzie pokazywać głośniki: Wprowadzanie i tłumaczenie, Tylko wprowadzanie, Tylko tłumaczenie lub Ukryj | Wprowadzanie i tłumaczenie |
| Język interfejsu | Jak w systemie lub dowolny z 14 języków; działa od razu | Jak w systemie |
| Pobrane modele | Lista pobranych modeli; można je wcześniej pobrać lub usunąć | — |
| O aplikacji | Wersja aplikacji, prywatność, licencje i link do kodu źródłowego | — |

Wszystkie zmiany zapisują się od razu.

## Modele tłumaczenia

ML Kit tłumaczy na urządzeniu, więc każdy język poza angielskim potrzebuje własnego modelu o rozmiarze około 30 MB. Angielski jest wbudowany w ML Kit i nie trzeba go pobierać osobno. Aplikacja nie wymaga Wi-Fi: modele pobierają się przez Wi-Fi albo przez hotspot telefonu.

Modele można pobrać przy pierwszym tłumaczeniu lub wcześniej w Ustawienia → Pobrane modele. Na tym samym ekranie można usunąć jeden model albo wszystkie pobrane modele; przy następnym tłumaczeniu na ten język model zostanie pobrany ponownie. Usuwanie modeli nie rusza ustawień, historii ani ulubionych.

## Prywatność

- Tłumaczenie odbywa się na zegarku. Twój tekst nie jest wysyłany na żaden serwer.
- Bez kont, reklam, analityki i raportów o awariach.
- Internet służy tylko do pobierania modeli językowych ML Kit.
- Czytanie wykonuje systemowy syntezator mowy zegarka; aplikacja nie wysyła tekstu w tym celu nigdzie indziej.
- Wprowadzanie głosowe i czytanie korzystają z systemowych usług mowy zegarka; ich działanie online lub offline zależy od zegarka i jego aplikacji systemowych.

## Najczęstsze pytania

**Czy działa bez telefonu?** Tak. Wear Translator to samodzielna aplikacja na zegarek i nie potrzebuje aplikacji towarzyszącej.

**Czy działa offline?** Tak, po pobraniu potrzebnych modeli językowych. Wprowadzanie głosowe i czytanie to usługi systemowe i mogą potrzebować połączenia, zależnie od zegarka.

**Dlaczego wprowadzanie głosowe lub czytanie są niedostępne?** Oba korzystają z usług systemowych zegarka. Jeśli zegarek nie ma rozpoznawania mowy ani syntezatora dla danego języka, aplikacja pokaże czytelny błąd. Przycisk mikrofonu można ukryć w ustawieniach.

**Czy moje tłumaczenia są gdzieś wysyłane?** Nie. Tłumaczenie dzieje się na zegarku przez ML Kit, a historia i ulubione zostają w pamięci lokalnej.

## Instalacja

Pobierz najnowszy APK z [GitHub Releases](../../releases). Wersje release są zoptymalizowane przez R8 i na zegarku działają znacznie szybciej niż wersje debug.

### Instalacja na zegarku Wear OS przez adb

1. Włącz na zegarku **Opcje programisty → Debugowanie ADB → Debugowanie bezprzewodowe**.
2. Sparuj komputer z zegarkiem (raz):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Połącz się, używając IP i **portu połączenia** widocznych w debugowaniu bezprzewodowym:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Zainstaluj APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

Zegarek i komputer muszą być w tej samej sieci Wi-Fi (albo połączone przez hotspot telefonu). Wymagany jest Wear OS 3 lub nowszy.

Jeśli zegarek się nie łączy, zajrzyj do [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) — tam jest instrukcja debugowania bezprzewodowego krok po kroku (po rosyjsku).

## Budowanie ze źródeł

Wymagania: JDK 21 i Android SDK z platformą `android-37.1` (compileSdk 37.1).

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

APK debug trafia do `app/build/outputs/apk/debug/app-debug.apk`. Służy tylko do developmentu: Compose w wersji debug jest na zegarku wyraźnie wolniejsze, więc do codziennego użytku i testów wydajności użyj wersji release (`./gradlew assembleRelease`, podpisanej swoim kluczem release albo tymczasowym lokalnym keystore).

Więcej dokumentów dla programistów:
- [AGENTS.md](AGENTS.md): specyfikacja projektu, architektura, zasady i lista kontrolna testów (po rosyjsku).
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): łączenie zegarka Wear OS przez Wi-Fi (po rosyjsku).
- [docs/RELEASING.md](docs/RELEASING.md): sekrety podpisywania i publikacja wersji (po rosyjsku).

## Technologie

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Kafelki Wear OS + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (modele na urządzeniu) i ML Kit Language Identification (na urządzeniu)
- DataStore Preferences na wybrane języki, ustawienia, ostatnie i ulubione języki oraz historię tłumaczeń z ulubionymi
- Systemowy `RecognizerIntent` do zamiany mowy na tekst
- Systemowy Android `TextToSpeech` do czytania na głos (bez usług w chmurze i dodatkowych uprawnień)
- Android `VibratorManager`/`Vibrator` do wibracji (z kontrolą amplitudy, jeśli jest dostępna)

## Wygląd

Interfejs korzysta z natywnych komponentów Wear OS Material 3 z ciemną, kontrastową paletą, zaokrąglonymi rogami i monochromatycznym przełącznikiem w stylu OpenCode, inspirowanym aplikacją OpenCode (tło `#0C0C0C`, karty `#161616`, tekst `#FAFAFA`, akcent `#6B8FFF`).

Nagłówki, przyciski i etykiety są złożone oficjalną czcionką **OpenMono** (OpenMono 1.001, Anomaly na podstawie Iosevki, licencja SIL Open Font License 1.1). Tekst główny i tłumaczenia używają systemowego sans-serif, żeby każdy język wyświetlał się poprawnie. Licencja czcionki jest w [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) i w APK w `assets/licenses/`.

## Licencja

MIT — zobacz [LICENSE](LICENSE).
