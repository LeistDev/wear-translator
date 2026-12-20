# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | **Italiano** | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator è un traduttore gratuito e open source per smartwatch Wear OS (richiede Wear OS 3 o successivo). Funziona interamente sull'orologio: niente app per il telefono, niente account, niente pubblicità e niente analisi. Scegli una coppia di lingue, inserisci il testo con la tastiera dell'orologio o dettalo a voce, tocca **Traduci** e ascolta il testo o la traduzione con la sintesi vocale dell'orologio.

La traduzione viene eseguita da Google ML Kit direttamente sull'orologio. Dopo aver scaricato i modelli linguistici, l'app funziona anche offline.

## Schermate

| Schermata principale | Traduzione | Impostazioni |
|---|---|---|
| ![Schermata principale](docs/screenshots/main.png) | ![Traduzione](docs/screenshots/translation.png) | ![Impostazioni](docs/screenshots/settings.png) |

## Funzioni

- Traduzione sul dispositivo con Google ML Kit Translate: 59 lingue, senza servizi cloud.
- Qualsiasi coppia di lingue. In cima all'elenco compaiono le sezioni Preferiti e Recenti, il pulsante ⇄ scambia le lingue e come lingua di origine si può scegliere Rileva lingua (ML Kit Language Identification sul dispositivo).
- Testo con la tastiera dell'orologio e un pulsante per cancellarlo in fretta, più l'input vocale con il riconoscimento vocale di sistema. L'opzione Traduci automaticamente (disattivata di serie) manda il parlato riconosciuto dritto alla traduzione.
- La lettura ad alta voce (TTS) legge il testo inserito nella lingua di origine e la traduzione nella lingua di destinazione. Tocca il pulsante dell'altoparlante per ascoltare, toccalo di nuovo per fermare. Passando all'altro altoparlante la riproduzione viene sostituita; cambiando testo o coppia di lingue, o uscendo dall'app, si ferma.
- La modalità Dialogo è una schermata a parte con un grande pulsante per lingua: tocca una lingua, parla e la traduzione appare e viene letta automaticamente. Il pulsante Dialogo nella schermata principale si può nascondere nelle Impostazioni.
- La cronologia salva le ultime 30 traduzioni riuscite sull'orologio. Tocca una voce per ripristinare coppia di lingue, testo e risultato. La stella salva una voce in Traduzioni preferite e la cronologia si cancella con un pulsante.
- La vista a schermo intero mostra la traduzione grande e centrata, comoda da mostrare a qualcuno.
- I modelli di traduzione si scaricano da soli al primo uso (~30 MB per lingua, con qualsiasi rete) o in anticipo dalle Impostazioni. Lì puoi eliminare un modello o tutti i modelli scaricati, con conferma. L'inglese è integrato in ML Kit. La lettura usa il sintetizzatore vocale di sistema e non salva modelli nell'app.
- Tile di Wear OS con due scorciatoie: Traduci (schermata principale) e Dialogo.
- Feedback aptico sulle azioni principali (traduci, inverti, seleziona, preferiti, lettura, errori), con interruttore e tre intensità nelle Impostazioni.
- 14 lingue dell'interfaccia: inglese, russo, spagnolo, tedesco, francese, italiano, portoghese, cinese semplificato, giapponese, coreano, turco, ucraino, polacco e indonesiano. Di serie l'app segue la lingua dell'orologio; puoi anche sceglierne una nelle Impostazioni e la modifica si applica subito.
- Impostazioni, coppie di lingue, lingue recenti e preferite e cronologia vengono salvate localmente sull'orologio.

## Per iniziare

1. Nella schermata principale tocca la lingua di origine o quella di destinazione per scegliere la coppia. Il pulsante ⇄ le scambia.
2. Scrivi il testo con la tastiera dell'orologio oppure tocca il microfono e pronuncia una frase.
3. Tocca Traduci. La prima traduzione verso una nuova lingua scarica il suo modello (~30 MB per lingua). Nel frattempo gira un indicatore senza percentuale.
4. Quando appare la traduzione, usa il pulsante dell'altoparlante per ascoltarla, la stella per salvarla nei preferiti o il pulsante a schermo intero per vederla in grande.

## Impostazioni

| Impostazione | Cosa fa | Predefinito |
|---|---|---|
| Pulsante microfono | Mostra o nasconde il microfono nella schermata principale | Attivo |
| Pulsante dialogo | Mostra o nasconde il pulsante Dialogo nella schermata principale | Attivo |
| Feedback aptico | Breve vibrazione sulle azioni principali | Attivo |
| Intensità vibrazione | Leggera, Media o Forte | Media |
| Traduci automaticamente | Avvia la traduzione subito dopo l'input vocale | Disattivo |
| Pulsante di lettura | Dove mostrare gli altoparlanti: Input e traduzione, Solo input, Solo traduzione o Nascondi | Input e traduzione |
| Lingua dell'interfaccia | Come nel sistema o una delle 14 lingue; si applica subito | Come nel sistema |
| Modelli scaricati | Elenco dei modelli scaricati; permette di scaricarli in anticipo o eliminarli | — |
| Informazioni | Versione dell'app, privacy, licenze e link al codice sorgente | — |

Le modifiche vengono salvate subito.

## Modelli di traduzione

ML Kit traduce sul dispositivo, quindi ogni lingua diversa dall'inglese ha bisogno del proprio modello, circa 30 MB. L'inglese è integrato in ML Kit e non va scaricato a parte. L'app non richiede il Wi-Fi: i modelli si scaricano via Wi-Fi o tramite hotspot del telefono.

I modelli si possono scaricare alla prima traduzione o in anticipo da Impostazioni → Modelli scaricati. Nella stessa schermata puoi eliminare un modello o tutti quelli scaricati; alla prossima traduzione con quella lingua il modello verrà scaricato di nuovo. Eliminare i modelli non tocca impostazioni, cronologia e preferiti.

## Privacy

- La traduzione avviene sull'orologio. Il testo non viene inviato a nessun server.
- Nessun account, nessuna pubblicità, nessuna analisi e nessun report di crash.
- Internet serve solo a scaricare i modelli linguistici di ML Kit.
- La lettura è affidata al sintetizzatore vocale di sistema dell'orologio; l'app non invia il testo da nessuna parte per questo.
- Input vocale e lettura dipendono dai servizi vocali di sistema dell'orologio; il loro funzionamento online o offline dipende dall'orologio e dalle sue app di sistema.

## Domande frequenti

**Funziona senza telefono?** Sì. Wear Translator è un'app autonoma per l'orologio e non richiede un'app companion.

**Funziona offline?** Sì, una volta scaricati i modelli necessari. Input vocale e lettura sono servizi di sistema e possono richiedere una connessione a seconda dell'orologio.

**Perché input vocale o lettura non sono disponibili?** Entrambi usano i servizi di sistema dell'orologio. Se l'orologio non ha il riconoscimento vocale o il sintetizzatore per quella lingua, l'app mostra un errore chiaro. Il pulsante del microfono si può nascondere nelle Impostazioni.

**Le mie traduzioni vengono inviate da qualche parte?** No. La traduzione avviene sull'orologio con ML Kit, mentre cronologia e preferiti restano nella memoria locale.

## Installazione

Scarica l'APK più recente da [GitHub Releases](../../releases). Le build release sono ottimizzate con R8 e sull'orologio sono molto più veloci delle build debug.

### Installare su un orologio Wear OS con adb

1. Sull'orologio attiva **Opzioni sviluppatore → Debug ADB → Debug wireless**.
2. Abbina il computer all'orologio (una sola volta):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Collegati con l'IP e la **porta di connessione** mostrati in Debug wireless:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Installa l'APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

Orologio e computer devono essere sulla stessa rete Wi-Fi (o collegati tramite hotspot del telefono). Serve Wear OS 3 o successivo.

Se l'orologio non si collega, consulta [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): la guida passo passo al debug wireless è in russo.

## Compilare dai sorgenti

Requisiti: JDK 21 e Android SDK con la piattaforma `android-37.1` (compileSdk 37.1).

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

L'APK debug finisce in `app/build/outputs/apk/debug/app-debug.apk`. È solo per lo sviluppo: Compose in debug sull'orologio è parecchio più lento, quindi per l'uso quotidiano e per misurare le prestazioni usa una build release (`./gradlew assembleRelease`, firmata con la tua chiave di release o un keystore locale temporaneo).

Altri documenti per sviluppatori:
- [AGENTS.md](AGENTS.md): specifica del progetto, architettura, regole e checklist di verifica (in russo).
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): collegare un orologio Wear OS via Wi-Fi (in russo).
- [docs/RELEASING.md](docs/RELEASING.md): segreti di firma e pubblicazione di una versione (in russo).

## Tecnologie

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Tile di Wear OS + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (modelli sul dispositivo) e ML Kit Language Identification (sul dispositivo)
- DataStore Preferences per lingue scelte, impostazioni, lingue recenti e preferite e cronologia con preferiti
- `RecognizerIntent` di sistema per il riconoscimento vocale
- `TextToSpeech` di Android per la lettura (senza servizi cloud né permessi extra)
- `VibratorManager`/`Vibrator` di Android per il feedback aptico (con controllo dell'ampiezza se disponibile)

## Aspetto

L'interfaccia usa i componenti nativi Wear OS Material 3 con una palette scura ad alto contrasto, angoli arrotondati e un interruttore monocromatico in stile OpenCode, ispirato all'app OpenCode (sfondo `#0C0C0C`, schede `#161616`, testo `#FAFAFA`, accento `#6B8FFF`).

Titoli, pulsanti ed etichette usano il carattere ufficiale **OpenMono** (OpenMono 1.001, creato da Anomaly su base Iosevka, licenza SIL Open Font License 1.1). Il testo corrente e le traduzioni usano il sans-serif di sistema, così tutte le lingue si vedono bene. La licenza del carattere si trova in [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) e nell'APK in `assets/licenses/`.

## Licenza

MIT — vedi [LICENSE](LICENSE).
