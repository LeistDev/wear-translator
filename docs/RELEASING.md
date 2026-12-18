# Выпуск релиза Wear Translator

Релиз собирается автоматически на GitHub Actions при пуше тега вида `v0.1.0`.

## 1. Один раз создать ключ подписи

Ключ подписи — это электронная печать приложения. Без одинакового ключа новые версии
не установятся поверх старых. Ключ и пароли **нельзя** коммитить в репозиторий и
нельзя терять.

В PowerShell из корня проекта (JDK 21 уже установлен):

```powershell
keytool -genkeypair -v `
  -keystore wear-translator-release.jks `
  -alias wear-translator `
  -keyalg RSA -keysize 2048 -validity 10000 `
  -storepass "ПРИДУМАЙ_ПАРОЛЬ_ХРАНИЛИЩА" `
  -keypass "ПРИДУМАЙ_ПАРОЛЬ_КЛЮЧА"
```

Файл `wear-translator-release.jks` уже добавлен в `.gitignore`. Сохрани его копию
и пароли в надёжном месте (например, в менеджере паролей).

Получить base64 для секрета GitHub:

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("wear-translator-release.jks")) | Set-Clipboard
```

(или вывести в файл: `... > keystore.b64`, затем скопировать содержимое файла).

## 2. Добавить секреты в GitHub

Открой на GitHub: **Settings → Secrets and variables → Actions → New repository secret**.
Создай четыре секрета:

| Имя секрета | Значение |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | содержимое base64 из шага 1 |
| `ANDROID_KEYSTORE_PASSWORD` | пароль хранилища |
| `ANDROID_KEY_ALIAS` | алиас ключа (`wear-translator`) |
| `ANDROID_KEY_PASSWORD` | пароль ключа |

## 3. Выпустить версию

1. Подними `versionCode` (на 1 больше) и `versionName` в `app/build.gradle.kts`.
2. Закоммить изменения: `chore: release v0.1.0`.
3. Поставь тег и отправь всё на GitHub:

```powershell
git tag v0.1.0
git push
git push origin v0.1.0
```

Workflow `Release` соберёт тесты, подпишет релизный APK и прикрепит файл
`wear-translator-v0.1.0.apk` к GitHub Release.

## Локальная сборка релиза (по желанию)

Можно собирать подписанный релиз и на своём компьютере:

```powershell
$env:ANDROID_KEYSTORE_PATH = "C:\путь\wear-translator-release.jks"
$env:ANDROID_KEYSTORE_PASSWORD = "..."
$env:ANDROID_KEY_ALIAS = "wear-translator"
$env:ANDROID_KEY_PASSWORD = "..."
.\gradlew.bat assembleRelease
```

APK появится в `app\build\outputs\apk\release\app-release.apk`.
