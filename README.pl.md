# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | **Polski** | [Bahasa Indonesia](README.id.md)

Wear Translator to darmowy tłumacz open source na smartwatche z Wear OS (wymaga Wear OS 3 lub nowszego). Działa sam na zegarku: bez aplikacji w telefonie, bez konta, bez reklam i analityki. Wybierz parę języków, wpisz tekst z klawiatury zegarka albo podyktuj go głosem, dotknij **Przetłumacz** i posłuchaj tekstu lub tłumaczenia przez wbudowaną syntezę mowy zegarka.

Tłumaczenie wykonuje Google ML Kit bezpośrednio na zegarku. Po pobraniu modeli językowych aplikacja działa też offline.

## Zrzuty ekranu

| Ekran główny | Tłumaczenie | Ustawienia |
|---|---|---|
| ![Ekran główny](docs/screenshots/main.png) | ![Tłumaczenie](docs/screenshots/translation.png) | ![Ustawienia](docs/screenshots/settings.png) |

## Funkcje

Google ML Kit Translate tłumaczy 59 języków na urządzeniu i nie potrzebuje usługi w chmurze. Każda para języków jest możliwa. Na górze listy języków są sekcje Ulubione i Ostatnie, przycisk ⇄ zamienia języki miejscami, a jako język źródłowy można wybrać Wykryj język, który korzysta z ML Kit Language Identification na urządzeniu.

Tekst wpiszesz z klawiatury zegarka (jest przycisk szybkiego czyszczenia) albo podyktujesz przez systemowe rozpoznawanie mowy. Przy włączonym Tłumacz od razu rozpoznana mowa trafia prosto do tłumaczenia. Czytanie na głos (TTS) odczytuje wpisany tekst w języku źródłowym, a tłumaczenie w języku docelowym. Dotknij przycisku głośnika, aby odsłuchać, i dotknij ponownie, aby zatrzymać. Przełączenie na drugi głośnik zastępuje odtwarzanie; zmiana tekstu lub pary języków albo wyjście z aplikacji je zatrzymuje.

Tryb dialogu to osobny ekran z dużym przyciskiem dla każdego języka. Dotknij języka, mów, a tłumaczenie pojawi się i zostanie automatycznie odczytane. Przycisk Dialog na ekranie głównym można ukryć w ustawieniach.

Historia zapisuje na zegarku ostatnie 30 udanych tłumaczeń. Dotknij wpisu, aby przywrócić parę języków, tekst i wynik. Gwiazdka zapisuje wpis w Ulubionych tłumaczeniach, które mają własny ekran, a całą historię czyści się jednym przyciskiem. Każde tłumaczenie można też otworzyć na pełnym ekranie, duże i wyśrodkowane, żeby pokazać je komuś.

Modele tłumaczenia pobierają się automatycznie przy pierwszym użyciu (~30 MB na język, dowolna sieć) albo wcześniej z ustawień. Na tym samym ekranie można usunąć jeden model lub wszystkie pobrane modele, z potwierdzeniem. Angielski jest wbudowany w ML Kit. Czytanie korzysta z systemowego syntezatora mowy zegarka i nie zapisuje modeli w aplikacji.

Kafelek Wear OS daje dwa skróty: Przetłumacz otwiera ekran główny, a Dialog prowadzi prosto do trybu dialogu. Główne działania (tłumaczenie, zamiana, wybór, ulubione, czytanie i błędy) dają krótką wibrację, którą można wyłączyć albo ustawić na jeden z trzech poziomów siły w ustawieniach. Interfejs jest dostępny w 14 językach: angielskim, rosyjskim, hiszpańskim, niemieckim, francuskim, włoskim, portugalskim, chińskim uproszczonym, japońskim, koreańskim, tureckim, ukraińskim, polskim i indonezyjskim. Domyślnie idzie za językiem zegarka, a ręczny wybór działa od razu. Ustawienia, wybrane języki, ostatnie i ulubione języki oraz historia są zapisywane lokalnie na zegarku.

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

Tłumaczenie odbywa się na zegarku, a twój tekst nie jest wysyłany na żaden serwer. Nie ma kont, reklam, analityki ani raportów o awariach. Internet służy tylko do pobierania modeli językowych ML Kit.

Czytanie wykonuje systemowy syntezator mowy zegarka; aplikacja nie wysyła tekstu w tym celu nigdzie indziej. Wprowadzanie głosowe i czytanie korzystają z systemowych usług mowy zegarka, więc mogą potrzebować połączenia, a ich działanie online lub offline zależy od zegarka i jego aplikacji systemowych. Jeśli zegarek nie ma rozpoznawania mowy ani syntezatora dla danego języka, aplikacja pokaże czytelny błąd. Przycisk mikrofonu można ukryć w ustawieniach.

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

Więcej dokumentów dla programistów: [AGENTS.md](AGENTS.md) opisuje specyfikację projektu, architekturę, zasady i listę kontrolną testów (po rosyjsku); [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) pokazuje, jak połączyć zegarek Wear OS przez Wi-Fi (po rosyjsku); [docs/RELEASING.md](docs/RELEASING.md) omawia sekrety podpisywania i publikację wersji (po rosyjsku).

## Technologie

Aplikacja jest napisana w Kotlinie z Jetpack Compose for Wear OS Material 3. Nawigacja korzysta z Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`), a kafelek z Wear OS Tiles i ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). Tłumaczenie i wykrywanie języka działają na urządzeniu dzięki Google ML Kit Translate i ML Kit Language Identification. Wybrane języki, ustawienia, ostatnie i ulubione języki oraz historia z ulubionymi mieszkają w DataStore Preferences. Rozpoznawanie mowy idzie przez systemowy `RecognizerIntent`, czytanie przez Android `TextToSpeech` (bez usług w chmurze i dodatkowych uprawnień), a wibracje przez `VibratorManager`/`Vibrator` z kontrolą amplitudy, jeśli jest dostępna.

## Wygląd

Interfejs korzysta z natywnych komponentów Wear OS Material 3 z ciemną, kontrastową paletą, zaokrąglonymi rogami i monochromatycznym przełącznikiem w stylu OpenCode, inspirowanym aplikacją OpenCode (tło `#0C0C0C`, karty `#161616`, tekst `#FAFAFA`, akcent `#6B8FFF`).

Nagłówki, przyciski i etykiety są złożone oficjalną czcionką **OpenMono** (OpenMono 1.001, Anomaly na podstawie Iosevki, licencja SIL Open Font License 1.1). Tekst główny i tłumaczenia używają systemowego sans-serif, żeby każdy język wyświetlał się poprawnie. Licencja czcionki jest w [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) i w APK w `assets/licenses/`.

## Licencja

MIT. Zobacz [LICENSE](LICENSE).
