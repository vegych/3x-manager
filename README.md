# 3x manager

<div align="center">

[![Language: English](https://img.shields.io/badge/Language-English-blue.svg)](#english)
[![Language: Русский](https://img.shields.io/badge/Language-Русский-red.svg)](#russian)
[![Platform: Android](https://img.shields.io/badge/Platform-Android%207.0%2B%20(API%2024%2B)-green.svg)](https://developer.android.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose%20(M3)-purple.svg)](https://developer.android.com/jetpack/compose)

Android app for managing 3x-ui (Xray/V2Ray) panels, including panels that listen only on `127.0.0.1` and are reachable through SSH.

[English](#english) • [Русский](#russian)

</div>

---

<a name="english"></a>
## English

3x manager is an open-source Android client for 3x-ui (X-UI / Xray / V2Ray) panels. It is built for setups where the panel is bound to `127.0.0.1` on a remote server and not exposed to the internet: the app opens an SSH tunnel with local port forwarding, loads the panel in an embedded browser, signs in with the saved credentials, and closes the tunnel according to the selected policy.

### What it can do

**SSH tunnel**
- Connects with a password or a private key (OpenSSH RSA, ECDSA, ED25519, with or without a passphrase).
- Saves the server host key fingerprint on first connection and refuses to connect if the key changes later. The saved fingerprint can be reset in the server settings.
- Keeps the tunnel in a foreground service with a wake lock.
- Closes the tunnel when you leave the panel, when you exit the app, or only when you disconnect it manually.

**Web panel**
- Opens the panel in a built-in WebView and fills in the login form.
- Switches between desktop (1280px) and mobile layout.
- Keeps multiple servers in a tab drawer on the right and preserves each WebView's state while switching.
- Hides sponsor banners and overlays in the 3x-ui web interface.
- Masks server IP addresses in the app bar with one tap.

**Billing**
- Tracks the next payment date for each server: a fixed day of the month or an interval in days.
- Shows the remaining days on the server card.
- Sends payment reminders through WorkManager even when the app is closed. The reminder days are configurable.
- Checks balances through Timeweb Cloud, Selectel and Beget APIs, with a per-server refresh interval.
- Marks the state with color: normal, 3 days or fewer, overdue.

**Backups**
- Exports and imports server configurations as JSON.
- Saves encrypted backups to WebDAV (Yandex Disk, Nextcloud, ownCloud or your own server) and can upload one automatically once a day, keeping the last two copies.
- Protects backups with a passphrase (PBKDF2 + AES-GCM). Passwords, SSH keys, passphrases and API keys are encrypted in the local database with a key from Android Keystore.

**Interface and updates**
- Russian, English, Spanish, French, German and Simplified Chinese, plus a system language option.
- Dark, light and system themes.
- Two-pane layout on tablets and in landscape orientation.
- Undo for payment extension and server deletion.
- Checks GitHub Releases and installs APK updates in the app. It also shows when the 3x-ui panel itself has a newer version.

### Tech stack
- Kotlin, Jetpack Compose, Material 3
- MVVM, Coroutines, StateFlow
- Room (SQLite) with KSP, WorkManager
- JSch for SSH
- Android WebView, OkHttp
- BouncyCastle for backup encryption

### Building from source

Requires Android Studio Ladybug/Meerkat or newer, JDK 17 or 21, and Android SDK 36 (minSdk 24, Android 7.0+).

```bash
git clone https://github.com/vegych/3x-ui-manager.git
cd 3x-ui-manager

# Build release APK
./gradlew assembleRelease

# Run unit tests
./gradlew testDebugUnitTest
```

The release APK is written to `app/build/outputs/apk/release/app-release.apk`.

Release builds use `debug.keystore` from the repository root, or the keystore at `KEYSTORE_PATH` when that variable is set.

---

<a name="russian"></a>
## Русский

**3x manager** — открытый Android-клиент для панелей 3x-ui (X-UI / Xray / V2Ray). Он рассчитан на серверы, где панель слушает только `127.0.0.1` и закрыта от интернета: приложение поднимает SSH-туннель с пробросом порта, открывает панель во встроенном браузере, входит по сохранённым данным и закрывает туннель по выбранному правилу.

### Что умеет

**SSH-туннель**
- Подключение по паролю или приватному ключу (OpenSSH RSA, ECDSA, ED25519, с passphrase или без).
- При первом подключении запоминается отпечаток SSH-ключа сервера. Если ключ сменится, соединение не откроется; отпечаток можно сбросить в настройках сервера.
- Туннель работает в foreground-сервисе с wake lock.
- Правило закрытия выбирается в настройках: при выходе из панели, при выходе из приложения или только вручную.

**Веб-панель**
- Открывается во встроенном WebView, логин и пароль подставляются в форму входа.
- Переключатель между режимом ПК (1280px) и мобильным.
- Несколько серверов можно держать открытыми в боковой шторке справа; состояние каждого WebView сохраняется при переключении.
- Баннеры спонсоров и затемняющие окна в веб-интерфейсе 3x-ui скрываются автоматически.
- IP-адреса серверов скрываются в шапке одним нажатием.

**Оплата**
- Для каждого сервера задаётся дата следующей оплаты: фиксированное число месяца или интервал в днях.
- На карточке сервера видны оставшиеся дни.
- Напоминания приходят через WorkManager, даже когда приложение закрыто; за сколько дней напоминать, выбирается в настройках.
- Баланс проверяется через API Timeweb Cloud, Selectel и Beget; интервал обновления задаётся для каждого сервера.
- Статус выделяется цветом: норма, осталось 3 дня или меньше, просрочка.

**Бэкапы**
- Экспорт и импорт настроек серверов в JSON.
- Шифрованные бэкапы на WebDAV (Яндекс Диск, Nextcloud, ownCloud или свой сервер). Автобэкап можно включить: он делается раз в сутки, хранятся две последние копии.
- Бэкап шифруется парольной фразой (PBKDF2 + AES-GCM). Пароли, SSH-ключи, passphrase и API-ключи хранятся в локальной базе в зашифрованном виде; ключ шифрования — в Android Keystore.

**Интерфейс и обновления**
- Русский, английский, испанский, французский, немецкий и упрощённый китайский языки; можно выбрать системный.
- Тёмная, светлая и системная темы.
- На планшетах и в ландшафте список серверов и панель открываются рядом.
- Продление оплаты и удаление сервера можно отменить.
- Приложение проверяет GitHub Releases и устанавливает APK-обновления само. Если у панели 3x-ui вышла новая версия, это тоже видно в приложении.

### Стек
- Kotlin, Jetpack Compose, Material 3
- MVVM, Coroutines, StateFlow
- Room (SQLite) с KSP, WorkManager
- JSch для SSH
- Android WebView, OkHttp
- BouncyCastle для шифрования бэкапов

### Сборка

Нужны Android Studio Ladybug/Meerkat или новее, JDK 17 или 21 и Android SDK 36 (minSdk 24, Android 7.0+).

```bash
git clone https://github.com/vegych/3x-ui-manager.git
cd 3x-ui-manager

# Сборка release APK
./gradlew assembleRelease

# Запуск unit-тестов
./gradlew testDebugUnitTest
```

Release-APK появится в `app/build/outputs/apk/release/app-release.apk`.

Для подписи release используется `debug.keystore` из корня проекта или keystore по пути из переменной `KEYSTORE_PATH`.

---

## Лицензия

MIT. См. [LICENSE](LICENSE).
