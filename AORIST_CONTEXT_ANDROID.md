# Аорист в контексте — native offline Android

Date: 2026-11-29. Candidate **0.9.0 / code 11**; applicationId remains
`com.danishbears.bulgariantrainer`. Existing branch codex/android-aorist-plan,
inspected baseline `4ebbbb31b50fbb220446c1d99617ea2599173ef0`. That branch had ordinary
typed/choice aorist, Room 11 and full-backup v5, but no context import or practice.
The existing Kotlin/Compose/Room stack, theme, navigation, algorithms and other
learning modes are preserved. No web/backend connection or automatic sync.

## Evidence and fixture

The actual read-only Spring Boot source at **master
f229ca8813ab236a0e3192881145f0cf0d983f3b** supplies the format/behavior reference.
Available refs were inspected, including codex/aorist-final-verification at
e53b4d7bab550fabdcfc57c382bc840576019748. This supersedes earlier reports that no
web aorist implementation existed at their older pinned commits; those reports
remain historical. No web source was modified and no web test run is claimed.

Relevant actual web files:

- dto/AoristContextDataset.java and service/AoristContextService.java: exact JSON
  fields, one literal ___, dataset/revision and verb/person resolution, redacted
  prompt, and reflexive restriction.
- service/AoristContextImportService.java: full-file preview/confirmation, additive
  imports, scoped IDs, conflicts, expiry/stale validation and idempotent receipts.
- service/AoristPracticeService.java: CONTEXT_TYPED, size1–10, shuffled imported
  exercises, snapshots, typed grading, no reveal/no schedule updates, completed
  sentence/translation/optional feedback after answer.
- db/migration/V11__aorist_context_practice.java and resources/db/migration/
  V12__aorist_context_import.sql: durable context snapshots/catalogs and scoped IDs.
- AoristContextIntegrationTests.java and AoristPracticeRecoveryTests.java: actual
  acceptance/recovery rules, tea aorist versus imperfect and independent metrics.

Paths above are relative to src/main/java/com/example/bulgariantrainer or the
corresponding test/resources roots. The supplied-name fixture was found in the
checked-out web repository at **learning-materials/aorist/bulgarian_aorist_context.json**.
No separate attachment pointer was exposed in this turn; that actual repository
copy was used, not an invented replacement or a claim of byte comparison with an
unavailable attachment. It has 40 exercises (12,294 UTF-8 bytes); SHA-256:
`f69608c468c88486e24c432dface50e1070d0d58d4a5e82fe67336b81e941864`.
It is copied unchanged to **app/src/test/resources** for acceptance tests only.
It is absent from main/assets, and APK verification rejects bundling this fixture
or the web pilot. Fresh Android context availability is zero.

Actual root keys: format, formatVersion, datasetId, datasetRevision, verbDatasetId,
verbDatasetRevision, language, translationLanguage, entries. The fixture uses
`bulgariantrainer.aorist-context`, integer formatVersion 1, dataset
bg-aorist-context-pilot revision2, verb dataset bg-aorist-core-40 revision1, bg/ru.
Each entry has id, verbId, person, templateBg, translationRu; feedbackRu is optional
(only the first entry supplies it). There is no answer array in the context file.
All 40 IDs and verb/person combinations are distinct; person counts are 8/6/7/6/7/6.
No referenced verb is reflexive. A sentence may still contain се/си belonging to
another word; the app checks the referenced verb metadata, not a substring ban.

## Import and practice

1. **Главная → Аорист**: first import/confirm the existing 40-verb starter dataset
   or your matching aorist verbs JSON. Context requires its exact namespace and
   content revision; matching IDs in an unrelated namespace are insufficient.
2. Open **Файлы → Импорт–экспорт → Импорт аориста в контексте (JSON)**.
   The same import is available from the aorist collection and context practice. Choose your local context JSON using the
   system document picker. No broad storage permissions or hard-coded file path.
3. Preview the filename and counts for new, unchanged, conflicting and invalid
   exercises. Each invalid row shows its validation issue, when available. A
   missing verb dataset is reported with the required dataset ID and revision.
   No live writes occur. With this fixture and no prior context, expect 40 new,
   not the web's 33 new/7 unchanged. Conflicts or any invalid/missing reference
   block the entire file. Press **Подтвердить импорт упражнений → Сохранить упражнения**.
4. Reimporting yields 0 new/40 unchanged, preserving history and current sessions.
   A new context revision with the same records also skips those IDs.
   Existing context IDs cannot silently change text/translation/feedback or the
   verb dataset reference; use a different ID/namespace for different content.
   Additive imports retain the highest confirmed context revision. Confirmation
   rechecks verb/catalog versions and content epoch/30-minute expiry and writes
   content+receipt transactionally. Lost previews require choosing the file again.
5. Tap **Открыть «Аорист в контексте»** in the import result or open
   **Практика аориста → Аорист в контексте**. Finish/resume an existing
   unfinished aorist session first if necessary. Choose 1–10 questions; persons
   and verb references come from the imported exercises. Context has no new/due
   filters or recognition choice. A small pool simply offers its available size.
6. The native screen shows the Bulgarian sentence with exactly one ___, lemma,
   aorist tense and grammatical person. Type only the missing form and press
   **Проверить** (or IME Done). It checks the existing verb/person accepted array,
   snapshotted at start, with the existing NFC-first/stress/case/whitespace rules.
7. After grading, see the raw answer/outcome, approved form/alternatives, completed
   reference sentence, Russian translation and optional feedback, then **Дальше**.
   The completed sentence substitutes the first approved form, never the wrong
   submitted word. Literal template replacement does not concatenate a pronoun
   with an isolated reflexive answer. Target/translation/feedback/audio remain
   absent from visible/accessibility UI before grading. Explicit approved TTS is
   optional afterward and does not block practice without a voice.
8. Back saves the draft; navigation, recreation/restart/database reopen use Room
   session order/person/type/context+verb snapshots and raw attempts. Next remains
   explicit and idempotent, including after the last answer. Early completion
   retains results and does not disclose skipped answers.

Representative actual fixture behavior: first prompt
`Тази сутрин аз ___ билков чай преди работа.`, lemma пия, person аз.
`  ПИ́Х  ` matches approved пих; пиях does not. The completed reference is
`Тази сутрин аз пих билков чай преди работа.` and the saved Russian translation
is `Сегодня утром я выпил травяной чай перед работой.`. Most other exercises have
no feedbackRu; the app does not invent an explanation or translation.

## Intentional differences and preserved rules

The web enables a bundled seven-exercise pilot. Android bundles no context set,
per the user requirement; all 40 exercise records must be explicitly imported.
Imported catalogs are shuffled, selecting each scoped exercise at most once per
session. Different exercises/namespaces may share a verb/person target, matching
web semantics. Existing plain typed/choice sessions still forbid repeated forms.

Context attempts use their own CONTEXT_TYPED statistics category. As in the web,
they do **not** update progress/schedules or mastery of plain typing/choice or
other modes. Revealing without submitting is unavailable and rejected by the
repository. Existing ordinary reveal/scheduler behavior is unchanged. The native
last-item feedback continues to require explicit Next rather than adopting the
web's automatic session completion after grading the last item.

Android keeps the existing 1MiB document limit and additionally bounds a merged
context catalog to 1000 exercises and text fields to 4000 characters. Unknown fields,
invalid UTF-8/duplicate JSON keys/trailing data, unsupported versions, duplicate
exercise IDs, unknown persons, missing/multiple/overlapping blanks (including ____),
blank translations and invalid optional feedback block import. Optional feedback
means absent; a present null/blank value is invalid, matching the web parser.
Reflexive referenced verbs are deliberately rejected as in the current web until
sentence-placement behavior has a reviewed format/dataset. No fuzzy/transliterated
answer matching or full-sentence generation is added.

## Persistence and full backup compatibility

Room **11→12** adds empty context catalog/receipt tables and nullable question
contextKey/contextSnapshot fields. It preserves all old rows/IDs/high-water marks,
forms, attempts, settings and schedules. Unique session/context keys allow distinct
contexts for the same form. Non-context planning and validation still enforce
one form per session; no destructive fallback or startup import.

Full manual backup is **v6 / schema 12**, 42 tables / 26 high-water sequences. Context
catalogs/receipts and frozen question metadata are included, along with every old
mode. Original v1–v5 inventories/checksums are verified before staging expansion;
pre-v6 aorist questions receive null context fields. New-format columns/types
masquerading as v5 are rejected. An old backup has no context data: preview and
confirmation warn that replacement clears current context catalogs, sessions/
attempts/statistics. Existing old modes follow their original version's inventory.
Complete staging validation, consistent committed-WAL snapshot, explicit consent,
stable identifiers and atomic rollback remain. Content JSON is not a full backup.

Android source map:

| Area | Kotlin files (package-relative) |
| --- | --- |
| Context codec, whole import/references/receipt service | aorist/AoristContextContent.kt, AoristContextRepository.kt |
| Room catalog/receipt/schema migration and snapshots | data/AoristContextEntities.kt, AoristContextMigration.kt, AoristPracticeEntities.kt, TrainerDatabase.kt |
| Reused durable planner/grade/Next/recovery | aorist/AoristPractice.kt, AoristPracticeRepository.kt |
| Native picker/preview and practice/navigation | ui/AoristContextImportScreen.kt, AoristPracticeViewModel.kt, AoristPracticeScreen.kt, AoristScreen.kt, TrainerApp.kt |
| Backup v6, legacy expansion and validation | backup/BackupFormat.kt, BackupValidation.kt, ui/BackupScreen.kt |

## Verification status

The local Gradle command was attempted but stopped at **SDK location not found**;
this fresh workspace lacks the previous Android SDK/toolchain installation.
The committed wrapper downloaded Gradle 8.11.1 successfully. No local Android
compile/test/build success is claimed. Existing GitHub Actions supplied the
actual Android checks and generated Room export; [BUILD_REPORT.md](BUILD_REPORT.md)
records executed commands, the initial failed version fixtures/schema guard,
the corrections and the successful rerun. Python APK-contract tests and pinned
scheduler/statistics/aspect fixture checks passed locally. Web tests were read,
not executed or modified. No emulator/device is available for instrumentation.

New acceptance cases use the actual 40-entry file for explicit import/reimport,
reference/version/errors/conflicts/rollback, immutable grading and independent
progress, reopen/draft/order/content edits, scoped repeated form contexts,
full-backup v6 round-trip/v5 replacement and actual old schema 11 preservation.
Native Compose cases check hidden feedback and document import→practice→draft
resume→results. [Run 46277760183](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183)
on ece11fcc50a8551c845e7eb40ca8ed4dfa0445e5 succeeded: **401 JVM/Robolectric tests,
0 failures/errors/skipped**, both APK builds/lints, APK contracts and Room exports
1–12. Each lint has 0 errors and 14 target/dependency advisories, retained without
unrelated upgrades. [Download the debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183/artifacts/15316034281),
extract app-debug.apk and open it on Android. It is **debug-signed**, not a
persistent-key release. Artifacts expire 2026-12-13; test/lint/schema reports are
linked in BUILD_REPORT.md.
Phone checks remain: real document provider, keyboard/IME, rotation/process death,
TalkBack/large fonts, airplane-mode use and actual offline Bulgarian voice data.
Debug APK keys may differ across cloud runners; preserve a verified full backup
and the existing installation on a signing mismatch. No release key is generated
or replaced and no default-branch merge is performed.

### Pilot expansion verification

GitHub Actions tested commit `dc4426990854dfa5ab790fa667b172cfc9bf88b4`.
`testDebugUnitTest` passed 404 tests, including ten context repository tests
and two context Compose tests. A fresh import added 40. Importing over the
original pilot added 33 and skipped seven unchanged, leaving 40 available.
Reimport added zero. The active pilot session's stored questions, answer,
position and draft matched after the import and after reopening Room.
Malformed JSON, unsupported versions, missing verb data and conflicting IDs
were rejected without changes to the database.

`assembleDebug`, `lintDebug`, `assembleRelease` and `lintRelease` passed.
Lint reported zero errors and 14 warnings per variant. The uploaded debug APK
uses the runner's debug certificate and contains neither context fixture.
The release check built an unsigned APK. No phone or emulator was used.

- [Successful Actions run](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46282869352)
- [Debug ZIP containing app-debug.apk](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46282869352/artifacts/15318334731)
- [Test, lint and schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46282869352/artifacts/15319275936)

The artifacts expire on 2026-12-13.

### Import from Downloads on Android

1. Save `bulgarian_aorist_context.json` to the phone's **Downloads** folder as a
   file. The reference dataset is available from the web repository.
   [Open the JSON and use Download raw file](https://github.com/Danishbears/bulgariantrainer/blob/f229ca8813ab236a0e3192881145f0cf0d983f3b/learning-materials/aorist/bulgarian_aorist_context.json).
2. In Bulgarian Trainer, open **Главная → Аорист** and import the 40-verb
   starter set if needed. The context file requires `bg-aorist-core-40` revision 1.
3. Open **Файлы → Импорт аориста в контексте (JSON) → Выбрать JSON упражнений**.
   In Android's file picker, open **Downloads / Загрузки** from the locations
   menu and tap the downloaded JSON.
4. Check the preview. A fresh import shows 40 new. With the seven original
   pilot exercises already present, it shows 33 new and seven unchanged.
   Confirm with **Подтвердить импорт упражнений → Сохранить упражнения**. Both
   cases leave 40 exercises available. Repeating the import shows zero new
   and 40 unchanged.
5. Tap **Открыть «Аорист в контексте»** from the result. An unfinished practice
   session resumes with its original questions and draft.

The seven-entry pilot used in the regression test is the original revision 1
JSON from the same web commit at
`src/main/resources/learning-materials/aorist/bulgarian_aorist_context_pilot.json`.
Its SHA-256 is `365ef1178ff68d0fa67e51f7a31fa5e3ce42c4a1fe3abd78f59cb11ad15ff6f0`.
Both context files are test resources. The test imports the pilot explicitly
and compares the active session's stored graph before and after the full
import and database reopen.

### Phone checks still required (not executed here)

1. Keep the existing installation and export a verified full backup before trying
   an update. Install only if Android accepts the signing identity; a greater
   versionCode cannot bypass a different certificate.
2. Use real system pickers to import the core verbs and context JSON, inspecting
   the 40-new preview before confirmation. Repeat the import and expect 40 unchanged.
3. Enable airplane mode and disable Wi-Fi. Start context practice: verify sentence,
   lemma and person; answer once correctly and once incorrectly. Check approved
   completion/Russian translation, optional first-item feedback and explicit Next.
4. Type a draft, navigate away/resume, rotate, background then terminate/reopen the
   process. Confirm the same prompt/draft or already-graded feedback and order;
   rapid taps must not create extra attempts. Try the Bulgarian keyboard/IME,
   smallest screen, largest fonts and TalkBack with no pre-answer target/translation.
5. After feedback, explicitly play approved audio in airplane mode. Missing voice
   data must leave practice usable; mocked tests do not verify installed voices.
   On a test installation, exercise full-backup restore with an unfinished context
   session and inspect the older-v5 replacement warning before any confirmation.
