# Wear Translator

[English](README.md) | [Русский](README.ru.md) | **Español** | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator es un traductor gratuito y de código abierto para relojes Wear OS (requiere Wear OS 3 o posterior). Funciona en el reloj por sí solo: no necesita app en el teléfono, ni cuenta, ni anuncios, ni analíticas. Elige un par de idiomas, escribe texto con el teclado del reloj o díctalo por voz, pulsa **Traducir** y escucha la entrada o la traducción con la salida de voz del reloj.

La traducción usa Google ML Kit en el propio reloj. Si los modelos de idioma ya están descargados, la app funciona sin conexión.

## Capturas de pantalla

| Pantalla principal | Traducción | Ajustes |
|---|---|---|
| ![Pantalla principal](docs/screenshots/main.png) | ![Traducción](docs/screenshots/translation.png) | ![Ajustes](docs/screenshots/settings.png) |

## Funciones

Google ML Kit Translate traduce 59 idiomas en el dispositivo y no necesita ningún servicio en la nube. Sirve cualquier par de idiomas. Las secciones Favoritos y Recientes aparecen al principio de la lista de idiomas, el botón ⇄ intercambia los idiomas y el idioma de origen se puede poner en Detectar idioma, que usa ML Kit Language Identification en el dispositivo.

Puedes escribir texto con el teclado del reloj (hay un botón para borrar) o dictarlo con el reconocedor de voz del sistema. Si activas Traducir automáticamente, el texto reconocido pasa directo a la traducción. La lectura en voz alta (TTS) lee el texto escrito en el idioma de origen y la traducción en el de destino. Toca el botón de altavoz para escuchar y otra vez para parar. Si cambias al otro altavoz, se sustituye la reproducción; si cambias el texto o la pareja de idiomas, o sales de la app, la lectura se detiene.

El modo Diálogo es una pantalla aparte con un botón grande para cada idioma. Toca un idioma, habla y la traducción aparece y se lee en voz alta automáticamente. El botón Diálogo de la pantalla principal se puede ocultar en Ajustes.

El historial guarda las 30 últimas traducciones correctas en el reloj. Toca una entrada para recuperar su pareja de idiomas, el texto y el resultado. La estrella guarda la entrada en Traducciones favoritas, que tiene su propia pantalla, y un botón borra todo el historial. Cualquier traducción también se puede abrir a pantalla completa, grande y centrada, para enseñársela a otra persona.

Los modelos de traducción se descargan solos la primera vez (~30 MB por idioma, con cualquier red) o antes desde Ajustes. En esa misma pantalla puedes borrar un modelo o todos los descargados, con confirmación previa. El inglés viene integrado en ML Kit. La lectura usa el sintetizador de voz del sistema del reloj y no guarda modelos en la app.

La baldosa de Wear OS ofrece dos accesos: Traducir abre la pantalla principal y Diálogo va directo al modo Diálogo. Las acciones principales (traducir, intercambiar, seleccionar, favoritos, lectura y errores) dan una vibración corta, que se puede desactivar o ajustar a una de tres intensidades en Ajustes. La interfaz está disponible en 14 idiomas: inglés, ruso, español, alemán, francés, italiano, portugués, chino simplificado, japonés, coreano, turco, ucraniano, polaco e indonesio. Por defecto sigue el idioma del reloj y una elección manual se aplica al momento. Los ajustes, los idiomas elegidos, los idiomas recientes y favoritos y el historial se guardan en el reloj.

## Primeros pasos

1. En la pantalla principal, toca el idioma de origen o el de destino para elegir la pareja. El botón ⇄ los intercambia.
2. Escribe texto con el teclado del reloj o toca el micrófono y di una frase.
3. Pulsa Traducir. La primera traducción a un idioma nuevo descarga su modelo (~30 MB por idioma). Mientras tanto se ve un indicador sin porcentaje.
4. Cuando aparezca la traducción, usa el botón de altavoz para oírla, la estrella para guardarla en favoritos o el botón de pantalla completa para verla en grande.

## Ajustes

| Ajuste | Qué hace | Por defecto |
|---|---|---|
| Botón de micrófono | Muestra u oculta el micrófono en la pantalla principal | Activado |
| Botón de diálogo | Muestra u oculta el botón Diálogo en la pantalla principal | Activado |
| Vibración | Vibración corta en las acciones principales | Activada |
| Intensidad de vibración | Suave, Media o Fuerte | Media |
| Traducir automáticamente | Empieza la traducción justo después de la entrada de voz | Desactivado |
| Botón de lectura | Dónde se muestran los altavoces: Entrada y traducción, Solo entrada, Solo traducción u Ocultar | Entrada y traducción |
| Idioma de la interfaz | Como en el sistema o cualquiera de los 14 idiomas; se aplica al momento | Como en el sistema |
| Modelos descargados | Lista de modelos descargados; permite descargarlos antes de tiempo o eliminarlos | — |
| Acerca de | Versión de la app, privacidad, licencias y enlace al código fuente | — |

Todos los cambios se guardan al momento.

## Modelos de traducción

ML Kit traduce en el dispositivo, así que cada idioma distinto del inglés necesita su propio modelo de unos 30 MB. El inglés viene integrado en ML Kit y no hay que descargarlo aparte. La app no exige Wi-Fi: los modelos se descargan por Wi-Fi o con la zona Wi-Fi del teléfono.

Los modelos se pueden descargar en la primera traducción o antes en Ajustes → Modelos descargados. En esa misma pantalla puedes eliminar un modelo o todos los descargados; la próxima traducción a ese idioma volverá a descargar el modelo. Borrar modelos no toca los ajustes, el historial ni los favoritos.

## Privacidad

La traducción ocurre en el reloj y tu texto no se envía a ningún servidor. No hay cuentas, anuncios, analíticas ni informes de errores. Internet solo se usa para descargar los modelos de idioma de ML Kit.

La lectura la hace el sintetizador de voz del sistema del reloj; la app no envía el texto a ningún sitio para eso. La entrada de voz y la lectura dependen de los servicios de voz del sistema del reloj, así que pueden necesitar conexión y su funcionamiento en línea o sin conexión depende del reloj y de sus apps del sistema. Si el reloj no tiene reconocedor de voz o sintetizador para un idioma, la app muestra un error claro. El botón de micrófono se puede ocultar en Ajustes.

## Instalación

Descarga el APK más reciente en [GitHub Releases](../../releases). Las versiones release están optimizadas con R8 y van mucho más rápidas en el reloj que las debug.

### Instalar en un reloj Wear OS con adb

1. Activa en el reloj **Opciones de desarrollador → Depuración por ADB → Depuración inalámbrica**.
2. Empareja el ordenador con el reloj (una vez):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Conéctate con la IP y el **puerto de conexión** que aparecen en Depuración inalámbrica:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Instala el APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

El reloj y el ordenador tienen que estar en la misma red Wi-Fi (o conectados a la zona Wi-Fi de un teléfono). Hace falta Wear OS 3 o posterior.

Si el reloj no se conecta, consulta [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md); la guía paso a paso de depuración inalámbrica está en ruso.

## Compilar desde el código fuente

Requisitos: JDK 21 y Android SDK con la plataforma `android-37.1` (compileSdk 37.1).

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

El APK de debug se genera en `app/build/outputs/apk/debug/app-debug.apk`. Es solo para desarrollo: Compose en debug va bastante más lento en el reloj, así que para usar la app y medir el rendimiento usa una versión release (`./gradlew assembleRelease`, firmada con tu clave de release o un keystore local temporal).

Más documentación para desarrolladores: [AGENTS.md](AGENTS.md) reúne la especificación del proyecto, la arquitectura, las reglas y la lista de comprobación (en ruso); [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) explica cómo conectar un reloj Wear OS por Wi-Fi (en ruso); y [docs/RELEASING.md](docs/RELEASING.md) cubre los secretos de firma y la publicación de versiones (en ruso).

## Tecnologías

La app está escrita en Kotlin con Jetpack Compose for Wear OS Material 3. La navegación usa Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`) y la baldosa usa Wear OS Tiles con ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). La traducción y la identificación de idioma funcionan en el dispositivo con Google ML Kit Translate y ML Kit Language Identification. Los idiomas seleccionados, los ajustes, los idiomas recientes y favoritos y el historial con favoritos viven en DataStore Preferences. El reconocimiento de voz usa `RecognizerIntent` del sistema, la lectura usa `TextToSpeech` de Android (sin servicio en la nube ni permisos extra) y la vibración usa `VibratorManager`/`Vibrator` con control de amplitud cuando está disponible.

## Diseño

La interfaz usa componentes nativos de Wear OS Material 3 con una paleta oscura de alto contraste, esquinas redondeadas y un interruptor monocromo al estilo de OpenCode, inspirado en la app OpenCode (fondo `#0C0C0C`, tarjetas `#161616`, texto `#FAFAFA`, acento `#6B8FFF`).

Los títulos, botones y etiquetas usan la tipografía oficial **OpenMono** (OpenMono 1.001, creada por Anomaly sobre Iosevka, licencia SIL Open Font License 1.1). El texto normal y las traducciones usan la sans-serif del sistema para que todos los idiomas se vean bien. La licencia de la fuente está en [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) y dentro del APK, en `assets/licenses/`.

## Licencia

MIT. Consulta [LICENSE](LICENSE).
