package com.example.data.updater

import androidx.compose.ui.graphics.Color

enum class ReleaseType(val label: String, val badgeColor: Color) {
    MAJOR_FEATURE("Крупное обновление", Color(0xFF00E5FF)),
    IMPROVEMENT("Улучшения", Color(0xFF00E676)),
    BUG_FIX("Исправление ошибок", Color(0xFFFFB300))
}

data class ChangelogCategory(
    val title: String,
    val items: List<String>
)

data class ChangelogEntry(
    val version: String,
    val date: String,
    val releaseType: ReleaseType,
    val summary: String,
    val categories: List<ChangelogCategory>
)

object AppChangelog {
    val history = listOf(
        ChangelogEntry(
            version = "v1.2.14",
            date = "Декабрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Автовход работает на старых версиях панели 3x-ui",
            categories = listOf(
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "Кнопка входа на старых версиях панели 3x-ui определяется автоматически",
                        "Поля настроек панели автозаполнение не затрагивает"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.13",
            date = "Декабрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Автозаполнение больше не трогает поля в настройках панели 3x-ui",
            categories = listOf(
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "Логин и пароль подставляются только в форму входа, поля настроек панели (Telegram ID, токен бота и другие) остаются нетронутыми",
                        "Кнопка входа нажимается только внутри формы входа"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.12",
            date = "Декабрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Исправлена верхняя панель при активном туннеле и доступных обновлениях",
            categories = listOf(
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "На экране списка серверов статусы туннеля и обновлений вынесены в отдельную строку под заголовком",
                        "Название приложения больше не сжимается и не переносится на несколько строк"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.10",
            date = "Декабрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Удалён неиспользуемый код и лишние зависимости",
            categories = listOf(
                ChangelogCategory(
                    title = "Чистка кода",
                    items = listOf(
                        "Удалены экраны LAN-инструментов, проброса портов и старый дашборд: в приложении они не открывались",
                        "Убраны фоновые запросы статуса и инбаундов, результаты которых нигде не показывались, и демо-данные, которые подставлялись при ошибке",
                        "Удалены 43 неиспользуемые строки интерфейса из шести языков",
                        "Из сборки убраны Firebase, Play Services Auth, Navigation, Retrofit, Moshi и ZXing",
                        "Удалены служебные файлы, неиспользуемые параметры и импорты",
                        "APK уменьшился с 20,5 до 15,6 МБ"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.9",
            date = "Декабрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Добавлены испанский, французский, немецкий и китайский языки",
            categories = listOf(
                ChangelogCategory(
                    title = "Языки",
                    items = listOf(
                        "В приложении появились испанский, французский, немецкий и упрощённый китайский языки",
                        "Список языков в настройках переносится по строкам, поэтому помещаются все шесть",
                        "Даты оплаты, подписи и уведомления о продлении переводятся на выбранный язык",
                        "При системном языке приложение выбирает русский, английский, испанский, французский, немецкий или китайский в зависимости от языка устройства"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.8",
            date = "Декабрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Проверка SSH-ключа сервера, шифрование секретов и бэкапов, автобэкап на WebDAV и двухпанельный режим",
            categories = listOf(
                ChangelogCategory(
                    title = "Безопасность",
                    items = listOf(
                        "При первом подключении приложение запоминает отпечаток SSH-ключа сервера. Если ключ на сервере сменится, соединение не откроется без сброса отпечатка",
                        "В настройках сервера виден отпечаток ключа, его можно сбросить",
                        "Пароли панели и SSH, приватные ключи, passphrase и API-ключи хранятся в базе в зашифрованном виде; ключ шифрования лежит в Android Keystore",
                        "Пароль WebDAV тоже хранится зашифрованным"
                    )
                ),
                ChangelogCategory(
                    title = "Бэкапы",
                    items = listOf(
                        "JSON-бэкап шифруется парольной фразой (PBKDF2 + AES-GCM)",
                        "Автобэкап на WebDAV делается раз в сутки; хранятся две последние копии",
                        "Перед восстановлением бэкапа приложение просит подтверждение"
                    )
                ),
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "В планшетной и ландшафтной раскладке список серверов и панель показываются рядом",
                        "Продление оплаты и удаление сервера можно отменить",
                        "Локализованы календарь, сброс даты и кнопки закрытия; мелкие кнопки увеличены"
                    )
                ),
                ChangelogCategory(
                    title = "Надёжность и CI",
                    items = listOf(
                        "Даты оплаты считаются через java.time, поэтому корректны при переходе на летнее время и в месяцах с 30 и 31 днём",
                        "Вкладки WebView ограничены LRU-кэшем и выгружаются при нехватке памяти",
                        "Релизы публикуются только по тегу v*; тег сверяется с versionName",
                        "В CI добавлены unit-тесты, actions обновлены"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.7",
            date = "Декабрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "SSH-туннель не обрывается при сворачивании приложения; исправлены контраст и размер кнопок",
            categories = listOf(
                ChangelogCategory(
                    title = "Стабильность SSH-туннеля",
                    items = listOf(
                        "Пока открыт хотя бы один туннель, сервис остаётся foreground-сервисом, и Android не останавливает его после сворачивания приложения",
                        "Уведомление обновляется на месте, а не удаляется и создаётся заново; в нём есть кнопка «Отключить». На Android 14+ используется тип specialUse, чтобы обойти ограничение dataSync",
                        "Добавлен wake lock: SSH-сессия стабильнее при выключенном экране и в Doze",
                        "При выходе из приложения закрываются все туннели, а не только выбранный"
                    )
                ),
                ChangelogCategory(
                    title = "Фоновые напоминания об оплате",
                    items = listOf(
                        "WorkManager раз в 12 часов проверяет сроки оплаты, поэтому уведомления приходят, даже когда приложение закрыто",
                        "Балансы на Timeweb, Selectel и Beget обновляются в фоне с заданным интервалом",
                        "Повторные уведомления за один и тот же порог в течение дня не приходят"
                    )
                ),
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "Контраст статусных бейджей в светлой теме поднят до 4.5:1",
                        "Кнопки редактирования, удаления и закрытия увеличены до 48dp",
                        "Высота списка настроек подстраивается под экран; «Close» переведён, текст политики закрытия уточнён",
                        "Бейдж «Туннель активен» перенесён во вторую строку карточки, чтобы длинные имена серверов не обрезались",
                        "Шторка вкладок учитывает вырезы экрана и ландшафт (safeDrawingPadding)",
                        "Бейдж «Активна» убран: открытая вкладка и так текущая. У серверов с пробросом показывается «Туннель активен», у остальных — только название",
                        "Карточки серверов стали компактнее: отступы и кнопки действий уменьшены до размера версии 1.2.5"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.6",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "В интерфейсе пояснили, зачем нужен API-токен и когда нужны логин с паролем",
            categories = listOf(
                ChangelogCategory(
                    title = "Авторизация 3x-ui",
                    items = listOf(
                        "API-токен панели работает только с REST API: статус, виджеты, инбаунды, сброс трафика",
                        "Чтобы открыть веб-интерфейс панели в браузере, нужны логин и пароль от аккаунта 3x-ui",
                        "В карточке сервера появились подсказки, а в веб-панели — предупреждение, если логин не заполнен"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.5",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Доработан вход по API-ключу, в том числе через SSH-туннель, и упрощён релизный пайплайн",
            categories = listOf(
                ChangelogCategory(
                    title = "API-ключ и WebView",
                    items = listOf(
                        "Вход по API-ключу работает и для прямых адресов, и для SSH-туннелей",
                        "API-ключ передаётся в fetch/XHR-запросы WebView, чтобы его видела SPA-панель",
                        "Приложение проверяет стандартные пути API 3x-ui, а если сервер отклоняет API-ключ, входит по логину и паролю и использует cookie"
                    )
                ),
                ChangelogCategory(
                    title = "CI/CD и сборка",
                    items = listOf(
                        "Из GitHub Actions убрана лишняя выгрузка папки artifacts",
                        "В .gitignore добавлены временные файлы"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.4",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Поиск путей API 3x-ui и вход по API-ключу с запасным вариантом через cookie",
            categories = listOf(
                ChangelogCategory(
                    title = "Совместимость API",
                    items = listOf(
                        "Приложение перебирает пути API панели: xui/API, panel/api, api",
                        "Если запрос с API-ключом отклонён, приложение автоматически входит по логину и паролю через cookie",
                        "В релиз не попадают временные файлы артефактов"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.3",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Перехват fetch/XHR для API-ключа и совместимость с 3x-ui 3.3.0+",
            categories = listOf(
                ChangelogCategory(
                    title = "Перехват и подстановка API-ключа",
                    items = listOf(
                        "Приложение перехватывает window.fetch и XMLHttpRequest и добавляет X-Api-Key, x-api-key, Bearer или token к запросам Vue/Axios",
                        "Токены и cookie x-api-key, token, session и 3x-ui подставляются при первой загрузке",
                        "Исправлены фоновые запросы к панелям с разным регистром заголовков"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.2",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Исправлен автоматический вход в веб-панель, когда указаны и API-ключ, и пароль",
            categories = listOf(
                ChangelogCategory(
                    title = "Вход в веб-панель",
                    items = listOf(
                        "Форма входа больше не зависает, если указан API-ключ",
                        "API-ключ передаётся в заголовки и cookie для запросов, а логин и пароль заполняют форму входа",
                        "После входа сразу открывается дашборд 3x-ui, нажимать «Войти» не нужно"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.1",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "API-ключ получил приоритет при входе в WebView; лишние уведомления убраны",
            categories = listOf(
                ChangelogCategory(
                    title = "Вход по API-ключу",
                    items = listOf(
                        "Исправлен вход в веб-панель при подключении через SSH-туннель: API-ключ теперь используется раньше логина и пароля",
                        "При загрузке страниц WebView передаёт заголовки x-api-key и Bearer token",
                        "Токены подставляются в localStorage и document.cookie при открытии панели"
                    )
                ),
                ChangelogCategory(
                    title = "Фоновые службы и уведомления",
                    items = listOf(
                        "Убрано статусное уведомление при открытии панелей и пробросе портов"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.2.0",
            date = "Октябрь 2026",
            releaseType = ReleaseType.MAJOR_FEATURE,
            summary = "Поддержка API-ключа 3x-ui 3.3.0+, автозакрытие рекламы и чистка уведомлений",
            categories = listOf(
                ChangelogCategory(
                    title = "API-ключ панели 3x-ui",
                    items = listOf(
                        "В карточке сервера можно указать API-ключ (для 3x-ui 3.3.0+)",
                        "При входе в панель API-ключ используется раньше логина и пароля",
                        "API-ключ сохраняется в резервных копиях"
                    )
                ),
                ChangelogCategory(
                    title = "Настройки и работа в фоне",
                    items = listOf(
                        "В общих настройках появился переключатель автозакрытия рекламы",
                        "Уведомление фоновой службы проброса портов отключается и очищается автоматически",
                        "Исправлена ошибка React removeChild в панели"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.21",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Поддержка API-ключа панели 3x-ui 3.3.0+",
            categories = listOf(
                ChangelogCategory(
                    title = "API-ключ панели 3x-ui",
                    items = listOf(
                        "При добавлении и редактировании сервера появилось поле «API-ключ панели 3x-ui»",
                        "Вход по API-ключу через заголовок x-api-key или Bearer token используется раньше логина и пароля",
                        "API-ключ сохраняется в бэкапах и выгружается вместе с ними"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.20",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Уведомления в строке состояния для туннелей и загрузки обновлений убраны",
            categories = listOf(
                ChangelogCategory(
                    title = "Строка состояния",
                    items = listOf(
                        "Обновления загружаются через системный менеджер без иконки и уведомления в шторке (VISIBILITY_HIDDEN)",
                        "Фоновая служба SSH-туннеля переведена на минимальный приоритет (IMPORTANCE_MIN) и не показывает значок в строке состояния"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.19",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Уведомления об оплате теперь выключены по умолчанию",
            categories = listOf(
                ChangelogCategory(
                    title = "Уведомления об оплате",
                    items = listOf(
                        "Отправка уведомлений об оплате отключена по умолчанию",
                        "Напоминания включаются вручную в настройках"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.18",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "В общих настройках появился переключатель автозакрытия рекламы",
            categories = listOf(
                ChangelogCategory(
                    title = "Настройки рекламы в панели",
                    items = listOf(
                        "В разделе «Настройки» → «Общие» добавлен переключатель «Автозакрытие рекламы в панели»",
                        "Автозакрытие баннеров спонсоров можно включить или выключить в любой момент"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.17",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Реклама спонсоров в панели скрывается и закрывается сразу при загрузке",
            categories = listOf(
                ChangelogCategory(
                    title = "Подавление рекламы",
                    items = listOf(
                        "CSS-правила подавления баннеров применяются уже при 15% загрузки страницы, поэтому баннер обычно не успевает появиться",
                        "Новые элементы перехватываются через MutationObserver",
                        "Приложение нажимает на кнопку закрытия модальных окон, чтобы сохранить статус в панели, и убирает затемняющие маски"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.16",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Приложение научилось скрывать и закрывать рекламные баннеры спонсоров в панели 3x-ui",
            categories = listOf(
                ChangelogCategory(
                    title = "Автозакрытие рекламы спонсоров",
                    items = listOf(
                        "Баннеры спонсоров (Nexora Panel, SANAEI и др.) в веб-интерфейсе 3x-ui закрываются автоматически",
                        "MutationObserver закрывает баннеры сразу после их динамической загрузки"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.15",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Вернули кнопку «+1 мес», IP-адреса снова показываются полностью",
            categories = listOf(
                ChangelogCategory(
                    title = "Кнопка «+1 мес»",
                    items = listOf(
                        "На карточки серверов и в окно редактирования вернулась кнопка быстрого продления (+1 мес / +30 дн.)"
                    )
                ),
                ChangelogCategory(
                    title = "Карточки серверов",
                    items = listOf(
                        "IP-адреса и логины показываются целиком, без многоточия",
                        "Заголовок и строка с IP-адресом теперь на разных строках"
                    )
                ),
                ChangelogCategory(
                    title = "Настройки",
                    items = listOf(
                        "Удалён дублирующий глобальный переключатель API в общих настройках; автообновление API настраивается у каждого сервера"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.14",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Автообновление API настраивается для каждого сервера, дату можно выбрать в календаре",
            categories = listOf(
                ChangelogCategory(
                    title = "Автообновление API",
                    items = listOf(
                        "Интервал обновления баланса (от 2 часов) настраивается отдельно для Timeweb Cloud, Selectel и Beget",
                        "Есть пресеты 2, 3, 4, 6, 12 и 24 часа и ручной ввод интервала"
                    )
                ),
                ChangelogCategory(
                    title = "Выбор даты",
                    items = listOf(
                        "Для фиксированного дня месяца и цикла дату выбирают в календаре",
                        "Убрана дублирующая кнопка «Продлить» (+1 мес)"
                    )
                ),
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "Кнопки и переключатели получили контрастные подписи 12sp без переносов",
                        "Бейдж с остатком дней перенесён вправо, рядом с кнопкой редактирования"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.2",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Несколько фоновых туннелей, быстрое открытие серверов и маскировка IP",
            categories = listOf(
                ChangelogCategory(
                    title = "Несколько фоновых туннелей",
                    items = listOf(
                        "Можно держать несколько SSH-туннелей одновременно",
                        "Возврат к списку серверов и переключение вкладок не разрывают активные SSH-сессии",
                        "Повторное открытие панели не ждёт нового SSH-подключения"
                    )
                ),
                ChangelogCategory(
                    title = "Ошибки и оптимизация",
                    items = listOf(
                        "Исправлена ERR_CONNECTION_REFUSED: страница загружается автоматически, когда порт готов",
                        "Состояние SSH-подключения показывается отдельным индикатором"
                    )
                ),
                ChangelogCategory(
                    title = "Карточки серверов",
                    items = listOf(
                        "Панель открывается одним нажатием на карточку; кнопка «Открыть» убрана",
                        "На карточке показывается только маскируемый IP или root@IP, полная ссылка на панель скрыта",
                        "Зелёный бейдж «Туннель включен» появляется только при активном подключении"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.1",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Синхронизация вкладок и туннелей, прозрачная строка состояния и исправления вылетов",
            categories = listOf(
                ChangelogCategory(
                    title = "Ошибки и стабильность",
                    items = listOf(
                        "При закрытии SSH-туннеля закрывается вкладка сервера, а при закрытии вкладки отключается туннель",
                        "Исправлен вылет при старте: изменён порядок инициализации переменных ViewModel",
                        "Строка состояния стала прозрачной, навигация Edge-to-Edge, значки меняют яркость",
                        "Удалены дублирующие кнопки отключения проброса портов"
                    )
                ),
                ChangelogCategory(
                    title = "Версия 3x-ui",
                    items = listOf(
                        "Приложение опрашивает установленную версию 3x-ui и показывает бейдж доступного обновления панели слева от версии приложения",
                        "Окно обновления панели стало короче, терминальные команды убраны"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.1.0",
            date = "Октябрь 2026",
            releaseType = ReleaseType.MAJOR_FEATURE,
            summary = "Боковая панель вкладок, автообновления с GitHub и история изменений",
            categories = listOf(
                ChangelogCategory(
                    title = "Новые возможности",
                    items = listOf(
                        "Справа появилась панель открытых серверов: переключаться между панелями можно без потери сессии",
                        "В боковом меню есть кнопка закрытия всех вкладок",
                        "Приложение автоматически и без уведомлений проверяет релизы на GitHub; кнопка версии находится в шапке",
                        "Встроенный загрузчик показывает прогресс и устанавливает APK"
                    )
                ),
                ChangelogCategory(
                    title = "Интерфейс",
                    items = listOf(
                        "Кнопка новой версии — слева от переключателя скрытия IP",
                        "Кнопка остановки туннеля — в верхней панели",
                        "В правом верхнем углу окна настроек — крестик закрытия",
                        "Списки изменений разбиты по категориям"
                    )
                ),
                ChangelogCategory(
                    title = "Исправления",
                    items = listOf(
                        "Исправлена установка APK на Android 8.0–15+: приложение запрашивает разрешение на установку из неизвестных источников",
                        "Версии GitHub распознаются точнее: файл больше не скачивается под именем «update»",
                        "Убраны всплывающие Snackbar при переключении опций"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.0.22",
            date = "Октябрь 2026",
            releaseType = ReleaseType.BUG_FIX,
            summary = "Исправления стабильности соединений и интерфейса",
            categories = listOf(
                ChangelogCategory(
                    title = "Исправления ошибок",
                    items = listOf(
                        "SSH-туннели закрываются по выбранной политике",
                        "При кратковременном разрыве сети приложение переподключается автоматически",
                        "Карточки корректно отображаются при разном масштабе шрифта"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.0.1",
            date = "Октябрь 2026",
            releaseType = ReleaseType.IMPROVEMENT,
            summary = "Бэкапы WebDAV, сортировка серверов и маскировка IP",
            categories = listOf(
                ChangelogCategory(
                    title = "Новое",
                    items = listOf(
                        "Бэкап и синхронизация конфигураций через WebDAV (Яндекс Диск, Nextcloud)",
                        "Экспорт и импорт резервных копий в JSON-файлы"
                    )
                ),
                ChangelogCategory(
                    title = "Улучшения",
                    items = listOf(
                        "Сортировка серверов по частоте использования, алфавиту и дате",
                        "Режим скрытия IP-адресов и портов",
                        "Полупрозрачные подсказки в полях ввода SSH и портов"
                    )
                )
            )
        ),
        ChangelogEntry(
            version = "v1.0.0",
            date = "Октябрь 2026",
            releaseType = ReleaseType.MAJOR_FEATURE,
            summary = "Первый релиз 3x manager для Android",
            categories = listOf(
                ChangelogCategory(
                    title = "Основные возможности",
                    items = listOf(
                        "SSH-туннель к веб-панелям 3x-ui, закрытым от внешней сети",
                        "Вход по SSH-ключам (в том числе с passphrase) и паролям",
                        "Встроенный браузер с режимами ПК и смартфона",
                        "Автоматический вход в панель управления"
                    )
                )
            )
        )
    )
}
