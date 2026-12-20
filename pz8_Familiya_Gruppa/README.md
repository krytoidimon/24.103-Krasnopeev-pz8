# ПЗ 8 — Взаимодействие с кодом Kotlin (Jetpack Compose)

Открыть: Android Studio → File → Open → папка проекта → дождаться Gradle Sync → Run.

## Переименование проекта (Задание 1.2)
Название по заданию: `pz8_[Фамилия]_[код группы]`, например `pz8_Ivanov_IS21`.
1. Переименуйте папку проекта.
2. В `settings.gradle.kts` измените `rootProject.name`.

## Что где
- Лого (Задание 1.3): `res/drawable/ic_launcher_*.xml`, `res/mipmap-anydpi/ic_launcher.xml`, подключено в `AndroidManifest.xml` (`android:icon`, `android:roundIcon`).
- Часы и дата (Задание 2): `ui/components/ClockAndDate.kt`, экран – `ui/MainScreen.kt`.
- Тема (Задание 3): цвета – `ui/theme/Color.kt`, шрифт Ubuntu – `ui/theme/Type.kt` + `res/font`, схемы – `ui/theme/Theme.kt`. Переключатель темы на главном экране.
