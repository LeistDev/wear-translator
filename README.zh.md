# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | **中文** | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator 是一款面向 Wear OS 智能手表的免费开源翻译器，需要 Wear OS 3 或更高版本。它完全在手表上运行：不需要手机端应用，也没有账号、广告和数据分析。选好语言对，用手表键盘输入文字或直接说话，点按“翻译”，再用手表自带的语音输出朗读原文或译文。

翻译由 Google ML Kit 在手表上完成。下载好语言模型后，应用离线也能使用。

## 截图

| 主屏幕 | 翻译 | 设置 |
|---|---|---|
| ![主屏幕](docs/screenshots/main.png) | ![翻译](docs/screenshots/translation.png) | ![设置](docs/screenshots/settings.png) |

## 功能

- 使用 Google ML Kit Translate 在设备上翻译：59 种语言，不依赖云服务。
- 支持任意语言对。语言列表顶部有“收藏”和“最近使用”分区，⇄ 按钮可以交换语言，源语言还可以选择“检测语言”（由设备上的 ML Kit Language Identification 完成）。
- 可以用手表键盘输入文字，并有快捷清除按钮；也可以用系统语音识别进行语音输入。可选设置“自动翻译”会把识别出的语音直接送去翻译。
- 语音输出（TTS）可以朗读源语言的输入文字和目标语言的译文。点按扬声器按钮开始朗读，再点一次停止。切换到另一个扬声器按钮会替换当前朗读；修改文字或语言对、离开应用时，朗读会停止。
- 对话模式是一个独立屏幕，每种语言有一个大按钮：点按语言、说话，译文会自动显示并朗读。主屏幕上的对话按钮可以在设置中隐藏。
- 历史记录会在手表上保存最近 30 条成功的翻译。点按一条记录可以恢复语言对、原文和译文。点星标可以把记录保存到“收藏的翻译”，也可以一键清除全部历史记录。
- 全屏视图会把译文以大号字体居中显示，方便拿给别人看。
- 翻译模型会在首次使用时自动下载（每种语言约 30 MB，任何网络都行），也可以在设置中提前下载。在同一个屏幕可以删除单个模型或全部已下载模型，删除前会确认。英语已内置在 ML Kit 中。朗读使用系统文字转语音引擎，不会在应用中保存模型。
- Wear OS 卡片提供两个快捷入口：“翻译”（主屏幕）和“对话”。
- 主要操作（翻译、交换语言、选择、收藏、朗读、错误）会有触觉反馈；在设置中可以开关振动并选择三档强度。
- 界面支持 14 种语言：英语、俄语、西班牙语、德语、法语、意大利语、葡萄牙语、简体中文、日语、韩语、土耳其语、乌克兰语、波兰语和印度尼西亚语。默认跟随手表系统语言，也可以在设置中手动选择，切换后立即生效。
- 设置、语言对、最近使用和收藏的语言以及历史记录都保存在手表本地。

## 快速上手

1. 在主屏幕点按源语言或目标语言，选择语言对。⇄ 按钮可以交换两者。
2. 用手表键盘输入文字，或点按麦克风说一句话。
3. 点按“翻译”。第一次翻译到某种新语言时会下载对应模型（每种语言约 30 MB），期间会显示不确定进度指示器。
4. 译文出现后，可以用扬声器按钮朗读、用星标加入收藏，或用全屏按钮放大显示。

## 设置

| 设置项 | 作用 | 默认值 |
|---|---|---|
| 麦克风按钮 | 显示或隐藏主屏幕上的麦克风按钮 | 开启 |
| 对话按钮 | 显示或隐藏主屏幕上的对话按钮 | 开启 |
| 触觉反馈 | 主要操作时短振动 | 开启 |
| 振动强度 | 轻、中、强 | 中 |
| 自动翻译 | 语音输入后立即开始翻译 | 关闭 |
| 朗读按钮 | 扬声器按钮显示的位置：输入和译文、仅输入、仅译文或隐藏 | 输入和译文 |
| 界面语言 | 跟随系统或 14 种语言中的任意一种；立即生效 | 跟随系统 |
| 已下载的模型 | 显示已下载的翻译模型；可以提前下载或删除 | — |
| 关于 | 应用版本、隐私说明、许可证和源代码链接 | — |

所有更改都会立即保存。

## 翻译模型

ML Kit 在设备上翻译，所以除英语外，每种语言都需要自己的模型，大小约 30 MB。英语已内置在 ML Kit 中，不需要单独下载。应用不要求 Wi-Fi：通过 Wi-Fi 或手机热点都可以下载模型。

模型可以在首次翻译时下载，也可以在“设置 → 已下载的模型”中提前下载。在同一个屏幕可以删除单个模型或全部已下载模型；下次用该语言翻译时会重新下载。删除模型不会影响设置、历史记录和收藏。

## 隐私

- 翻译在手表上完成，你的文字不会发送到任何服务器。
- 没有账号、广告、数据分析，也没有崩溃报告工具。
- 网络只用于下载 ML Kit 语言模型。
- 朗读由手表的系统文字转语音引擎完成，应用不会为此把文字发送到别处。
- 语音输入和朗读依赖手表的系统语音服务；它们在线还是离线工作取决于手表和系统应用。

## 常见问题

**没有手机能用吗？** 可以。Wear Translator 是独立的手表应用，不需要配套应用。

**离线能用吗？** 可以，只要所需的语言模型已经下载。语音输入和朗读属于系统服务，是否需要联网取决于手表。

**为什么语音输入或朗读不可用？** 两者都使用手表的系统服务。如果手表没有对应语言的语音识别或文字转语音引擎，应用会显示清楚的错误提示。麦克风按钮可以在设置中隐藏。

**我的翻译会被发送到别处吗？** 不会。翻译通过 ML Kit 在手表上运行，历史记录和收藏都保存在本地。

## 安装

从 [GitHub Releases](../../releases) 下载最新的 APK。发布版本经过 R8 优化，在手表上比调试版本快得多。

### 通过 adb 在 Wear OS 手表上安装

1. 在手表上启用 **开发者选项 → ADB 调试 → 无线调试**。
2. 将电脑与手表配对（只需一次）：
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. 使用“无线调试”中显示的 IP 和**连接端口**进行连接：
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. 安装 APK：
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

手表和电脑必须在同一个 Wi-Fi 网络中（或通过手机热点连接）。需要 Wear OS 3 或更高版本。

如果手表连不上，请查看 [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md)，里面有无线调试的分步说明（俄语）。

## 从源代码构建

需要 JDK 21 和带 `android-37.1` 平台（compileSdk 37.1）的 Android SDK。

Windows（PowerShell）：
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Linux/macOS：
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

调试版 APK 会生成在 `app/build/outputs/apk/debug/app-debug.apk`。它只适合开发使用：Compose 调试版在手表上明显更慢，日常使用和性能测试请用发布版（`./gradlew assembleRelease`，用你的发布密钥或临时本地 keystore 签名）。

更多开发者文档：
- [AGENTS.md](AGENTS.md)：项目规格、架构、规则和检查清单（俄语）。
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md)：如何通过 Wi-Fi 连接 Wear OS 手表（俄语）。
- [docs/RELEASING.md](docs/RELEASING.md)：发布签名密钥和发版流程（俄语）。

## 技术栈

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3（`androidx.wear.compose:compose-navigation3`）
- Wear OS 卡片 + ProtoLayout（`androidx.wear.tiles:tiles`、`androidx.wear.protolayout:protolayout`）
- Google ML Kit Translate（设备端模型）和 ML Kit Language Identification（设备端）
- DataStore Preferences 保存所选语言、设置、最近和收藏的语言，以及带收藏标记的翻译历史
- 系统 `RecognizerIntent` 用于语音转文字
- 系统 Android `TextToSpeech` 用于朗读（无云服务，无需额外权限）
- Android `VibratorManager`/`Vibrator` 用于触觉反馈（支持振幅控制时使用振幅）

## 设计

界面使用原生 Wear OS Material 3 组件，采用深色高对比度配色、圆角设计和 OpenCode 风格的单色开关，灵感来自 OpenCode 应用（背景 `#0C0C0C`、卡片 `#161616`、文字 `#FAFAFA`、强调色 `#6B8FFF`）。

标题、按钮和标签使用官方 **OpenMono** 字体（OpenMono 1.001，由 Anomaly 基于 Iosevka 制作，SIL Open Font License 1.1）。正文和译文使用系统 sans-serif 字体，确保所有语言都能正确显示。字体许可证位于 [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt)，也打包在 APK 的 `assets/licenses/` 目录中。

## 许可证

MIT，见 [LICENSE](LICENSE)。
