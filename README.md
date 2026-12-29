# CalcLogger — Инженерный расчетный модуль (Android / Kotlin)

Мобильный модуль для оперативных инженерных расчетов и ведения локального журнала замеров. Проект спроектирован по принципу **Top-Down (от архитектуры к деталям)** и собирается в изолированной песочнице **Docker** внутри **WSL2** без использования тяжелых GUI IDE.

## 🏗 Архитектура (Separation of Concerns)
* **Build Layer (`Gradle Kotlin DSL`)** — декларативная конфигурация сборки под Android SDK 34 (JDK 17).
* **Domain Layer (`MeasurementEngine.kt`)** — изолированная бизнес-логика расчетов, валидации входных данных и форматирования логов (не зависит от Android UI).
* **Presentation Layer (`MainActivity.kt` + `activity_main.xml`)** — слой пользовательского интерфейса и обработки событий.

## 🛠 Стек технологий (Tech Stack)
* **Язык:** Kotlin 1.9 / JVM 17
* **Сборщик:** Gradle 8.x
* **Среда сборки (CI/Sandbox):** Native Docker Engine на базе WSL2 (Ubuntu)
* **Базовый образ:** `ghcr.io/cirruslabs/android-sdk:34`

## 🚀 Быстрая сборка APK (One-Liner)
Выполнить из корневой директории проекта:

```bash
docker run --rm \
  -v "\$PWD":/project \
  -v ~/.gradle:/root/.gradle \
  -w /project \
  ghcr.io/cirruslabs/android-sdk:34 \
  gradle assembleDebug
```

Готовый установочный пакет появится по пути: `app/build/outputs/apk/debug/app-debug.apk`.
