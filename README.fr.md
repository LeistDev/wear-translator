# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | **Français** | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator est un traducteur gratuit et open source pour montres connectées Wear OS (Wear OS 3 ou plus récent). Il fonctionne seul sur la montre : pas d'application téléphone, pas de compte, pas de publicité ni d'analyse. Choisissez une paire de langues, saisissez du texte avec le clavier de la montre ou dictez-le à la voix, touchez **Traduire** et écoutez la saisie ou la traduction grâce à la synthèse vocale de la montre.

La traduction utilise Google ML Kit directement sur la montre. Une fois les modèles de langue téléchargés, l'application fonctionne hors ligne.

## Captures d'écran

| Écran principal | Traduction | Paramètres |
|---|---|---|
| ![Écran principal](docs/screenshots/main.png) | ![Traduction](docs/screenshots/translation.png) | ![Paramètres](docs/screenshots/settings.png) |

## Fonctionnalités

Google ML Kit Translate traduit 59 langues sur l'appareil, sans service cloud. Toutes les paires de langues sont possibles. Les sections Favoris et Récents sont en haut de la liste, le bouton ⇄ inverse les langues et la langue source peut être réglée sur Détecter la langue, qui utilise ML Kit Language Identification sur l'appareil.

Vous pouvez saisir du texte avec le clavier de la montre (un bouton permet de l'effacer) ou le dicter via la reconnaissance vocale du système. Si Traduire automatiquement est activé, la parole reconnue part directement en traduction. La lecture à voix haute (TTS) lit le texte saisi dans la langue source et la traduction dans la langue cible. Touchez le bouton haut-parleur pour écouter, touchez-le à nouveau pour arrêter. Passer à l'autre bouton haut-parleur remplace la lecture ; modifier le texte ou la paire de langues, ou quitter l'application, l'arrête.

Le mode Dialogue est un écran à part avec un grand bouton par langue. Touchez une langue, parlez, et la traduction s'affiche et est lue automatiquement. Le bouton Dialogue de l'écran principal peut être masqué dans Paramètres.

L'historique conserve les 30 dernières traductions réussies sur la montre. Touchez une entrée pour retrouver sa paire de langues, son texte et son résultat. L'étoile enregistre l'entrée dans Traductions favorites, qui a son propre écran, et un bouton vide tout l'historique. Chaque traduction peut aussi s'ouvrir en plein écran, en grand et au centre, pratique pour la montrer à quelqu'un.

Les modèles de traduction se téléchargent automatiquement à la première utilisation (~30 Mo par langue, sur n'importe quel réseau) ou à l'avance dans Paramètres. Le même écran permet de supprimer un modèle ou tous les modèles téléchargés, avec confirmation. L'anglais est intégré à ML Kit. La lecture utilise la synthèse vocale du système de la montre et ne stocke aucun modèle dans l'application.

Une tuile Wear OS propose deux raccourcis : Traduire ouvre l'écran principal et Dialogue mène directement au mode Dialogue. Les actions principales (traduire, inverser, sélectionner, favoris, lecture et erreurs) donnent une courte vibration, qu'on peut couper ou régler sur l'une des trois intensités dans Paramètres. L'interface existe en 14 langues : anglais, russe, espagnol, allemand, français, italien, portugais, chinois simplifié, japonais, coréen, turc, ukrainien, polonais et indonésien. Par défaut, elle suit la langue de la montre et un choix manuel s'applique immédiatement. Les paramètres, les langues choisies, les langues récentes et favorites et l'historique sont stockés sur la montre.

## Démarrage rapide

1. Sur l'écran principal, touchez la langue source ou cible pour choisir une paire. Le bouton ⇄ les inverse.
2. Saisissez du texte avec le clavier de la montre ou touchez le micro et dites une phrase.
3. Touchez Traduire. La première traduction vers une nouvelle langue télécharge son modèle (~30 Mo par langue). Un indicateur sans pourcentage s'affiche pendant ce temps.
4. Une fois la traduction affichée, utilisez le bouton haut-parleur pour l'écouter, l'étoile pour l'enregistrer dans les favoris ou le bouton plein écran pour l'afficher en grand.

## Paramètres

| Paramètre | Rôle | Par défaut |
|---|---|---|
| Bouton micro | Affiche ou masque le micro sur l'écran principal | Activé |
| Bouton dialogue | Affiche ou masque le bouton Dialogue sur l'écran principal | Activé |
| Retour haptique | Courte vibration sur les actions principales | Activé |
| Intensité des vibrations | Légère, Moyenne ou Forte | Moyenne |
| Traduire automatiquement | Lance la traduction juste après la saisie vocale | Désactivé |
| Bouton de lecture | Où afficher les boutons haut-parleur : Saisie et traduction, Saisie uniquement, Traduction uniquement ou Masquer | Saisie et traduction |
| Langue de l'interface | Comme dans le système ou l'une des 14 langues ; s'applique immédiatement | Comme dans le système |
| Modèles téléchargés | Liste des modèles téléchargés ; permet de les télécharger à l'avance ou de les supprimer | — |
| À propos | Version de l'application, confidentialité, licences et lien vers le code source | — |

Toute modification est enregistrée immédiatement.

## Modèles de traduction

ML Kit traduit sur l'appareil : chaque langue autre que l'anglais a donc besoin de son propre modèle d'environ 30 Mo. L'anglais est intégré à ML Kit et ne se télécharge pas à part. L'application n'exige pas le Wi-Fi : les modèles se téléchargent en Wi-Fi ou via le partage de connexion d'un téléphone.

Les modèles peuvent être téléchargés à la première traduction ou à l'avance dans Paramètres → Modèles téléchargés. Sur ce même écran, vous pouvez supprimer un modèle ou tous les modèles téléchargés ; la prochaine traduction dans cette langue retéléchargera le modèle. Supprimer des modèles ne touche ni aux paramètres, ni à l'historique, ni aux favoris.

## Confidentialité

La traduction se fait sur la montre et votre texte n'est envoyé à aucun serveur. Il n'y a ni compte, ni publicité, ni analyse, ni rapport de plantage. Internet sert uniquement à télécharger les modèles de langue ML Kit.

La lecture est assurée par la synthèse vocale du système de la montre ; l'application n'envoie le texte nulle part pour cela. La saisie vocale et la lecture reposent sur les services vocaux du système de la montre : ils peuvent donc avoir besoin d'une connexion, et leur fonctionnement en ligne ou hors ligne dépend de la montre et de ses applications système. Si la montre n'a pas de reconnaissance vocale ou de synthèse vocale pour une langue, l'application affiche une erreur claire. Le bouton micro peut être masqué dans Paramètres.

## Installation

Téléchargez le dernier APK depuis [GitHub Releases](../../releases). Les versions release sont optimisées avec R8 et sont bien plus rapides sur une montre que les versions debug.

### Installer sur une montre Wear OS via adb

1. Activez sur la montre **Options pour les développeurs → Débogage ADB → Débogage sans fil**.
2. Associez l'ordinateur à la montre (une fois) :
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Connectez-vous avec l'IP et le **port de connexion** affichés dans Débogage sans fil :
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Installez l'APK :
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

La montre et l'ordinateur doivent être sur le même réseau Wi-Fi (ou connectés via le partage de connexion d'un téléphone). Wear OS 3 ou plus récent est requis.

Si la montre ne se connecte pas, consultez [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) : le guide pas à pas du débogage sans fil est en russe.

## Compiler depuis les sources

Prérequis : JDK 21 et Android SDK avec la plateforme `android-37.1` (compileSdk 37.1).

Windows (PowerShell) :
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Linux/macOS :
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

L'APK debug est généré dans `app/build/outputs/apk/debug/app-debug.apk`. Il est réservé au développement : Compose en debug est nettement plus lent sur une montre ; pour un usage réel et les mesures de performances, utilisez une version release (`./gradlew assembleRelease`, signée avec votre clé de release ou un keystore local temporaire).

Autres documents pour développeurs : [AGENTS.md](AGENTS.md) couvre la spécification du projet, l'architecture, les règles et la liste de vérification (en russe) ; [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) explique comment connecter une montre Wear OS en Wi-Fi (en russe) ; et [docs/RELEASING.md](docs/RELEASING.md) détaille les secrets de signature et la publication d'une version (en russe).

## Technologies

L'application est écrite en Kotlin avec Jetpack Compose for Wear OS Material 3. La navigation utilise Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`) et la tuile repose sur Wear OS Tiles avec ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). La traduction et la détection de langue fonctionnent sur l'appareil via Google ML Kit Translate et ML Kit Language Identification. Les langues choisies, les paramètres, les langues récentes et favorites et l'historique avec favoris vivent dans DataStore Preferences. La reconnaissance vocale passe par `RecognizerIntent` du système, la lecture par `TextToSpeech` d'Android (sans service cloud ni permission supplémentaire) et le retour haptique par `VibratorManager`/`Vibrator`, avec contrôle d'amplitude si disponible.

## Apparence

L'interface utilise les composants natifs Wear OS Material 3 avec une palette sombre à fort contraste, des coins arrondis et un interrupteur monochrome dans le style OpenCode, inspiré de l'application OpenCode (fond `#0C0C0C`, cartes `#161616`, texte `#FAFAFA`, accent `#6B8FFF`).

Les titres, boutons et libellés utilisent la police officielle **OpenMono** (OpenMono 1.001, créée par Anomaly à partir d'Iosevka, licence SIL Open Font License 1.1). Le texte courant et les traductions utilisent la sans-serif du système pour que toutes les langues s'affichent correctement. La licence de la police se trouve dans [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) et dans l'APK sous `assets/licenses/`.

## Licence

MIT. Voir [LICENSE](LICENSE).
