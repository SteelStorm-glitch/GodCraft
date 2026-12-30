# GodCraft

Мод для Minecraft Java Edition про ИИ-бога внутри игрового мира.
**Этап 00** проверяет загрузку мода. В нём есть общая точка входа и два
smoke-теста. Для запуска не нужны модель, ключ API или микрофон.
Диалог, голос и игровые способности запланированы на следующие этапы.

## Совместимость

| Компонент | Версия |
| --- | --- |
| Minecraft Java Edition | 1.21.1 |
| NeoForge | 21.1.269 |
| JDK | 21, 64-bit |
| ModDevGradle | 2.0.152 |
| Gradle Wrapper | 9.2.1 |

Версии взяты из [официального MDK для 1.21.1](https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle).
Minecraft и NeoForge ограничены точными версиями в метаданных мода.
Контрольная сумма дистрибутива закреплена в `gradle/wrapper/gradle-wrapper.properties`.
Для сверки Wrapper см. [контрольные суммы Gradle](https://gradle.org/release-checksums/).

## Сборка и тесты

Укажите JDK 21 в `JAVA_HOME`. Выполняйте команды из корня checkout.
Глобальная установка Gradle не требуется. При первом запуске нужны интернет,
место для зависимостей и время на подготовку Minecraft.
Для отдельного кеша в checkout можно задать
`$env:GRADLE_USER_HOME = Join-Path $PWD '.gradle-user-home'` в PowerShell
или `export GRADLE_USER_HOME="$PWD/.gradle-user-home"` в POSIX shell.

| Действие | Windows PowerShell | Linux / macOS |
| --- | --- | --- |
| Сверить JVM и Gradle | `.\gradlew.bat --version` | `./gradlew --version` |
| Собрать JAR и прогнать тесты | `.\gradlew.bat clean build` | `./gradlew clean build` |
| Повторить тесты | `.\gradlew.bat test --rerun` | `./gradlew test --rerun` |
| Запустить клиент | `.\gradlew.bat runClient` | `./gradlew runClient` |
| Запустить сервер разработки | `.\gradlew.bat runServer` | `./gradlew runServer` |

Результат — `build/libs/godcraft-0.0.1.jar`, отчёт — `build/reports/tests/test/index.html`.
Тесты проверяют аннотацию и создание точки входа, наличие класса и метаданные
в JAR. Для ручной установки положите только этот JAR в `mods/` отдельного
профиля с указанными версиями Minecraft и NeoForge.

## Проверка в игре

1. Запустите `runClient`. Дождитесь меню, откройте Mods и найдите GodCraft
   версии 0.0.1. В `run/client/logs/latest.log` ожидается `GodCraft initialized`.
   Закройте игру штатно.
2. Запустите `runServer`. Проверьте `GodCraft initialized` и `Done` в
   `run/server/logs/latest.log`. Введите `stop` в консоли сервера.
   Для автоматической проверки в PowerShell можно передать команду сразу
   через `'stop' | .\gradlew.bat --console=plain runServer`.

Новый сервер разработки создаётся с `server-ip=127.0.0.1`. Задача подготовки
не перезаписывает существующий `run/server/server.properties`. Проверяйте привязку
перед повторным запуском, поскольку в среде разработки аутентификация может быть
отключена. Не открывайте этот сервер для внешних подключений. В режиме разработки
проверка EULA может не появиться. Если сервер останавливается на EULA, решение
о принятии условий остаётся за владельцем.

См. [руководство NeoForge](https://docs.neoforged.net/docs/1.21.1/gettingstarted/).
Каталоги запуска, кеши, логи, модели и секреты не включаются в репозиторий.

## Документы

- [Замысел](DESIGN.md) · [Архитектура](ARCHITECTURE.md) · [Контракты](CONTRACTS.md)
- [Этапы](ROADMAP.md) · [Задачи и приёмка](TASKS.md) · [Правила работы](AGENTS.md)
- [Результаты проверок](PROGRESS.md) · [Передача интегратору](HANDOFF.md)
