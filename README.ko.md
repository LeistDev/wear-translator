# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | **한국어** | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator는 Wear OS 스마트워치용 무료 오픈 소스 번역기입니다(Wear OS 3 이상 필요). 모든 기능이 시계 안에서 동작합니다. 휴대전화 앱도, 계정도, 광고도, 분석 도구도 필요 없습니다. 언어 쌍을 고르고 시계 키보드로 글자를 입력하거나 음성으로 말한 뒤 **번역**을 누르면, 입력한 텍스트나 번역을 시계의 음성 출력으로 들을 수 있습니다.

번역은 Google ML Kit가 시계에서 직접 처리합니다. 언어 모델을 한 번 내려받으면 오프라인에서도 쓸 수 있습니다.

## 스크린샷

| 메인 화면 | 번역 | 설정 |
|---|---|---|
| ![메인 화면](docs/screenshots/main.png) | ![번역](docs/screenshots/translation.png) | ![설정](docs/screenshots/settings.png) |

## 기능

- Google ML Kit Translate로 기기에서 번역: 59개 언어, 클라우드 서비스 없음.
- 어떤 언어 쌍이든 지원합니다. 언어 목록 위쪽에 즐겨찾기와 최근 사용 구역이 있고, ⇄ 버튼으로 언어를 맞바꿉니다. 원문 언어로 언어 감지를 고를 수도 있습니다(기기 내 ML Kit Language Identification).
- 시계 키보드로 텍스트를 입력하고 빠르게 지우는 버튼이 있으며, 시스템 음성 인식으로 음성 입력도 합니다. 선택 설정인 자동 번역을 켜면 인식된 음성을 바로 번역으로 보냅니다.
- 듣기(TTS)는 입력한 텍스트를 원문 언어로, 번역을 번역 언어로 읽어 줍니다. 스피커 버튼을 누르면 재생되고 다시 누르면 멈춥니다. 다른 스피커 버튼으로 바꾸면 재생이 대체되고, 텍스트나 언어 쌍을 바꾸거나 앱을 나가면 멈춥니다.
- 대화 모드는 언어마다 큰 버튼이 있는 별도 화면입니다. 언어를 누르고 말하면 번역이 표시되고 자동으로 읽힙니다. 메인 화면의 대화 버튼은 설정에서 숨길 수 있습니다.
- 기록에는 최근 성공한 번역 30개가 시계에 저장됩니다. 항목을 누르면 언어 쌍, 텍스트, 결과가 복원됩니다. 별을 누르면 즐겨찾는 번역에 저장되고, 버튼 하나로 기록 전체를 지울 수 있습니다.
- 전체 화면 보기는 번역을 크게 가운데에 보여 주어 다른 사람에게 보여 주기 좋습니다.
- 번역 모델은 처음 사용할 때 자동으로 내려받으며(언어당 ~30MB, 네트워크 종류 무관), 설정에서 미리 내려받을 수도 있습니다. 같은 화면에서 모델을 하나씩 또는 전부 삭제할 수 있고 삭제 전에 확인합니다. 영어는 ML Kit에 내장되어 있습니다. 듣기는 시계의 시스템 TTS 엔진을 사용하며 앱에 모델을 저장하지 않습니다.
- Wear OS 타일에 번역(메인 화면)과 대화 두 가지 바로가기가 있습니다.
- 주요 작업(번역, 언어 바꾸기, 선택, 즐겨찾기, 듣기, 오류)에 햅틱 피드백이 있습니다. 설정에서 켜고 끄거나 진동 세기를 세 단계 중에 고를 수 있습니다.
- 인터페이스 언어 14개: 영어, 러시아어, 스페인어, 독일어, 프랑스어, 이탈리아어, 포르투갈어, 중국어 간체, 일본어, 한국어, 튀르키예어, 우크라이나어, 폴란드어, 인도네시아어. 기본값은 시계 언어를 따르며 설정에서 직접 고를 수도 있고, 바꾸면 바로 적용됩니다.
- 설정, 언어 쌍, 최근 사용 및 즐겨찾기 언어, 기록은 시계에 로컬로 저장됩니다.

## 빠른 시작

1. 메인 화면에서 원문 언어나 번역 언어를 눌러 쌍을 고릅니다. ⇄ 버튼으로 둘을 맞바꿉니다.
2. 시계 키보드로 입력하거나 마이크를 누르고 문장을 말합니다.
3. 번역을 누릅니다. 새 언어로 처음 번역할 때 모델을 내려받습니다(언어당 ~30MB). 그동안 퍼센트 없는 진행 표시가 돕니다.
4. 번역이 나오면 스피커 버튼으로 듣고, 별로 즐겨찾기에 저장하거나, 전체 화면 버튼으로 크게 볼 수 있습니다.

## 설정

| 설정 | 하는 일 | 기본값 |
|---|---|---|
| 마이크 버튼 | 메인 화면에서 마이크 버튼 표시/숨김 | 켜짐 |
| 대화 버튼 | 메인 화면에서 대화 버튼 표시/숨김 | 켜짐 |
| 햅틱 피드백 | 주요 작업 때 짧게 진동 | 켜짐 |
| 진동 세기 | 약, 중, 강 | 중 |
| 자동 번역 | 음성 입력 직후 번역 시작 | 꺼짐 |
| 듣기 버튼 | 스피커 버튼을 표시할 위치: 입력 및 번역, 입력만, 번역만, 숨기기 | 입력 및 번역 |
| 인터페이스 언어 | 시스템 설정 따르기 또는 14개 언어 중 선택. 바로 적용 | 시스템 설정 따르기 |
| 다운로드한 모델 | 내려받은 번역 모델 목록. 미리 받거나 삭제 가능 | — |
| 앱 정보 | 앱 버전, 개인정보 보호, 라이선스, 소스 코드 링크 | — |

모든 변경은 즉시 저장됩니다.

## 번역 모델

ML Kit는 기기에서 번역하므로 영어를 제외한 모든 언어에는 약 30MB짜리 모델이 따로 필요합니다. 영어는 ML Kit에 내장되어 있어 따로 받지 않아도 됩니다. 앱은 Wi-Fi를 요구하지 않습니다. Wi-Fi나 휴대전화 핫스팟 어느 쪽으로도 모델을 내려받습니다.

모델은 처음 번역할 때 내려받거나 설정 → 다운로드한 모델에서 미리 받을 수 있습니다. 같은 화면에서 모델 하나 또는 내려받은 모델 전체를 삭제할 수 있으며, 다음에 그 언어로 번역할 때 모델을 다시 내려받습니다. 모델을 삭제해도 설정, 기록, 즐겨찾기는 그대로입니다.

## 개인정보 보호

- 번역은 시계에서 처리됩니다. 입력한 텍스트는 어떤 서버로도 전송되지 않습니다.
- 계정, 광고, 분석, 오류 보고 도구가 없습니다.
- 인터넷은 ML Kit 언어 모델을 내려받을 때만 사용합니다.
- 듣기는 시계의 시스템 TTS 엔진이 처리하며, 앱은 이를 위해 텍스트를 어디로도 보내지 않습니다.
- 음성 입력과 듣기는 시계의 시스템 음성 서비스를 사용합니다. 온라인/오프라인 동작 여부는 시계와 시스템 앱에 따라 다릅니다.

## 자주 묻는 질문

**휴대전화 없이 쓸 수 있나요?** 네. Wear Translator는 시계 단독 앱이며 동반 앱이 필요 없습니다.

**오프라인에서도 되나요?** 네, 필요한 언어 모델을 내려받았다면 됩니다. 음성 입력과 듣기는 시스템 서비스이므로 시계에 따라 연결이 필요할 수 있습니다.

**음성 입력이나 듣기를 쓸 수 없는 이유는 무엇인가요?** 둘 다 시계의 시스템 서비스를 사용합니다. 시계에 해당 언어의 음성 인식이나 TTS 엔진이 없으면 앱이 알기 쉬운 오류를 보여 줍니다. 마이크 버튼은 설정에서 숨길 수 있습니다.

**번역 내용이 어디로 전송되나요?** 아니요. 번역은 ML Kit를 통해 시계에서 실행되고 기록과 즐겨찾기는 로컬에 저장됩니다.

## 설치

최신 APK는 [GitHub Releases](../../releases)에서 내려받으세요. 릴리스 빌드는 R8로 최적화되어 시계에서 디버그 빌드보다 훨씬 빠릅니다.

### adb로 Wear OS 시계에 설치하기

1. 시계에서 **개발자 옵션 → ADB 디버깅 → 무선 디버깅**을 켭니다.
2. 컴퓨터와 시계를 한 번 연결(페어링)합니다:
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. 무선 디버깅에 표시된 IP와 **연결 포트**로 접속합니다:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. APK를 설치합니다:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

시계와 컴퓨터가 같은 Wi-Fi 네트워크(또는 휴대전화 핫스팟)에 있어야 합니다. Wear OS 3 이상이 필요합니다.

시계가 연결되지 않으면 [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md)를 보세요. 무선 디버깅 단계별 안내가 있습니다(러시아어).

## 소스에서 빌드하기

필요한 것: JDK 21과 `android-37.1` 플랫폼(compileSdk 37.1)이 포함된 Android SDK.

Windows(PowerShell):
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

디버그 APK는 `app/build/outputs/apk/debug/app-debug.apk`에 생성됩니다. 개발용이므로 실제 사용과 성능 측정에는 릴리스 빌드를 쓰세요(`./gradlew assembleRelease`, 릴리스 키나 임시 로컬 keystore로 서명). Compose 디버그 빌드는 시계에서 눈에 띄게 느립니다.

개발자 문서:
- [AGENTS.md](AGENTS.md): 프로젝트 규격, 아키텍처, 규칙, 테스트 체크리스트(러시아어).
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): Wear OS 시계를 Wi-Fi로 연결하는 방법(러시아어).
- [docs/RELEASING.md](docs/RELEASING.md): 서명 비밀값과 버전 배포(러시아어).

## 기술 스택

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3(`androidx.wear.compose:compose-navigation3`)
- Wear OS 타일 + ProtoLayout(`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate(기기 내 모델)와 ML Kit Language Identification(기기 내)
- DataStore Preferences: 선택한 언어, 설정, 최근 및 즐겨찾기 언어, 즐겨찾기 표시가 있는 번역 기록
- 음성 인식을 위한 시스템 `RecognizerIntent`
- 듣기를 위한 Android 시스템 `TextToSpeech`(클라우드 서비스 없음, 추가 권한 없음)
- 햅틱 피드백을 위한 Android `VibratorManager`/`Vibrator`(진폭 제어를 지원하면 사용)

## 디자인

UI는 네이티브 Wear OS Material 3 컴포넌트를 사용하며, 어둡고 대비가 높은 색상, 둥근 모서리, OpenCode 앱에서 영감을 받은 OpenCode 스타일의 단색 스위치로 꾸몄습니다(배경 `#0C0C0C`, 카드 `#161616`, 텍스트 `#FAFAFA`, 강조 `#6B8FFF`).

제목, 버튼, 레이블에는 공식 **OpenMono** 글꼴(OpenMono 1.001, Anomaly가 Iosevka를 바탕으로 제작, SIL Open Font License 1.1)을 사용합니다. 본문과 번역에는 시스템 sans-serif를 써서 모든 언어가 제대로 보이게 합니다. 글꼴 라이선스는 [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt)와 APK 안의 `assets/licenses/`에 들어 있습니다.

## 라이선스

MIT, [LICENSE](LICENSE) 참고.
