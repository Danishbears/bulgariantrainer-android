> **2026-11-29 — Аорист в контексте:** отдельный импорт JSON упражнений и
> нативная практика с одним пропуском, проверкой по сохранённым формам и переводом
> после ответа. Набор не включён как стартовый контент. Room 12, полный бэкап v6,
> версия 0.9.0 / code 11. [AORIST_CONTEXT_ANDROID.md](AORIST_CONTEXT_ANDROID.md)
> описывает источник 40 упражнений, импорт, правила и фактически выполненные проверки.
> [Проверенный debug APK 0.9.0](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183/artifacts/15316034281)
> — извлеките app-debug.apk из ZIP. [Actions](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183):
> 401 тест, lint и сборки успешны; телефонные проверки ещё требуются.

> **Аорист — завершение интеграции, 2026-11-21:** отдельная статистика по лицам
> и типам упражнения, подробный предпросмотр полного бэкапа v5 и явные последствия
> замены старой копией. Кандидат **0.8.0/code10**, Room11; applicationId и настройка подписания
> сохранены. [AORIST_INTEGRATION.md](AORIST_INTEGRATION.md) — импорт, запуск,
> точные показатели, совместимость бэкапов и проверки на телефоне.

> **2026-11-21:** Нативный раздел **Аорист**: таблица шести лиц, редактирование,
> архив, JSON-предпросмотр, набор/выбор ответа, продолжение, результаты и справка.
> Время и лицо указаны отдельно; звук и пояснения скрыты до обратной связи.
> [AORIST_UI_ANDROID.md](AORIST_UI_ANDROID.md) — инструкция и границы проверки.
> Кандидат **0.7.1/code9**, Room11, полный бэкап v5; подписывание не изменено.

> **2026-11-19:** Offline aorist practice is now available through **Главная →
> Аорист → Практика аориста**: typed recall (defaultаз), choice, selected persons,
> durable sessions and independent schedules. [AORIST_PRACTICE.md](AORIST_PRACTICE.md)
> documents exact matching/reveal/choice rules and full-backupv5 compatibility.
> The earlier content-stage notes below remain as implementation history.

> Aorist content is now available through **Главная → Аорист**: inspect the starter
> 40-verb set or choose JSON, review and explicitly confirm selected records.
> [AORIST_CONTENT.md](AORIST_CONTENT.md) documents storage/import/export and full
> backupv4 compatibility. Aorist practice is a later stage; existing modes remain.

> **Завершение интеграции видовых пар:** отдельная статистика и полный бэкап v3
> с явным предупреждением для старых v1/v2. Как импортировать и начать занятия,
> что сохраняется и как проверять: [ASPECT_INTEGRATION.md](ASPECT_INTEGRATION.md).

> **Нативный интерфейс видовых пар:** поиск, формы, архив, JSON-предпросмотр,
> практика, справка и явное болгарское озвучивание. Подробности и границы
> автоматической проверки: [ASPECT_UI_ANDROID.md](ASPECT_UI_ANDROID.md).

> **Видовые пары — офлайн-тренировка:** Главная → Видовые пары → Практика.
> Оба направления и смешанная очередь, стадии/темы, точный ввод, явное раскрытие,
> сохранённые ответы/результаты и восстановление сессии из Room.
> [ASPECT_PRACTICE_ANDROID.md](ASPECT_PRACTICE_ANDROID.md) описывает правила и тесты.
> Кандидат **0.5.0/code6**, Room9; полный бэкап **v3**, чтение v1/v2.
> Сборки и фактически выполненные проверки: [BUILD_REPORT.md](BUILD_REPORT.md).

> Personal installation/update instructions and persistent-key release setup:
> [RELEASE_SIGNING.md](RELEASE_SIGNING.md). Current candidate: **0.5.0/code 6**;
> release signing still requires owner configuration and a successful signed run.
> [PERSONAL_USE_CHECKLIST.md](PERSONAL_USE_CHECKLIST.md) separates automated
> coverage from physical-device checks. Latest executed checks/artifacts:
> [BUILD_REPORT.md](BUILD_REPORT.md).

> **Главная → Полный бэкап и восстановление** saves a versioned full snapshot,
> including content, sessions/attempts, progress/schedules and training defaults.
> Restore validates everything, shows a preview and requires explicit replacement
> confirmation. This is separate from CSV content export. See
> [BACKUP_RESTORE.md](BACKUP_RESTORE.md).

> Bulgarian pronunciation is available in the dictionary and current training
> questions, with normal/slow/stop controls and hidden-answer visibility rules.
> An installed local Bulgarian Android TTS voice is required; all training works
> without audio. See [PRONUNCIATION.md](PRONUNCIATION.md) for setup and the physical
> airplane-mode checklist. Offline voice availability/quality is not established
> by mocked tests.

> **Главная → Статистика и повторения** shows actual learning categories, due
> queues, finalized results by mode/grading source, UTC activity and difficult
> words. All training setups now offer NEW/DUE/MIXED with the pinned web scheduler.
> See [REVIEW_AND_STATISTICS.md](REVIEW_AND_STATISTICS.md) for interval, legacy
> history, constrained typing and time-zone rules; [BUILD_REPORT.md](BUILD_REPORT.md)
> records executed verification.

> From **Главная → Предложения**, manage sentences and start offline Russian→Bulgarian
> practice. Exact approved matches are automatic; other variants require labelled
> self-assessment. See [SENTENCES.md](SENTENCES.md) and [BUILD_REPORT.md](BUILD_REPORT.md).

> Offline bidirectional typing is implemented in the **Ввод** tab: 30 distinct
> entries, 15/15 when scope eligibility allows it, explicit shorter-session consent, exact normalized
> grading, saved feedback/mistakes and durable recovery. See [TYPING.md](TYPING.md)
> and [BUILD_REPORT.md](BUILD_REPORT.md) for behavior and actual verification.

# Bulgarian Trainer for Android

Standalone offline vocabulary management for a Russian-speaking learner of
Bulgarian. Kotlin, Jetpack Compose, Material 3 and Room/SQLite. The dashboard shows
real word/translation counts; the dictionary supports bilingual search, active
and archived lists, manual creation/editing, multiple Russian translations and
metadata. System document import/export supports vocabulary TXT/CSV and sentence
CSV with editable previews and explicit transactional confirmation. Offline
flashcards support both languages/mixed direction, hidden answers, self-ratings,
durable recovery and saved summaries. Bidirectional typing adds balanced unique
queues, exact grading, accepted-answer feedback and saved mistake review. Sentence management and Russian→Bulgarian practice add optional metadata,
approved alternatives, multiline answers and explicitly labelled self-assessment
for non-matching variants. Review scheduling and real-record statistics are implemented; optional local Bulgarian pronunciation is implemented; no learning
statistics or sample records are fabricated.

The initial repository at `d18ad8814b391c60b0e1ec2099a5c2251978b2c6` contained
only a README. There was no Android configuration, applicationId, or UI to preserve,
and no corrupted build files to restore. The new applicationId and namespace are
`com.danishbears.bulgariantrainer`. Preserve this identity in subsequent work.

See [WEB_PARITY.md](WEB_PARITY.md) for the source-based reference audit and proposed
implementation stages, and [BUILD_REPORT.md](BUILD_REPORT.md) for executed checks
and environment limitations. The web reference repository remains unchanged.
See [LOCAL_STORAGE.md](LOCAL_STORAGE.md) for the implemented storage API, schema,
business rules, test cases, and the remaining stages.
See [IMPORT_EXPORT.md](IMPORT_EXPORT.md) for exact formats, system document flows,
source-dataset provenance, migration 1→2 and content-export limitations.
See [FLASHCARDS.md](FLASHCARDS.md) for durable recognition sessions, migration
2→3, parity and retry rules. Current scheduling is described in REVIEW_AND_STATISTICS.md.

## Open in Android Studio

1. Download this branch as ZIP and extract it, or check it out with Git.
2. Open the directory containing `settings.gradle.kts` in Android Studio
   Meerkat 2024.3.1 or newer with support for AGP 8.9.
3. Use a full JDK 17 for the Gradle JVM. A full JDK 21 is also compatible with
   this Gradle/AGP combination; hosted CI uses JDK 17.
4. Install Android SDK Platform 35 and Build Tools 35.0.0 using SDK Manager.
5. Let Gradle sync. The first build needs internet for tools and dependencies.
6. Run on a physical Android device with Android 8.0/API 26 or newer and USB
   debugging enabled. An emulator is optional.

Android Studio may generate `local.properties` with your SDK location. It is
ignored and must stay local. No machine-specific SDK or JDK paths are configured
in the project.

## Reproducible tool versions

| Component | Version |
| --- | --- |
| Gradle wrapper | 8.11.1 |
| Android Gradle Plugin | 8.9.2 |
| Kotlin and Compose compiler plugin | 2.1.20 |
| KSP | 2.1.20-1.0.32 |
| Room runtime / KTX / compiler | 2.7.2 |
| Coroutines Android | 1.10.1 |
| Strict JSON parsing | kotlinx.serialization-json 1.8.1 |
| Compose BOM | 2025.04.01 |
| Activity Compose | 1.10.1 |
| Lifecycle Compose / ViewModels | 2.8.7 |
| Navigation Compose | 2.8.9 |
| Paging / Paging Compose | 3.3.6 |
| Compile / target SDK | 35 / 35 |
| Build Tools | 35.0.0 |
| Minimum SDK | 26 |
| Java / Kotlin bytecode target | 17 |

No version was upgraded from an existing Android project: this is its first
configuration. Gradle memory is limited to 1536 MiB with two workers to reduce
load on smaller machines; Android Studio itself still needs additional memory.

See [ANDROID_BUILDS.md](ANDROID_BUILDS.md) for GitHub Actions runs, failure logs,
APK artifact extraction, Android installation and debug signature limitations.

## Build and install

With a full JDK and Android command-line tools installed, set `JAVA_HOME` and
`ANDROID_HOME` to your own locations, then install SDK packages:

```sh
sdkmanager 'platforms;android-35' 'build-tools;35.0.0'
```

Accept the Android SDK licenses if prompted. From the repository root:

```sh
./gradlew --no-daemon testDebugUnitTest lintDebug assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `.\gradlew.bat --no-daemon testDebugUnitTest lintDebug assembleDebug`.
`testDebugUnitTest` runs normalization, field-validation, Room repository/paging
and ViewModel saved-draft tests. Robolectric
uses an isolated Android API 28 environment and native SQLite to check constraints,
transactions, reactive queries and file database reopen; it does not replace a
physical-device check. Flashcard and typing parity, concurrency, migration and
recovery tests also run here; sentence practice/self-assessment also has parity and durable recovery tests.

The [Android baseline workflow](.github/workflows/android.yml) prepares a JDK and
SDK on GitHub Actions, runs these checks, and uploads the debug APK as
`bulgariantrainer-debug`. A configured workflow is not a successful build; consult
its actual run and [BUILD_REPORT.md](BUILD_REPORT.md). The debug APK and lint
were successfully built on GitHub Actions; local shell networking remains blocked.
The [pinned reference workflow](.github/workflows/web-reference.yml) also verified
103 Java tests and 9 pronunciation tests at the web reference commit, without
changing that repository. Run links and the APK download are in BUILD_REPORT.

## Offline scope

The app has no server, WebView, sign-in, network client, or INTERNET permission.
The interface and vocabulary work entirely on the device. Vocabulary storage uses the
app-private `bulgariantrainer.db`, opened lazily through
`BulgarianTrainerApplication.vocabulary`. Database work uses suspend functions
and Room Flow/Paging, without main-thread query allowances or destructive
migration fallbacks. ViewModels retain editor drafts and search/archive selection
through SavedStateHandle; Compose collects state with lifecycle awareness. Installation does not import sample or personal vocabulary. The bundled sentence
CSV is available only through an explicit preview button followed by confirmation.
CSV exports contain content and are not complete progress backups.
Offline pronunciation uses an installed Bulgarian voice advertised as one that does
not require a network connection; availability cannot be assumed on every phone.

## Wrapper provenance

`gradlew`, `gradlew.bat`, and `gradle/wrapper/gradle-wrapper.jar` come from
[`gradle/gradle` tag `v8.11.1`](https://github.com/gradle/gradle/tree/v8.11.1).
The JAR's SHA-256 was checked against the official
[Gradle 8.11.1 release checksums](https://github.com/gradle/gradle-distributions/releases/tag/v8.11.1):
`2db75c40782f5e8ba1fc278a5574bab070adccb2d21ca5a6e5ed840888448046`.
The distribution SHA-256 is pinned in `gradle-wrapper.properties`.
The wrapper JAR is source-controlled build tooling; APKs, build directories,
credentials, keystores, and local SDK configuration are ignored.
