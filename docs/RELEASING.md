# Выпуск релиза Wear Translator

Релиз собирается автоматически на GitHub Actions при пуше тега вида `v0.1.0`.

## 1. Ключ подписи (уже создан)

Постоянный ключ подписи создан и хранится **вне репозитория**:

```
C:\Users\User\wear-translator-release-keystore\
  wear-translator-release.jks   — сам ключ (не коммитить!)
  keystore-base64.txt           — ключ в base64 для секрета GitHub
  secrets.txt                   — готовые значения четырёх секретов
  README.txt                    — краткая памятка
```

Алиас ключа: `wear-translator`.

**Обязательно сделай резервную копию этой папки** (менеджер паролей / флешка / облако).
Без ключа и паролей новые версии не установятся поверх старых. Никогда не коммить `.jks`
и не пересылай `secrets.txt` в открытые чаты.

## 2. Добавить секреты в GitHub

1. Открой на GitHub: **Settings → Secrets and variables → Actions → New repository secret**
   (`https://github.com/LeistDev/wear-translator/settings/secrets/actions`).
2. Открой файл `secrets.txt` и создай четыре секрета с такими именами:

| Имя секрета | Откуда взять значение |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | строка после `ANDROID_KEYSTORE_BASE64=` в `secrets.txt` |
| `ANDROID_KEYSTORE_PASSWORD` | строка после `ANDROID_KEYSTORE_PASSWORD=` |
| `ANDROID_KEY_ALIAS` | `wear-translator` |
| `ANDROID_KEY_PASSWORD` | строка после `ANDROID_KEY_PASSWORD=` |

3. Если репозиторий приватный, проверь, что Actions включены:
   **Settings → Actions → General → Allow all actions and reusable workflows**.

Workflow `Release` сам устанавливает Android SDK 37.1 (`android-actions/setup-android` +
`sdkmanager`), собирает и подписывает release APK, прикрепляет его к GitHub Release.

## 3. Выпустить версию

1. Подними `versionCode` (на 1 больше) и `versionName` в `app/build.gradle.kts`.
2. Закоммить изменения: `chore: release v0.1.0`.
3. Поставь тег и отправь всё на GitHub:

```powershell
git tag v0.1.0
git push
git push origin v0.1.0
```

После этого открой вкладку **Actions** на GitHub и убедись, что workflow `Release` прошёл
успешно; APK `wear-translator-v0.1.0.apk` появится в разделе **Releases**.

## Локальная сборка подписанного релиза

```powershell
$dir = "$env:USERPROFILE\wear-translator-release-keystore"
$sec = @{}
Get-Content "$dir\secrets.txt" | ForEach-Object {
    $i = $_.IndexOf('=')
    if ($i -gt 0) { $sec[$_.Substring(0, $i)] = $_.Substring($i + 1) }
}
$env:ANDROID_KEYSTORE_PATH = "$dir\wear-translator-release.jks"
$env:ANDROID_KEYSTORE_PASSWORD = $sec['ANDROID_KEYSTORE_PASSWORD']
$env:ANDROID_KEY_ALIAS = $sec['ANDROID_KEY_ALIAS']
$env:ANDROID_KEY_PASSWORD = $sec['ANDROID_KEY_PASSWORD']
.\gradlew.bat assembleRelease
```

APK появится в `app\build\outputs\apk\release\app-release.apk`.

## Проверка подписи APK

```powershell
& "$env:ANDROID_HOME\build-tools\37.0.0\apksigner.bat" verify --print-certs `
  "app\build\outputs\apk\release\app-release.apk"
```

Отпечаток сертификата должен совпадать с ключом `wear-translator-release.jks`.
