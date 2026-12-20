# Wear Translator

[English](README.md) | [Русский](README.ru.md) | **Español** | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator es un traductor gratuito y de código abierto para relojes Wear OS (requiere Wear OS 3 o posterior). Funciona por completo en el reloj: no necesita app en el teléfono, ni cuenta, ni anuncios, ni analíticas. Elige un par de idiomas, escribe texto con el teclado del reloj o díctalo por voz, pulsa **Traducir** y escucha la entrada o la traducción con la salida de voz del reloj.

La traducción la hace Google ML Kit en el propio reloj. Cuando los modelos de idioma ya están descargados, la app funciona sin conexión.

## Capturas de pantalla

| Pantalla principal | Traducción | Ajustes |
|---|---|---|
| ![Pantalla principal](docs/screenshots/main.png) | ![Traducción](docs/screenshots/translation.png) | ![Ajustes](docs/screenshots/settings.png) |

## Funciones

- Traducción en el dispositivo con Google ML Kit Translate: 59 idiomas, sin servicios en la nube.
- Cualquier par de idiomas. Las secciones Favoritos y Recientes aparecen al principio de la lista, el botón ⇄ intercambia los idiomas y el idioma de origen se puede poner en Detectar idioma (ML Kit Language Identification en el dispositivo).
- Entrada de texto con el teclado del reloj y un botón para borrar rápido, además de entrada de voz con el reconocedor de voz del sistema. La opción Traducir automáticamente (desactivada de serie) manda el texto reconocido directo a la traducción.
- La lectura en voz alta (TTS) lee el texto escrito en el idioma de origen y la traducción en el idioma de destino. Pulsa el botón de altavoz para escuchar y otra vez para parar. Si cambias al otro altavoz, se sustituye la reproducción; si cambias el texto o la pareja de idiomas, o sales de la app, la lectura se detiene.
- El modo Diálogo es una pantalla aparte con un botón grande para cada idioma: toca uno, habla y la traducción aparece y se lee en voz alta automáticamente. El botón de diálogo de la pantalla principal se puede ocultar en Ajustes.
- El historial guarda las 30 últimas traducciones correctas en el reloj. Toca una entrada para recuperar el par de idiomas, el texto y el resultado. Marca con la estrella las que quieras en Traducciones favoritas o borra todo el historial con un botón.
- La vista a pantalla completa muestra la traducción grande y centrada para enseñársela a otra persona.
- Los modelos de traducción se descargan solos la primera vez (~30 MB por idioma, con cualquier red) o antes de tiempo desde Ajustes. Ahí mismo puedes borrar un modelo o todos a la vez, con confirmación. El inglés viene integrado en ML Kit. La lectura usa el sintetizador de voz del sistema y no guarda modelos en la app.
- Baldosa de Wear OS con dos accesos: Traducir (pantalla principal) y Diálogo.
- Vibración en las acciones principales (traducir, intercambiar, seleccionar, favoritos, lectura, errores), con interruptor de encendido/apagado y tres niveles de intensidad en Ajustes.
- 14 idiomas de interfaz: inglés, ruso, español, alemán, francés, italiano, portugués, chino simplificado, japonés, coreano, turco, ucraniano, polaco e indonesio. De serie la app sigue el idioma del reloj; también puedes elegir cualquiera en Ajustes y el cambio se aplica al momento.
- Los ajustes, las parejas de idiomas, los idiomas recientes y favoritos y el historial se guardan en el reloj.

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

- La traducción ocurre en el reloj. Tu texto no se envía a ningún servidor.
- Sin cuentas, sin anuncios, sin analíticas y sin informes de errores.
- Internet solo se usa para descargar los modelos de idioma de ML Kit.
- La lectura la hace el sintetizador de voz del sistema del reloj; la app no envía el texto a ningún sitio para eso.
- La entrada de voz y la lectura dependen de los servicios de voz del sistema del reloj; si funcionan en línea o sin conexión depende del reloj y de sus apps del sistema.

## Preguntas frecuentes

**¿Funciona sin teléfono?** Sí. Wear Translator es una app independiente para el reloj y no necesita app complementaria.

**¿Funciona sin conexión?** Sí, cuando los modelos necesarios ya están descargados. La entrada de voz y la lectura son servicios del sistema y pueden necesitar conexión según el reloj.

**¿Por qué no está disponible la entrada de voz o la lectura?** Las dos usan los servicios del sistema del reloj. Si el reloj no tiene reconocedor de voz o sintetizador para ese idioma, la app muestra un error claro. El botón de micrófono se puede ocultar en Ajustes.

**¿Se envían mis traducciones a algún sitio?** No. La traducción se hace en el reloj con ML Kit, y el historial y los favoritos se guardan en el almacenamiento local.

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

Más documentación para desarrolladores:
- [AGENTS.md](AGENTS.md): especificación del proyecto, arquitectura, reglas y lista de comprobación (en ruso).
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): cómo conectar un reloj Wear OS por Wi-Fi (en ruso).
- [docs/RELEASING.md](docs/RELEASING.md): secretos de firma y publicación de versiones (en ruso).

## Tecnologías

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Baldosas de Wear OS + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (modelos en el dispositivo) y ML Kit Language Identification (en el dispositivo)
- DataStore Preferences para los idiomas seleccionados, ajustes, idiomas recientes y favoritos e historial con favoritos
- `RecognizerIntent` del sistema para pasar voz a texto
- `TextToSpeech` de Android para la lectura en voz alta (sin servicios en la nube ni permisos extra)
- `VibratorManager`/`Vibrator` de Android para la vibración (con control de amplitud si está disponible)

## Diseño

La interfaz usa componentes nativos de Wear OS Material 3 con una paleta oscura de alto contraste, esquinas redondeadas y un interruptor monocromo al estilo de OpenCode, inspirado en la app OpenCode (fondo `#0C0C0C`, tarjetas `#161616`, texto `#FAFAFA`, acento `#6B8FFF`).

Los títulos, botones y etiquetas usan la tipografía oficial **OpenMono** (OpenMono 1.001, creada por Anomaly sobre Iosevka, licencia SIL Open Font License 1.1). El texto normal y las traducciones usan la sans-serif del sistema para que todos los idiomas se vean bien. La licencia de la fuente está en [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) y dentro del APK, en `assets/licenses/`.

## Licencia

MIT; consulta [LICENSE](LICENSE).
