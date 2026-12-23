# 2.2. UI Automator

[![Android CI](https://github.com/kiryasafonov90-code/mqa-2-2-uiautomator/actions/workflows/android.yml/badge.svg)](https://github.com/kiryasafonov90-code/mqa-2-2-uiautomator/actions/workflows/android.yml)

[Тесты приложения](app/src/androidTest/kotlin/ru/netology/testing/uiautomator/ChangeTextTest.kt) на основе [проекта Нетологии](https://gitverse.ru/netology/mqa-homeworks/content/mqa-video/2.2%20UI%20Automator/2.2.md).

| Тест | Ожидаемый результат |
| --- | --- |
| testChangeText | После нажатия кнопки изменения текста отображается Netology. |
| testBlankInputKeepsText | Пустая строка и три пробела оставляют исходный текст без изменений. |
| testTextInNewActivity | На втором экране появляется TextView с введённым текстом Netology. |

## Запуск

Откройте проект в Android Studio с JDK 17 и Android SDK 34. Запустите эмулятор и выполните в PowerShell из корня проекта команду `.\gradlew.bat connectedCheck`.

GitHub Actions собирает проект и запускает тесты на эмуляторе Android 10 (API 29). Отчёты доступны в разделе Artifacts завершённого запуска.
