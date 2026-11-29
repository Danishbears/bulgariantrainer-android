# 2026-11-29 — Аорист в контексте

Existing branch: `codex/android-aorist-plan`, baseline
`4ebbbb31b50fbb220446c1d99617ea2599173ef0`. Context implementation:
`8ff0c2251829baed832ff693bf577664c0d89b22`; exported schema and version-fixture
correction: `ece11fcc50a8551c845e7eb40ca8ed4dfa0445e5`.
ApplicationId remains `com.danishbears.bulgariantrainer`; version is now
**0.9.0 / code 11**, above the inspected code 10. Kotlin, Compose, Room,
dependencies, Gradle/AGP, SDK/JDK targets and signing workflows are preserved.
No default-branch merge or web write was made.

## Source and implemented behavior

The existing Android source had ordinary typed/choice aorist but no context mode.
The actual read-only web checkout is master
`f229ca8813ab236a0e3192881145f0cf0d983f3b`; feature refs were also inspected.
Its source, migrations, JSON DTO/import service and integration/recovery tests
were read. No web Maven/browser verification is claimed. The web worktree is clean.

The exact named 40-exercise fixture was found in that web checkout, not supplied
through a separate accessible attachment pointer in this turn. It was copied
unchanged to test resources only: SHA-256
`f69608c468c88486e24c432dface50e1070d0d58d4a5e82fe67336b81e941864`.
All 40 verb/person references were checked against both current Android and web
accepted arrays; they match and refer to non-reflexive verbs. The original Android
40-verb asset is unchanged. No context exercises/pilot are bundled in the APK or
imported at startup; APK verification enforces absence of those filenames.

Native explicit SAF import provides whole-file validation, preview and confirmation,
scoped IDs, unchanged reimports, conflict blocking, stale-preview detection and
transactional receipts. Practice shows one-blank Bulgarian sentence, lemma,
aorist tense and person. It reuses durable aorist order/draft/snapshots/attempts,
exact existing normalization, explicit Next, recovery, results and mistake review.
Completed approved sentence, Russian translation, optional feedback and explicit
approved TTS appear after grading. The wrong input is never inserted as the
learning example. Sessions have 1–10 shuffled contexts with no repeated scoped ID.
As in the actual web, context has no pre-answer reveal or new/due queues and does
not update mastery/progress/schedules. Attempts have a separate CONTEXT_TYPED
statistics breakdown. Existing ordinary typed/choice rules remain unchanged.

Non-destructive Room **11→12** adds catalogs/receipts and nullable frozen context
question fields, preserving all old rows, IDs and sequence high-water marks.
The real KSP-generated `12.json` was recovered from CI and committed, with its
generated identity hash intact. Full backup **v6 / schema12** includes all 42 tables
and the original 26 sequences. Original v1–v5 inventories/checksums are validated
before expansion; old backups clear missing local context data/history and the
preview/confirmation explicitly warns about this. Consistent logical snapshots
include committed WAL data; staging validation precedes transactional replacement
with rollback. Content JSON is not a progress backup.

## Access and local checks actually executed

- GitHub integration: authenticated source/ref inspection and feature-branch writes
  succeeded for Android; web access was read-only.
- Local checkouts: neither repository was initially present in this fresh workspace;
  actual complete checkouts were then created under /workspace. No source behavior
  was inferred from repository page summaries.
- Shell network: clone/fetch and Gradle distribution download succeeded with the
  command's permitted network access. This was not an authorization failure.
- Local Android capability: no Android SDK/device/emulator is installed here.
  The committed wrapper downloaded Gradle 8.11.1, but the following actual attempt
  failed at **SDK location not found**, before tests/lint/APK assembly:

```sh
GRADLE_USER_HOME=/workspace/.gradle \
JAVA_TOOL_OPTIONS='-Duser.home=/workspace/android-user -Dhttps.proxyHost=proxy -Dhttps.proxyPort=8080 -Dhttp.proxyHost=proxy -Dhttp.proxyPort=8080' \
./gradlew --no-daemon --console=plain testDebugUnitTest assembleDebug lintDebug
```

The log is `/workspace/context-local-build.log`; no local Android success is
claimed. A standalone Kotlin parser attempt without an Android classpath found
one extra test parenthesis, corrected before the first CI commit; unresolved
Android symbols in that attempt are not a full compilation check.

Executed locally, all passed:

```sh
python3 -m unittest discover -s scripts -p 'test_*.py' -v
python3 parity/verify_web_parity.py
python3 parity/verify_aspect_parity.py
git diff --check
```

Results: 5 Python APK-contract tests; 21 pinned scheduler histories and 20
statistics assertions; 14 aspect normalizations and 28 planner objectives.
XML parsing/string-reference checks and fixture SHA/reference checks also passed.

## Actual GitHub Actions checks

First context run [46277107793](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277107793)
executed 401 JVM/Robolectric tests: 399 passed, 2 failed. All nine new context
repository/Compose cases passed. Both failures were old future-version rejection
fixtures still using 12 as an unsupported Room/schema version, now supported.
Those fixtures now use 13 and still assert data preservation/rejection. The
schema guard also correctly rejected the previously uncommitted generated Room
12 export. APK/lint steps were skipped in that run. No tests were deleted/skipped.

Verification rerun: [46277760183](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183)
on `ece11fcc50a8551c845e7eb40ca8ed4dfa0445e5`: **SUCCESS**. Actual commands:

```sh
./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest
./gradlew --no-daemon --stacktrace --console=plain assembleDebug
./gradlew --no-daemon --stacktrace --console=plain lintDebug
python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug
./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease
python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned
```

Results: **401 tests, 0 failures/errors/skipped**, including all existing-mode
regressions and nine new context repository/Compose cases. Both APK builds and
both lints passed. Each lint variant has 0 errors/fatal issues and 14 existing
target/dependency-version advisories; these were not suppressed or used to force
an unrelated dependency upgrade. Actual APK checks confirmed applicationId,
versionCode11/versionName0.9.0, minSdk26, permissions/signature and **no bundled
context fixture/pilot**. The release APK is unsigned and cannot be installed.
The generated/committed Room schemas **1–12** all matched. Pinned Python/parity
checks also passed in this run. No emulator/instrumentation job was run.

- [Debug APK ZIP — bulgariantrainer-debug](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183/artifacts/15316034281)
- [Test, lint and schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/46277760183/artifacts/15316268851)

Artifact metadata was fetched and confirmed non-expired, with source head
`ece11fcc50a8551c845e7eb40ca8ed4dfa0445e5`; retention expires 2026-12-13.
Extract `app-debug.apk` from the ZIP. APK SHA-256 (not ZIP digest):
`488fbd1e6e6a9095233a368c7bde120a357aecf079396f1a208255ea2b8f2a7a`.
Verified debug certificate SHA-256 (public identity, not a private key):
`8e2d3b88ec2ab7c2f221b3f2042968f5d821726204792663179e65a493a7908c`.
No persistent-key signed release is claimed. Final documentation-only changes
leave the verified code/resources/tests/schema/build/signing files untouched.

## Device limitations and installation

Robolectric native Compose tests cover the 320dp import → confirmation → practice
→ Back/draft resume → grading → explicit Next/results flow and hidden translation/
feedback/audio semantics. File import uses a test document provider; fake TTS
tests prove application behavior, not installed offline Bulgarian voices/quality.
No physical-device or instrumentation run is claimed. Real document providers,
Bulgarian keyboard/IME, rotation/force-stop, TalkBack/large fonts, airplane mode,
offline voice availability and same-key update/data preservation need a phone.

Use **Главная → Аорист** to import/confirm matching core verbs first, then
**Импорт контекстных упражнений** to choose and confirm your 40-exercise JSON.
Open **Практика аориста → Аорист в контексте**, select 1–10 and start. A fresh
context import is 40 new; repeating it is 0 new / 40 unchanged. Work is offline
after local import. See [AORIST_CONTEXT_ANDROID.md](AORIST_CONTEXT_ANDROID.md).

The ordinary Actions workflow produces a debug-signed APK and verifies an
**unsigned** release build; this does not produce a verified persistent-key release.
The personal signing workflow was preserved but not invoked, and no signing-secret
availability is inferred. Cloud debug keys may differ: a matching applicationId
and greater versionCode alone do not guarantee update-in-place. Preserve the
existing installation and a verified full backup on any signing mismatch; do not
uninstall to bypass it. Download the APK artifact ZIP, extract app-debug.apk, and
open it on Android, allowing installation from that file source if prompted.

---

# 2026-11-21 — Aorist statistics and final integration

Baseline inspected: `4a7c1d16bfb2bde3ceb985068a211e7c37579150` on the existing
`codex/android-aorist-plan` branch. Implementation commit: `c0c429667c64322f0cbf44fd59cd5b71600ee52f`.
Final code/test commit after UI-test readiness correction:
`060639178b9b6086f0a28075b91673bca5b6bd26`. Work remains in PR #2 against
codex/android-foundation-parity; no default-branch merge or web writes.
Candidate **0.8.0 / versionCode10**, incremented above repository9; applicationId
`com.danishbears.bulgariantrainer` and minSdk26 are preserved. No dependency,
JDK-target, SDK, Gradle, AGP, migration algorithm or signing-workflow changes.

## Existing work and changes

The prior content/import/native UI/typed+choice engine/Room11/full-backupv5 work
was retained. New aorist-only statistics use grouped SQL over real persisted
attempts and schedules, one transaction/Clock instant, six persons/two types/all12
combinations, dataset filtering and lifecycle/invalidation/manual/60-second refresh.
Answered=correct+incorrect; reveals are separate. Historical archived/unfinished/
abandoned attempts remain counted. Due means an active verb/person/exercise
schedule at or before now; no unique-verb claim or duplicate joins. Old-mode
statistics/progress and the unchanged scheduler remain independent. A read error
retains confirmed counts rather than displaying fabricated zeros.

Backupv5 already contains all required aorist content, attempts, session/item
snapshots/options/drafts/feedback/status, progress, schedules and preferences.
Summary now displays actual slot/answer/progress/schedule counts. Both old-version
preview and confirmation explicitly explain the loss of local aorist history and
statistics on replacement: v1–v3 clear content+practice/settings; v4 keeps saved
content but clears practice/settings. No live changes occur during prepare.

No new table/column or serialized backup field is introduced by these read-only
statistics/preview changes. Room11 and the existing explicit full-formatv5 contract
remain appropriate:40 tables/26 high-water sequences, original v1–v4 readers,
strict unsupported-version rejection. All11 exported schemas are unchanged.
Consistent transactional logical snapshots include committed WAL data. Validation
runs on the complete frozen payload in an isolated database before explicit
transactional replacement; late failure leaves existing rows/IDs/history intact.
Full backup remains separate from content-only JSONv1. See AORIST_INTEGRATION.md
for definitions, inventory/compatibility matrix, exact source map and user steps.

## Actual local checks

Cloud/runtime, repository and build availability were inspected first. The existing
full Android checkout at /workspace/aorist-checkout was used, preserving completed
work. No applicable target/ancestor AGENTS.md was found; the actual read-only web
AGENTS/source audit remains documented in ANDROID_AORIST_PLAN.md. Both GitHub repos
were accessible through the integration; available web refs were rechecked and
unchanged (master2792dc3e4cb5d4762783140729e2c37ccac95567; codex/aspect-pairs
be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a). Their audited source trees contain no
located aorist implementation; no aorist web parity is invented. The web repo was
not modified. Shell git fetch succeeded with per-command network permission;
shell network policy is distinct from GitHub integration authorization.

Actual Gradle environment/command:

```sh
ANDROID_HOME=/workspace/android-tools/sdk \
ANDROID_USER_HOME=/workspace/android-tools/user \
GRADLE_USER_HOME=/workspace/.gradle \
JAVA_HOME=/workspace/android-tools/jdk21 \
JAVA_TOOL_OPTIONS='-Dhttps.proxyHost=proxy -Dhttps.proxyPort=8080 -Dhttp.proxyHost=proxy -Dhttp.proxyPort=8080 -Duser.home=/workspace/android-tools/user' \
./gradlew --no-daemon --console=plain testDebugUnitTest assembleDebug lintDebug assembleRelease lintRelease
```

The existing local JDK21 compiler-module launcher builds the unchanged JVM17 targets;
AGP8.9.2, Gradle8.11.1, Kotlin2.1.20, Room2.7.2, Compose BOM2025.04.01, Android
platform/build-tools35 remain pinned. SDK/JDK/cache paths above are workspace-only,
not committed local.properties or project configuration.

- `./gradlew --no-daemon --console=plain compileDebugKotlin`: passed (1m1s).
- `./gradlew --no-daemon --console=plain testDebugUnitTest --tests '*AoristStatistics*Test' --tests '*AoristBackupPreviewComposeTest' --tests '*AoristPracticeBackupTest' --tests '*AoristMigrationBackupTest'`:
  passed21 tests,0 failures/errors/skipped (1m6s).
- The first hosted run44907653045 failed1 of392 tests in the new empty-statistics
  navigation case; migration/storage/import/backup checks passed. Its APK/lint
  build steps did not run. Cold dashboard loading replaces its lazy rows, and
  the test could tap a moved/stale node or a collection button still disabled
  during initialization. An intermediate local correction exposed the stale
  dashboard-node assertion rather than fixing readiness completely.
  The test now waits for loaded dashboard counts, the collection destination and
  enabled buttons, then reacquires a fresh node after scrolling. No application
  behavior, timeout, assertions or test inventory was weakened/removed.
  `./gradlew --no-daemon --console=plain testDebugUnitTest --tests '*AoristStatisticsComposeTest'`
  then passed both cases (34s); the intermediate attempt had failed1 of2 (37s).
  Final `./gradlew --no-daemon --console=plain testDebugUnitTest` passed all392,
  0 failures/errors/skipped (57s). The test-only commit changes no runtime,
  resources, schema, version, signing or build files from the locally built code.
- Full command above: **passed392 tests,0 failures/errors/skipped**, debug and
  unsigned release builds, both lints (4m55s). Final lint has **0 fatal/errors**
  and13 existing dependency advisories per variant; no suppression/dependency
  upgrade was used. Existing compiler intersection-type advisories are not errors.
- `ANDROID_HOME=/workspace/android-tools/sdk JAVA_HOME=/workspace/android-tools/jdk21 python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug`:
  passed actual applicationId/version10/0.8.0/minSdk26/permissions/signature checks.
- Same verifier for `app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned`:
  passed actual identity/permissions/non-debuggable/unsigned contract. This APK
  is validation-only, not installable or proof of release signing.
- `python3 parity/verify_web_parity.py`: passed21 identical scheduler histories
  and20 source-backed statistics assertions.
- `python3 parity/verify_aspect_parity.py`: passed14 normalizations/28 planner objectives.
- `python3 -m unittest discover -s scripts -p 'test_*.py' -v`: passed5 APK-contract tests.
- JSON comparison of all11 generated Room exports against committed schemas:
  identical. Resource XML parses and622 Kotlin string references resolve. Original
  asset/materials JSON hash remains
  af92873c06a36c81973206cc24808d01e1e9cc2cdacce66225f92f095c521e33.
  gradlew remains Git mode100755. `git diff --check` passed. Build outputs,
  SDK files, keys and local.properties are not committed.
- `git fetch origin codex/android-aorist-plan`: succeeded. Published tree/index
  hashes were checked equal before updating the ref with an expected-head lease.
- Release-signing presence check printed booleans/missing names only: locally
  absent ANDROID_RELEASE_KEYSTORE, ANDROID_KEYSTORE_PASSWORD, ANDROID_KEY_ALIAS,
  ANDROID_KEY_PASSWORD. No credential values were read/logged. Remote Secrets
  were not inspected. The connected GitHub tools expose status/artifacts, not
  a workflow-dispatch operation. Existing release workflow remains unchanged;
  no signed release was produced and no replacement release key was generated.
- `ANDROID_USER_HOME=/workspace/android-tools/user TMPDIR=/workspace/android-tools/user /workspace/android-tools/sdk/platform-tools/adb devices -l`:
  exit134, cannot create read-only /home/agent/.android. No emulator package or
  /dev/kvm is present. **No device/instrumentation tests executed.**

Local debug APK SHA-256:
`2232151ee0d3771f76ad33a24d67810bca20490cdeacb6577bc2328e86062a4d`.
Local debug certificate SHA-256:
`db123b64cfbade3156b2f7afec6f454cf5a418c358463b41f849d6432e4bebc3`.
Local unsigned release SHA-256:
`f1a45e6946b69ab6d244514f816f0df60dcee94321f5ed5da2508e05ae1ad56e`.
Hosted debug keys/hashes may differ; these are local measurements.

## Verification coverage and physical limits

New tests: six repository integration cases, two lifecycle/error/filter ViewModel
cases, two native statistics-navigation Compose cases and one real backup-preview/
confirmation Compose case; an existing full-backup round-trip case now asserts
restored statistics and detailed summary counts. All prior381 tests remain.

Verified with actual original data:40 verbs/240 slots and repeated import without
ID/target duplication; exact typed/choice grading and independent progress for both exercise
types; file DB reopening with unfinished draft/choice feedback/session order;
fullv5 backup with restored progress/schedules/settings/snapshots and identical
statistics at a fixed Clock. Migration fixtures create actual exported schema9/10
SQLite databases and verify all old29/34 table rows and high-water IDs after9→10→11.

Stats tests exercise all12 keys, correct/incorrect/reveal/skip/retry/Next outcomes,
real empty data, scoped dataset totals, archive/edit/restore without erased history,
exact inclusive due deadline, exercise independence, timezone/backwards-clock
behavior, one committed WAL grading/snapshot, every original v1–v4 preview and
explicit replacement, and unsupportedv6 rejection. Existing suites verify malformed
snapshots/FKs/options/counters/policies and late rollback, all prior learning modes,
content round-trips/invalid import/rollback and normalizer/reveal/duplicate rules.

Native320dp/1.5x-font Compose tests verify separate statistics, all breakdown
selectors and Back to practice/results/old navigation without extra attempts.
Backup UI tests read actual v3/v4 documents from test ContentResolver streams,
assert the warning in both preview and dialog, prove no change before consent,
then confirmv4 restores40 verbs while clearing practice statistics. These are
Robolectric/JVM native SQLite/Compose checks, not phone provider/instrumentation
verification. Fake TTS does not verify actual Bulgarian voices or audio quality.

Still needs a phone/emulator: actual local document picker/export/full restore,
Bulgarian keyboard/IME/insets, rotation/process termination/restart with drafts and
feedback, TalkBack/large fonts/small screens, complete airplane-mode import→
practice→resume→results/statistics/backup flow, installed/missing offline voices,
and same-key in-place update with all current data preserved. Save and verify a
full manual backup before an update; preserve the existing installation on a
signature mismatch and use its original key. Do not uninstall to bypass a mismatch.

## Hosted verification

[Initial run44907653045](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44907653045)
failed the UI-readiness case described above and is not a successful APK build.
The corrected [run44908377133](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44908377133)
completed **successfully** on060639178b9b6086f0a28075b91673bca5b6bd26. The final
job/status, decoded logs and artifact metadata were inspected: **392 tests,
0 failures/errors/skipped**, both lints/builds, actual APK identity/signature
contracts, Python/parity checks and all11 Room schema contracts passed. Hosted
lint has0 fatal/errors and14 advisories per variant (OldTargetApi +13 dependency
updates). No device/instrumentation or persistent-key release step ran.

- [Debug APK ZIP —0.8.0/code10/API26+](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44908377133/artifacts/14709108204),
  expires2026-12-05. Artifact metadata names this exact tested branch/commit.
  Extract app-debug.apk, then open it in Android Files (allow installation for
  that file manager) or use `adb install -r app-debug.apk` with an authorized
  device and matching certificate.
- [Test/lint/schema reports ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44908377133/artifacts/14709212977),
  expires2026-12-05.
- Hosted debug APK SHA-256:
  `d92090998f41bf0fc6ffe699bf68f3f9079fdf1b0f7372e247111ac7e46d1550`.
- Hosted debug certificate SHA-256:
  `0b34e8345bc02c52604db3c048c91a2ef24e87a1e416926386eae71d09b7b3af`.
- Hosted unsigned-release SHA-256:
  `686a65e7099b730f17d88923be39be29ba8acfb21cc87bfddd7a3dff1677889f`.

This is a verified debug-signed APK, not a verified persistent-key signed release.
Its certificate differs from the preceding cloud0.7.1 certificate and the local
one, so an in-place update is not guaranteed. Save and verify a full backup,
preserve the existing installation/data on mismatch and use its original key.
No recommendation to uninstall to bypass a signature check is made.

The documentation-only follow-up does not change runtime/resources/tests/schema/
build/signing files relative to the verified0606391 commit. Its skip-CI marker
is not a claim that a separate workflow ran on that documentation commit.

---

# 2026-11-21 — Native aorist UI

Feature branch: `codex/android-aorist-plan`. Existing implementation inspected and
preserved at `7541ca87ee422f266281bfe46f2932d891613880`; new code/test commit:
`261ae8b6286ccec546fdc8d8b628cb99e6903312`. PR #2 remains draft/open against
`codex/android-foundation-parity`; no merge or web-repository writes.

## Completed behavior and preserved contracts

The existing aorist content/Room/transfer/engine/backup implementation was retained.
This step completes the Russian Compose section: separate tense/person labels,
wrapping six-person table with merged accessible row labels, native help, Russian
aspect selectors, inline editor errors, readable dataset/revision import preview,
expected/alternative feedback labels and existing Back-arrow navigation. No sixth
bottom destination was added. Import/export, archive/restore, practice settings,
typed/choice, draft resume, results and mistake review use the existing services.

All question audio is absent until feedback, including source-lemma audio because
a source can coincide with the answer. Notes/tables/hidden targets are not composed
before feedback. Explicit normal/slow approved-answer TTS is reused afterward;
missing voices do not disable answering. The isolated reflexive form and person
remain separate; help uses the literal examples «облякох се» and «Аз се облякох».
No generated pronoun+form sentences or sentence-gap mode was added.

Candidate **0.7.1 / versionCode 9**, above repository code8; applicationId remains
`com.danishbears.bulgariantrainer`, minSdk26. Dependency/toolchain versions, existing
scheduler and all mode progress remain unchanged. Room11/full-backupv5/contentJSONv1
are unchanged; all11 exported schema contracts match the previous committed files.
No schema migration is needed for these UI-only changes. No destructive fallback,
startup import, demo records, backend/account/sync or broad storage permissions.

GitHub integration read access to both repos and target branch writes worked.
The existing full local Android checkout was used; no reclone/recreation. Web refs
were rechecked and unchanged: master2792dc3e4cb5d4762783140729e2c37ccac95567 and
codex/aspect-pairs be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a. Actual web files from
the prior source audit remain the reference; neither available source tree had a
located aorist implementation. No new aorist web parity is claimed. Both copies of
the original attached40-verb/240-slot JSON retain SHA-256
`af92873c06a36c81973206cc24808d01e1e9cc2cdacce66225f92f095c521e33`.

## Commands actually executed locally

The cloud has Android platform/build-tools35 and Gradle8.11.1. A local JDK21 module
launcher is used with the unchanged Java/Kotlin17 targets. Tools/caches live outside
Git under /workspace/android-tools and /workspace/.gradle. Shell network permission
was enabled for Gradle and git fetch; GitHub authorization and shell policy are
separate. No repeated blocked clone attempts or committed local.properties/SDK/
credentials/build outputs.

Gradle commands used this environment prefix (workspace paths are not committed
as build configuration):

```sh
ANDROID_HOME=/workspace/android-tools/sdk \
ANDROID_USER_HOME=/workspace/android-tools/user \
GRADLE_USER_HOME=/workspace/.gradle \
JAVA_HOME=/workspace/android-tools/jdk21 \
JAVA_TOOL_OPTIONS='-Dhttps.proxyHost=proxy -Dhttps.proxyPort=8080 -Dhttp.proxyHost=proxy -Dhttp.proxyPort=8080 -Duser.home=/workspace/android-tools/user' \
./gradlew --no-daemon --console=plain testDebugUnitTest assembleDebug lintDebug assembleRelease lintRelease
```

- `./gradlew --no-daemon --console=plain compileDebugKotlin`: passed.
- `./gradlew --no-daemon --console=plain testDebugUnitTest --tests '*AoristPracticeComposeTest' --tests '*AoristFlowComposeTest' --tests '*AoristNavigationComposeTest'`:
  final targeted run passed8 tests. Initial new-test compilation used an incorrect
  `search` parameter instead of `query`; corrected. Initial flow assertions waited
  for offscreen lazy content before scrolling or for an asynchronously loaded Start
  button; replaced with bounded readiness/scroll synchronization. The picker test
  initially assumed AndroidX OpenDocument adds CATEGORY_OPENABLE; it does not, so
  the assertion now verifies the actual ACTION_OPEN_DOCUMENT/MIME filter contract.
  No test was removed, skipped or excluded to obtain the final result.
- `./gradlew --no-daemon --console=plain testDebugUnitTest assembleDebug lintDebug assembleRelease lintRelease`:
  passed, then repeated after removing the obsolete raw-aspect-filter resource
  flagged by lint. **Final run passed381 tests,0 failures/errors/skipped**, both
  APK builds and both lint tasks (4m6s). Final lint: **0 fatal/errors**,13 existing
  dependency advisories per variant. Tool/dependency versions were intentionally
  preserved. The earlier run also passed; its extra unused-resource warning was
  fixed rather than suppressed.
- `ANDROID_HOME=/workspace/android-tools/sdk JAVA_HOME=/workspace/android-tools/jdk21 python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug`:
  passed actual identity/version/minSdk/permissions/signature checks,0.7.1/code9.
- Same command for `app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned`:
  passed identity/permissions/non-debuggable/unsigned checks. This release output
  is validation only and cannot be installed.
- `python3 parity/verify_web_parity.py`: passed21 identical scheduler histories
  and20 source-backed statistics assertions.
- `python3 parity/verify_aspect_parity.py`: passed14 normalizations/28 planner objectives.
- `python3 -m unittest discover -s scripts -p 'test_*.py' -v`: passed5 APK-contract tests.
- Resource XML/string-reference audit:605 Kotlin references resolve; XML parses.
  JSON comparison of all11 Room exports against committed HEAD passed; gradlew
  remains executable mode100755. `git diff --check` passed.
- `git fetch origin codex/android-aorist-plan`: succeeded with shell network
  permission; local index/tree and published GitHub tree were checked equal.
- `ANDROID_USER_HOME=/workspace/android-tools/user TMPDIR=/workspace/android-tools/user /workspace/android-tools/sdk/platform-tools/adb devices -l`:
  exited134 because adb cannot create read-only `/home/agent/.android`. No emulator
  package or /dev/kvm is present. **No device/instrumentation tests were executed.**

Local final debug APK SHA-256:
`f70579b2152b8eb6df5967218f20cad47149c3920eb4d474f5e6c698da0b3b82`.
Local debug certificate SHA-256:
`db123b64cfbade3156b2f7afec6f454cf5a418c358463b41f849d6432e4bebc3`.
Local unsigned release SHA-256:
`59ed331667dffe482d1cdf876530835f253c50a7d0368e8d6a4a13386408ba16`.
These are local outputs; hosted debug keys/build hashes may differ.

## UI checks and remaining device work

Native320dp Robolectric/SQLite Compose tests cover the real starter preview and
confirmation, no import before confirmation, typed draft Back/resume, typed/choice
feedback and explicit Next/results, mistake review and help return. A second flow
uses1.5x font to search, view all six table rows, edit notes/accepted alternatives,
archive, filter archived content and restore. The system-picker flow uses real
OpenDocument/CreateDocument contracts with mocked activity results and actual
ContentResolver test streams: malformed JSON cannot confirm, valid JSON imports40,
export reparses40 with no sessions/progress. This is not verification of a phone's
real document provider.

Four question UI tests cover separate time/person labels at1.4x font, hidden targets/
notes/tables/audio in unmerged semantics, a source/target homograph with no audio
before feedback, Check versus reveal, explicit choice submission, typed IME Done,
approved alternatives and usable Next with a missing fake voice. Existing native
SQLite/ViewModel tests cover database reopening, committed drafts/order/choices/
feedback, repeated/stale actions, reveal credit, independent schedules, imports,
rollback, migrations and backups. Mock TTS does not verify offline voice data or
pronunciation quality.

Still requires a physical phone/emulator: actual Bulgarian keyboard and IME/insets,
rotation/process force-stop/restart, TalkBack/focus/announcements, largest system
font/display settings, real SAF providers, complete airplane-mode import/practice/
resume/results/backup flow, installed/missing offline voices and audio quality,
and same-key in-place update/data preservation. See AORIST_UI_ANDROID.md for the
repeatable checklist. Save a full manual backup before updating; keep the current
installation/data on a signature mismatch and use the original persistent key.
No release signing key was generated, replaced, read or committed. The existing
release workflow is preserved and was not run; no signed release is claimed.

## GitHub Actions verification

[Android baseline run44896058759](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44896058759)
completed **successfully** for code/test commit
`261ae8b6286ccec546fdc8d8b628cb99e6903312`. The job and decoded logs were inspected:
381 tests,0 failures/errors/skipped; both APK builds, both lints, actual debug and
unsigned-release APK contract checks, Python/parity checks and Room schemas1–11
passed. Hosted lint has0 fatal/errors and14 advisories per variant: OldTargetApi
plus13 dependency updates. Versions remain pinned as requested. No device or
instrumentation step ran.

- [Download debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44896058759/artifacts/14704860022):
  bulgariantrainer-debug,0.7.1/code9/API26+, expires2026-12-05. Extract app-debug.apk
  and open it from Android Files (allow installation for that file manager), or use
  `adb install -r app-debug.apk` with an authorized device and matching certificate.
- [Download test/lint/schema reports ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44896058759/artifacts/14704790782),
  expires2026-12-05. Artifact metadata confirms this exact branch/code commit.
- Hosted APK SHA-256:
  `d4762e708fae611396071f0b279e44f5cc719d3936d61aa123708bb87d5ec5e3`.
- Hosted debug certificate SHA-256:
  `9db285d51f48cd396f2aa7259b7ca252254692c2a835136a86b4a37aaf0819e4`.
- Hosted unsigned-release SHA-256:
  `6861dec248e6e4011f260763cbbc0d98ab582f0f34fb9fe0d29e1fc152626ddf`;
  validation only, not an installable signed release.

The hosted debug certificate differs from the local debug certificate, illustrating
why an in-place debug update is not guaranteed. Preserve the existing installation
and full backup on a mismatch; use the original persistent key for updates.
See ANDROID_BUILDS.md, RELEASE_SIGNING.md and AORIST_UI_ANDROID.md for instructions.

The documentation-only follow-up does not change runtime/resources/tests/schema/
build files relative to the tested261ae8b commit. Its skip-CI marker is not a claim
that a separate workflow ran on that documentation commit.

---

# 2026-11-19

Offline aorist typed/choice practice is implemented on `codex/android-aorist-plan`.
Baseline: `cb9a1a3ee569d9b8a40c701badd9b54119c58ae9`; verified code/test head:
`c753d47d881a1f8e6dd41483154a98fdd4055a88`. Documentation-only follow-up changes no
tested runtime/resources/schema/build/tests. Default branch and web repository
remain unmodified; no merge.

## Behavior delivered

Native Compose practice supports TYPED and CHOICE. Fresh default is typed/аз,
size20/mixed; selected or all six persons, aspect/studyGroup/dataset filters,
new/due/mixed, unique verb/person targets and explicit shorter/fewer-option
consent. Archived entries are excluded from new sessions/distractor sources.

Prompts identify the exact Bulgarian verb, Russian meaning, aorist and requested
person. Grading uses only that snapshot's accepted array for the person. Required
чета/ние→четохме (notпрочетохме), прочета/ние→прочетохме, взема/аз→взех,
вземам/аз→вземах, видя/ние→видяхме, изляза/той→излезе,
`облека се / аз → облякох се` are exercised with actual starter entries (spaces in
reflexive forms are preserved). Matching is NFC-first, remaining acute/grave
removal, Unicode whitespace collapse/trim, Locale.ROOT lowercase/final NFC.
и/й/ѝ remain distinct; и+grave becomesѝ. се/си and meaningful spelling stay
significant; no substring/transliteration/Latin-lookalike/fuzzy grading.
Mismatch is “Не совпало с ответами этой карточки”.

Stored-form distractors are normalized/deduplicated against the entire accepted
set. Exactly one displayed option is accepted. Option IDs/text/order and learner
selection persist; radio selection does not submit. Insufficient distinct options
offer fewer with consent or an explicit typed switch, never generated padding
or person identification from an ambiguous isolated form.

Room11 adds six practice/settings tables, for40total/26sequences. All34 schema10
entity contracts remain unchanged. Migration10→11 preserves content, old histories,
settings, IDs and sequence high-water marks. Durable snapshots/order/type/person,
drafts, options, raw submissions/results/reveal, position/status/revision survive
DB reopening and a new ViewModel with empty SavedStateHandle. Back flushes draft
writes; late drafts/callbacks cannot overwrite feedback or another question.
Uncommitted last keystrokes can still be lost to an abrupt kill; committed
submissions/results/order are transactional.

Submission/reveal atomically writes one attempt/progress/schedule and revision;
Next is separate/idempotent and leaves feedback current until acknowledged,
including the last item. Early finish skips unanswered forms without progress.
Reveal is terminal REVEALED, not correct credit: reset that form/type streak,
failure retry24hours later. Viewing/source audio creates no attempt.

Progress/schedules use (formId,exercise), with formId uniquely identifying verb/
person. Choice never advances typed mastery or other persons/verbs/modes.
Unchanged ReviewScheduler intervals1/3/7/14/28/…cap365, failure1day, mastery
streak>=5/interval>=28 use injectable Clock and24-hour UTC durations. Backwards
time preserves original instants and last logical attempt identity.

Full backupv5/schema11 includes all practice, content, preferences, snapshots,
drafts and schedules. Originalv1–v4 contracts/checksums validate before expansion:
v1–v3 lack aorist content/history; v4 preserves content but has no aorist practice.
Explicit replacement warnings, isolated complete validation, IDs/FKs/sequences,
rollback and committed-WAL SQL snapshots remain. Content JSONv1 is unchanged.

AppId `com.danishbears.bulgariantrainer` preserved; **0.7.0/code8** exceeds prior
0.6.0/code7. Runtime dependencies, tool versions, manifest/permissions, existing
scheduler/statistics implementations and signing workflows are unchanged.
No web aorist implementation was found on the rechecked available refs (master
2792dc3e4cb5d4762783140729e2c37ccac95567 / aspect feature
be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a); shared verified rules were reused without
inventing aorist parity. See AORIST_PRACTICE.md for source mapping and actual rules.

## Executed checks

| Actual command | Local result | Hosted result |
| --- | --- | --- |
| `./gradlew --no-daemon --console=plain compileDebugKotlin` | PASS, core then integrated UI | Compiled as part of hosted tests. |
| `./gradlew --no-daemon --console=plain testDebugUnitTest` | PASS:376/0failed/errors/skipped,1m23s | PASS:376 tests,0 failures/errors/skipped; hosted JDK17. |
| `./gradlew --no-daemon --console=plain assembleDebug lintDebug assembleRelease lintRelease` | PASS,7m24s; both APKs/both lints | PASS: separate assembleDebug,lintDebug,assembleRelease/lintRelease steps. |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | PASS: actual package/version/API/permissions/certificate | PASS:0.7.0/code8/min26; debug certificate verified. |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | PASS: actual unsigned release; cannot install | PASS: unsigned status verified; not installable. |
| `python3 parity/verify_aspect_parity.py` | PASS:14 normalizations/28 planner objectives | PASS. |
| `python3 parity/verify_web_parity.py` | PASS:21 scheduler histories/20 statistics assertions | PASS. |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | PASS:5 APK-contract tests | PASS. |
| Generated Room11 vs committed10 entities | PASS:40 tables, all34 prior contracts identical | PASS: committed schemas1–11 verified. |

Local Gradle used the installed OpenJDK21.0.13 compiler module with a javac
launcher in a workspace copy of that runtime. SDK35/build-tools35.0.0, proxy,
Gradle cache and JDK setup remain outside Git; the project still targets JVM17.
This resolved the prior task's incomplete-JDK local blocker without modifying
project tool/dependency versions. Hosted setup uses its complete JDK17.

Local lint has0errors/fatals and13 GradleDependency advisories per variant.
Hosted lint has0errors/fatals and14warnings per variant: one OldTargetApi plus13 dependency advisories. Existing Kotlin reified-intersection warnings and native-library
strip notice are not hidden; they do not fail compilation. No dependency update
was made merely to silence advisories. Wrapper remains Linux executable0755.

All349 previous test methods remain;27 new methods: AoristPracticeRepositoryTest13,
AoristPlannerTest2, AoristPracticeBackupTest5, AoristPracticeViewModelTest5,
AoristPracticeComposeTest2. Tests cover required real forms, alternatives,
normalization/particles/letters, exact options and homographs, fewer/shorter
consent, queue/archive/filters, reveal/duplicate/race/stale actions, failed-schedule
rollback, persisted drafts/selection/options/feedback, file DB reopen, edits during
sessions, independent schedules/mastery/clock, actual schema10 migration and
old histories/sequences, fullv5/v4 checksums/replacement/malformed/policy/rollback/
WAL, default/recovered settings, exit-flush failure,320dp/large-font semantics and
fake-TTS approved visibility. Shared fixture verification is not a full Maven
test run of the read-only web app.

Earlier actual failures and fixes:

- Targeted repository/planner run:15passed. Targeted backup/ViewModel run:
  9/10passed; one new test compared progress row list order, which SELECT without
  ORDER BY does not promise. Restored entities were identical. The assertion now
  compares composite-key sets; exact session/option/snapshot order checks remain.
  Full local376 subsequently passed.
- [Hosted run44594658197](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44594658197),
  head9faa553:376executed,375passed, one older AspectNavigationComposeTest failed
  because destination semantics were checked immediately after a click without
  waiting for ready navigation controls/transition. All27 new tests passed.
  The same assertions now wait for enabled controls and the expected destination
  (no sleeps/test exclusion). That navigation test passed locally in a targeted
  run after the correction; [final hosted run44596272752](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44596272752) passed all376..

Resource validation found578 valid string references without duplicate/missing
names. Source attachment/material/asset still match SHA256
af92873c06a36c81973206cc24808d01e1e9cc2cdacce66225f92f095c521e33.
Whitespace and unchanged-build/manifest/scheduler/statistics checks passed.
No local.properties, SDK paths, databases, credentials, keys or APK/build outputs
were committed.

## Verified build and artifacts

[Successful Actions run44596272752](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44596272752), tested head c753d47d881a1f8e6dd41483154a98fdd4055a88.
- [Debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44596272752/artifacts/14566252156) (`bulgariantrainer-debug`), expires2026-12-03. Extract app-debug.apk.
- [JUnit/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44596272752/artifacts/14566616757).
- Downloadable extracted debug APK SHA256: `e59d8dc009a8fbfbbddd184e154acdfa2c552380ed7b09eb987193814233698b`.
- Hosted debug certificate SHA256: `b3c0bacf59b2e5ceca58fb4043eb7ff9a0c99fb5a7e4df61c8ce620106688d97`.
- Hosted unsigned-release SHA256: `48c4174a75c8c2660bcccd357abb081598879af9104292d05b35fc1f528a8f88`.

Local debug APK SHA256:
`0ab07635293f4c8d2ed5a0a1940bf1c253df806801f859abaa7729f98a55ca58`;
local debug certificate SHA256:
`db123b64cfbade3156b2f7afec6f454cf5a418c358463b41f849d6432e4bebc3`.
Local unsigned-release SHA256:
`6ff4d376e844b126393bd0486c4a3172ff204aa7b798d09529e11786ed5140e7`.
Local builds were made from the implementation tree before publication; hosted
hashes above identify the downloadable artifact. Separate debug keys make
different APK/certificate digests expected.

The installable artifact is debug, not a verified persistent-key release.
No release key was generated/replaced and no signing secrets inspected/exposed;
the existing signing workflow is preserved. Unsigned release was only a build/
lint/contract check and cannot be installed.

Before updating, save a full manual backup from the installed app. Same appId,
same certificate and higher versionCode are required for an in-place update.
On signature mismatch preserve the installation/data and use the owner's existing
persistent-key workflow; do not uninstall valuable data to bypass the mismatch.
For a matching/first install, download/extract the artifact ZIP, open app-debug.apk
(Android8/API26+) and allow that chosen file app to install if Android prompts.

## Device acceptance still required

No emulator/device/instrumentation run is claimed. Native SQLite, Robolectric,
Compose and fake TTS tests are JVM checks. Still physically verify: system file
providers; real Bulgarian keyboard/IME; rotation and forced process termination/
restart during draft/feedback; small screens/large fonts/TalkBack; complete local
practice/import/backup/restore in airplane mode; real installed offline Bulgarian
voice availability/quality; and a same-key update with existing data preserved.

Open **Главная → Аорист**, explicitly import/confirm the starter if needed, then
**Практика аориста**. Pick type/persons/filters/queue/size, consent to a shorter/
fewer-option session where offered, submit/reveal, then **Дальше**. Existing
unfinished sessions resume from Room; results include mistake/reveal review.

---

# 2026-11-18

Aorist content integration: completed and verified on
`f3f0cb9642633be06d6015065416f230ee47da11`, branch
`codex/android-aorist-plan`. Documentation follow-up changes no tested runtime,
resources, schema, build configuration or tests. No default-branch merge.

## Delivered behavior

Dedicated Kotlin/Compose/Room aorist content management and JSON v1 transfer.
Original user attachment:40 independent verbs,240 explicitly stored person slots,
source/root metadata preserved. SHA-256:
`af92873c06a36c81973206cc24808d01e1e9cc2cdacce66225f92f095c521e33`.
The identical starter asset is available only through explicit preview/confirmation.

Room9→10 adds five tables, for34 total/23 sequences. All29 prior exported entity
definitions match schema9 exactly. Migration tests preserve all earlier tables,
IDs, sequence high-water marks, settings, sessions, attempts and progress.
Stable (datasetId, external entry ID) identity and six persistent form IDs survive
edits/archive/import updates. No destructive fallback, suffix-generated forms,
startup import, backend, automatic sync or aorist practice was introduced.

Whole-file strict validation precedes any content write. SAF selection/creation,
before/after preview, default deselection of updates, explicit confirmation,
optimistic staleness/expiry/contentEpoch checks, idempotent receipts and atomic
related writes are implemented. Content-only export retains formatVersion1,
datasetId/revision, source and all accepted answers; it has no sessions/progress.

Full-backupv4/schema10 includes the new content and receipts. Original v1/schema7,
v2/schema8 and v3/schema9 validate their exact original contracts/checksums before
staging expansion. Restoring any of them explicitly replaces current aorist with
empty content; preview and confirmation warn. Frozen validation, IDs/FKs, rollback
and committed-WAL consistent snapshots remain. See AORIST_CONTENT.md.

ApplicationId preserved: `com.danishbears.bulgariantrainer`.
Version increased from0.5.0/code6 to **0.6.0/code7**. Tool/runtime dependencies,
wrapper, manifest permissions, scheduler algorithms and signing workflows unchanged.

## Executed hosted checks

[Successful Actions run44395871402](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44395871402).

| Actual command | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | PASS:21 scheduler histories/20 statistics assertions against pinned actual Java fixtures. |
| `python3 parity/verify_aspect_parity.py` | PASS:14 normalizations/28 planner objectives; existing aspect rules preserved. |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | PASS:5 APK-contract checks. |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | PASS:349 tests,0 failures/errors/skipped;325 existing methods retained plus24 new. |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | PASS; actual debug APK built. |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | PASS:0 errors/fatals,14 warnings. |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | PASS: actual package/version/API/permissions/debug certificate checked. |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | PASS: actual unsigned release built; lint0 errors/fatals,14 warnings. |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | PASS: unsigned status checked; this file cannot be installed. |
| Existing exported Room schema guard | PASS: committed generated schemas1–10 match. |

The14 warnings per variant are one OldTargetApi and13 newer-dependency advisories.
No dependencies/target SDK were changed merely to silence them.

New executed suites: AoristContentTest6, AoristRepositoryTest8,
AoristMigrationBackupTest5, AoristViewModelTest4, AoristNavigationComposeTest1.
These cover actual40/240 import, repeat/round-trip/source/alternatives; full-file
invalid/version/encoding/duplicate diagnostics; explicit updates and stable IDs;
search/filter/paging/archive; stale/expired/replayed/concurrent confirmation;
late-insert/update rollback; actual schema9→10 and retained old history/sequences;
full-backupv4 round-trip/reopen, originalv3 checksums/replacement, broken FKs and
restore rollback/WAL; real ContentResolver fake-provider IO; draft/lost-preview
safety and320dp Compose navigation with existing bottom destinations.

Earlier attempts are retained honestly:

- [Run44393803199](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44393803199),
  commit892c78f: app compiled/exported Room10, but unit-test compilation failed
  because an older migration fixture lacked the new migration import. Added it
  and committed the actual generated schema; no test pass was claimed.
- [Run44394824404](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44394824404),
  commit8a8d01b:349 tests executed,347 passed,2 old fixture failures. All24 new
  aorist tests passed. One old test called current schema10 “unsupported”; it now
  uses future11 and still verifies data survives. Another synthesized v2 by
  excluding practice tables, accidentally retaining new aorist tables; it now
  uses the exact positive original table/sequence inventory. The schema8 fixture
  also removes later aorist tables before upgrading. Runtime validation was not
  loosened to accept mislabelled backups. The final run passes all349.

## Executed local checks and environment limits

A full checkout was cloned on the same feature branch using the shell command's
network permission; the earlier planning mirror was preserved. GitHub integration
access worked independently. JDK/SDK/cache/proxy setup was outside Git; no
local.properties, SDK path, credential, private database or build output committed.

Java21 runtime/embedded compiler module is present; a javac launcher is absent.
Compatible Android35 SDK/platform-tools/build-tools35.0.0 and pinned19.0
command-line tools were installed. The first newer CLI package required a
read-only user bin directory, so the existing-compatible19.0 tools were used.
Wrapper8.11.1 checksum/download succeeded after Java proxy configuration.
Actual `./gradlew --no-daemon --console=plain compileDebugKotlin` reached KSP but
failed toolchain JAVA_COMPILER capability. Full-JDK download attempts returned403.
A later local launcher experiment could not start because the exec transport
disconnected. No successful local Android build is claimed; Actions supplied a
complete JDK17/compatible SDK and performed the actual successful builds above.

Both pinned Java fixture verifiers and all5 Python checks also passed locally.
XML/resource checks found542 valid string references with no duplicate/missing
strings. Original attachment/material/asset hashes match. Diff whitespace check
passed; wrapper remains Linux executable0755. Runtime/build/manifest/workflows
match the tested commit after the documentation-only follow-up.

## Artifacts and signing

- [Debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44395871402/artifacts/14470602646)
  (`bulgariantrainer-debug`), expires2026-12-02. Extract `app-debug.apk`.
- [JUnit/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/44395871402/artifacts/14472216528).
- Extracted debug APK SHA-256:
  `f8a604d398ad2c404e820600d8a2ad9b766994571bd4d8fffcf0eefa2c36cfad`.
- Debug certificate SHA-256:
  `9cac6902222704c303ad447f32ab36a95de90742b74bd7be593517b8f3d9f0dc`.
- Unsigned release SHA-256:
  `3518b4a9fff04c85c378233c4ed0a19ab1a3f8e33889eeac01b2c56ad7300149`.

The downloadable file is an installable **debug APK**, not a verified release
signed with the owner's persistent key. Existing release signing is unchanged;
no key was generated/replaced, no secrets inspected/exposed and no persistent-key
release run claimed. Hosted debug keys may differ between runs.

Before an update, save a full manual backup in the existing app. In-place updates
need the same applicationId/signing certificate and a higher versionCode. If the
debug certificate differs, preserve the existing installation/data and use the
persistent-key workflow for an update; do not uninstall valuable data merely to
bypass a signature mismatch. Android8/API26+ is required. For a matching/first
installation, extract the ZIP, open the APK and permit installation from that
chosen file app if Android prompts.

## Physical acceptance still required

No instrumentation or physical-device test was run. No emulator/androidTest
runner is configured/exposed; adb could not initialize its read-only home during
device enumeration, so no successful device listing is claimed.
Robolectric/native SQLite/Compose are JVM verification, not a device claim.

Still check on a real phone: system providers/file selection/cancellation and
document creation; Bulgarian/Russian keyboard and IME; editing/rotation/large
fonts/small screens/TalkBack; explicit starter preview and duplicate import;
airplane-mode local files/management; backup/restore on-device; and a same-key
in-place update from the installed older database with data preserved.
Aorist typed/choice practice, new schedules/statistics and audio policy belong
to the next stage; no such learning results are fabricated here.

Open **Главная → Аорист → Просмотреть стартовый набор** (or choose local JSON),
review/select, then explicitly confirm. Management and content export are
available in that section. The Android plan now records the resolved attachment
audit and separates current backupv4/schema10 from future practice's next version.

---

# Final aspect integration and verification — 2026-11-02

Starting target: `codex/android-foundation-parity` at
`2c8abdf798b64aadfb2e8af6329ddffb97b31f53`. The working checkout was clean;
existing content management/import/export, typed practice, TTS, Room9 and full
backupv3 were retained. No Android/ancestor AGENTS.md is present. Web AGENTS and
actual statistics service/repository/integration test source were read at
`be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a`; no web files were modified.

## Completed changes

- Separate read-only SQLite/Room aggregates/repository/ViewModel/Compose screen
  under Видовые пары → Статистика видовых пар. Answered=CORRECT+INCORRECT;
  correct/incorrect/revealed distinct; skipped excluded; due counts distinct
  active pairs, with per-direction due details and optional namespace. Saved
  history includes archived/active/completed/abandoned items. Same injectable
  device Clock, one consistent read transaction, minute/resume/manual/Room refresh.
- Existing mode statistics/DAOs/review algorithm unchanged. Real-record tests
  seed old-mode attempts and verify that aspect results never change old totals.
  Error/retry preserves last confirmed scoped counts rather than fabricated zeros.
- Full-backupv3/schema9 already includes all29 tables/19sequences, aspect content/
  metadata/examples/accepted answers, sessions/settings/snapshots/raw attempts,
  independent progress and schedules. This exact compatible serialized format
  remains; no unnecessary schema/format bump or destructive fallback.
- Validated runtime previews now retain original v1/v2 source version and show
  explicit replacement/data-loss warnings in preview and confirmation dialog.
  v1 removes current aspects/history; v2 uses its content but removes current
  aspect-practice history; neither silently merges/retains newer local records.
  Original supported checksums/table/column contracts are validated before staged
  expansion. Unsupported future/relabelled/extra data is rejected before writes.
- Consistent logical Room/WAL snapshot, isolated complete prepare validation,
  frozen preview, explicit consent, ID/FK/high-water preservation and transactional
  rollback remain. New tests cover100entries/reimport/content round-trip, complete
  aspect graphs/progress/settings/metadata/examples/restore/reopen, old formats,
  malformed/future files, late schedule-insert rollback and concurrent WAL writes.
- Removed10 obsolete label strings reported by previous lint. Runtime dependency,
  SDK/AGP/Gradle/JDK versions and applicationId are preserved. Candidate0.5.0/code6,
  greater than starting code5. No private key, credential, SDK path, local.properties,
  APK, database or build output committed. ASPECT_INTEGRATION.md is the current
  contract and import/practice/device checklist.

## Access and checks actually executed locally

| Capability | Actual observation |
| --- | --- |
| GitHub integration | Authenticated target branch/PR and actual pinned web files accessible; target-only source writes/hosted checks available. |
| Local checkout | Existing target checkout preserved; branch and baseline SHA above. No clone attempted. |
| Shell network | Wrapper download failed with `java.net.SocketException: Operation not permitted`; not a GitHub-authentication failure. No repeated shell download attempts. |
| Local Android capability | Java21 available; adb/sdkmanager/emulator absent; no Android device or instrumentation runner/sources available. Hosted Actions supplies JDK17/SDK35/build-tools35.0.0. |

Actual local commands/results:

- `GRADLE_USER_HOME=/workspace/.gradle ./gradlew --offline --no-daemon --console=plain testDebugUnitTest`:
  wrapper tried distribution download before Gradle received --offline; socket
  denied. **No local Gradle test/lint/APK task executed.**
- `python3 parity/verify_aspect_parity.py`: PASS14 actual Java normalizations/
  28planner objectives.
- `python3 parity/verify_web_parity.py`: PASS21 scheduler histories/20statistics
  assertions. `python3 -m unittest discover -s scripts -p 'test_*.py' -v`:5 passed.
- XML/reference validation:487strings, all source/test references resolve, no
  duplicate names. `git diff --check` passed; gradlew remains0755.
- Git comparison: all schemas, old StatisticsRepository/StatisticsDao, scheduler,
  release workflow and Android manifest are unchanged from the baseline. New DAO
  projections do not alter Room9 entity/schema contracts.

## Executed hosted verification history

Initial candidate723ff2e8896cd2c176d9d5a899146325dde1fd73,
[run41507921769](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41507921769):
325tests executed,324passed,1new failure-injection test timed out. All requested
migration/import/practice/backup/statistics cases passed. Closing Room did not
reliably simulate a failing query. Replaced that test action with temporary table
unavailability, verified last-good counts, restored the table and explicitly
retried. No production query/validation assertion was weakened. APK/lint steps
were skipped in the failed run; it is not passing-build evidence.

## Final verified candidate — SUCCESS

Tested head **dce74762dbd8b6192090e9949c583ad8e0c8a452**,
[Actions run41508990852](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41508990852).

| Command/check actually executed on hosted runner | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | PASS:21 scheduler histories/20 statistics assertions |
| `python3 parity/verify_aspect_parity.py` | PASS:14 normalizations/28 planner objectives from frozen actual Java |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | PASS:5 tests |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | PASS:**325 tests,0 failures/errors/skipped** |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | PASS:installable debug APK0.5.0/code6 |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | PASS:0 errors/fatals;14 existing target/dependency warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | PASS:actual applicationId/versionCode/versionName/API/permissions/debug signature |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | PASS:unsigned release build;lint0 errors/fatals,14 warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | PASS:unsigned contract, not an installable signed release |
| Committed Room schema guard | PASS:all compiler schemas1–9 match |

All311 previous methods remain, plus14 new (4 AspectStatisticsRepositoryTest,
7 AspectBackupIntegrationTest,2 AspectStatisticsViewModelTest,1 Compose legacy
warning test). Existing navigation test now visits the statistics route. The11
Compose tests and all legacy learning-mode/migration tests passed. Source-only
web inspection/parity harness execution is not a Spring/Maven/server/browser run.

Verification requested for this integration, actually executed:

- Non-destructive schema7→9/content and schema8→9/practice migration fixtures,
  legacy mode migration/history tests and exported schema contracts.
- All100 entries, repeated import without duplicate IDs/content, canonical
  import/export round-trip including metadata/approved answers/examples; no
  progress in content exports and no progress overwrite on reimport.
- Fullv3 round-trip of100pairs/29tables/19sequences, metadata/examples/source
  context, archive/version data, confirmed session settings, queues/snapshots/raw
  correct/incorrect/revealed outcomes, attempts/progress/schedules and preferences.
  Physical SQLite close/reopen and exact snapshot/content/statistics equality.
- Original v1/v2 version/checksum handling and explicit empty-aspect/empty-practice
  replacement; unsupported future fields/version/schema, relabelled v3 tables,
  malformed snapshots/FKs and checksum tampering leave live data intact.
- Late aspect-schedule insert failure rolls back every prior deletion/insertion,
  including settings/sequences. WAL snapshot waits for a complete related write
  and validates both content and its hash from the committed state.
- Forward/reverse/mixed planning and persisted directions/order; alternatives,
  NFC/stress/case/whitespace, particles се/си and distinct и/й/ѝ; reveal cannot
  receive later correct credit; retries/races create one attempt/schedule update.
- Saved sessions/feedback/Next/status after Room reopening, edited-content
  snapshots, independent pair/direction schedules and unchanged old-mode metrics.
- Actual web statistics fixture:4answered/3correct/1incorrect/1revealed/
  1due pair/2due directions; archive affects due only, namespaces isolate counts,
  exact due boundaries/backward clock corrections and last-good/error/retry UI.
- Fake-TTS/Compose/keyboard-action/large-font/hidden-semantics/native Back/
  confirmation cases from the existing feature remain passing.

## APK, installation and signing status

- [Verified build run](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41508990852).
- [Download debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41508990852/artifacts/13171838505),
  `bulgariantrainer-debug`, expires2026-11-16.
- [JUnit/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41508990852/artifacts/13171044852),
  `android-storage-test-reports`, expires2026-11-16.
- Extracted app-debug.apk SHA-256:
  `a6c9674e26406f8a4a5095e680eb5abb6ebde736c0ce7a29d39330e0408665ac`.
- Debug certificate SHA-256:
  `6ec43afcdf98791266dab69a38cae5b0f01f15b0ceb1698976390e435d9c6a58`.

Sign into GitHub if required, download/extract the artifact and open
app-debug.apk on Android8/API26+. Save a verified **full JSON backup** of the
existing app before any update/signature change. In-place updates require the
same applicationId, same certificate and higher versionCode. Hosted debug keys
may differ; do not uninstall valuable data merely to bypass a signature mismatch.

The existing Personal signed release workflow is preserved, but **no persistent-key
signed release was produced or verified**. The actual read of
`.github/workflows/release.yml` on default main returned404; it exists only on the
unmerged feature branch. GitHub requires a workflow_dispatch workflow on default
before manual dispatch. The integration has no workflow-dispatch command and
cannot inspect owner Secrets. These are not evidence that credentials are missing;
no replacement key, keytool/signing command or secret read was attempted.
RELEASE_SIGNING.md documents the owner setup/review prerequisite and existing
four Secrets plus public fingerprint variable. No merge was performed.
Unsigned release and debug success are separate from a verified signed release.

## How to use and device limits

Главная → Видовые пары → select JSON or Предпросмотр набора из100пар → inspect/
select → confirm. Then Практика → settings (fresh stage1, explicit stage2/3,
direction/size/topic/queue) → start or resume → answer/reveal → Дальше. The same
section opens separate statistics. Главная → Полный бэкап и восстановление saves
or validates/previews/confirms full replacement; aspect JSON is content only.

No connected device/emulator/adb/instrumentation runner is available. **No
instrumentation, real TalkBack/IME/airplane-mode/voice-quality/rotation/process-kill
or same-key update install was executed.** Follow ASPECT_INTEGRATION.md and
ASPECT_UI_ANDROID.md for local SAF providers, airplane mode after import, real
process recovery and duplicate taps, separate due queues/clock changes, full
restore/confirmation, keyboard/fonts/insets/accessibility, missing/local Bulgarian
voices and update data preservation. Unsubmitted drafts depend on Android saved
state and are not guaranteed across force-stop. Data/WAL reopening/fake adapters/
Robolectric are narrower evidence, not a physical-device pass.

Final documentation follow-up changes no app/resources/build/workflow/tests/
fixtures/schemas/version files from the tested candidate. PR remains unmerged;
main and web are unchanged. Earlier reports below are historical.

---

# Native Compose aspect interface — 2026-11-02

Target baseline: existing `codex/android-foundation-parity` checkout at
`ed5031924e69458078074fefa6fd075bba2255c1`, with management/import/export,
Room9 durable practice, schedules and backupv3 already implemented. No target
AGENTS.md is tracked or present in checked ancestors. Read-only web AGENTS and
actual browser source were inspected at
`be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a`:
`src/main/resources/static/aspect-pairs.html`, `static/js/aspect-practice.js`,
`aspect-management.js`, `aspect-import.js`. The original missing guide remains
unavailable. No web changes/default-branch merge were performed.

## Implemented UI

- Existing Russian Material3 theme and app architecture retained. The section
  remains under Главная; the same five bottom destinations are preserved and
  hidden inside aspect routes. Labelled Back/help routes, saved practice nav entry,
  explicit editor discard, preview cancellation, no implicit session abandonment.
- Search/IME Search, expandable namespace/topic/stage/relation/archive filters,
  reset,25-row pages, view/create/edit/archive/restore, valid-page recovery.
  Forms support multiline accepted arrays, field errors, stage/relation choices,
  optional examples and advanced stable identity/source fields.
- Native JSON preview counts/selections/errors, expandable before/after fields and
  separate confirmation dialog; existing SAF/ContentResolver transactional import
  and content-only export retained. Success notices no longer appear as errors.
- Source Bulgarian and Russian meaning combined; requested aspect explicitly names
  the target Russian meaning, including contextual «поговорить». Conditional
  feedback displays original answer, both forms/translations, accepted alternatives,
  notes and structured examples; explicit Дальше, durable resume/results/mistakes.
- Hidden target/alternatives/notes/examples are not composed before feedback, so
  no corresponding visible/semantics/audio nodes exist. Polite feedback regions,
  headings, labelled48dp checkbox rows, IME Done, busy/double-action guards,
  SavedStateHandle drafts, scroll/IME insets and large-font wrapping.
- Existing local Bulgarian TTS reused: explicit normal/slow source immediately;
  approved target alternatives after submission/reveal only. Never speaks wrong
  learner input. Route/question changes stop playback; missing voices disable
  only audio. This user-requested native extension is absent from the pinned web
  aspect browser. Shared audio buttons wrap rather than overflow narrow rows.
- Native help explains aspect/dictionary forms/се/си/context/stages and offline/
  reveal/voice limits, without revealing a live Bulgarian target/example.

ApplicationId preserved. Candidate0.4.1/code5. Room9/schema files/full-backupv3,
content JSONv1, scheduler and learning rules unchanged. Only BOM-managed test UI
artifacts were added for actual Compose tests; runtime dependency versions were
not upgraded. No WebView/backend/account/sync/automatic import/AI was added.
ASPECT_UI_ANDROID.md maps source, behavior and repeatable device checks.

## Access/build capabilities and local checks

- Authenticated GitHub integration reads both repositories and writes only the
  target feature branch; local target checkout exists and is preserved.
- Cloud runtime reports running/connected with enforced unrestricted HTTP policy,
  but actual Gradle wrapper socket creation is denied. This is independent from
  GitHub authentication. No repeated blocked shell download attempts were made.
- `GRADLE_USER_HOME=/workspace/.gradle ./gradlew --offline --no-daemon --console=plain testDebugUnitTest`
  failed at wrapper download with `java.net.SocketException: Operation not permitted`;
  the wrapper needs a distribution before Gradle can receive --offline.
  **No Gradle task/JVM test/APK/lint ran locally.**
- Java21 compiler module is available; adb, sdkmanager, emulator and kotlinc are
  absent. Hosted Actions provides the compatible JDK17/Android35 build environment.
- `python3 parity/verify_aspect_parity.py`: PASS14 normalizations/28 planner
  objectives from actual frozen Java21 source.
- `python3 parity/verify_web_parity.py`: PASS21 scheduler histories/20 statistics
  assertions. `python3 -m unittest discover -s scripts -p 'test_*.py' -v`:5 passed.
- XML/resource diagnostics:481strings, all references resolve/no duplicate names.
  `git diff --check` passed. Schema/migration files remain unchanged.

## Hosted verification history

Run41497868592/head4eed757: new test syntax failed KSP before tests
(`@Composable () -> Unit` spacing); no JVM tests/APK/lint executed. Fixed.
Run41499421279/headf6d2f05: test compilation found incorrect chaining after
Unit-returning performTextInput and a private application database reference in
new test cleanup. Removed private access and split IME calls. This run was later
cancelled/superseded. Run41499956359/head6d04b6b was superseded while the remaining
IME test fix was published. These runs are not successful-check claims.

Run41500228200/heade0c20e5 executed311 tests:307passed,4failed. Hidden-answer/
example semantics, contextual prompts, both directions, IME/busy/no-voice,
320dp/2x-font controls, fake-TTS learning isolation, Room/SavedState and old
suites passed. Three failures used performScrollTo on not-yet-composed lazy
children; tests were corrected to search the lazy list with scroll-to-node.
Run41501435443/headeee6f88 still executed311 with4failures: long-content lookup
improved, but asynchronous VM actions timed out because the test observed state
without driving Robolectric's paused Android Main Looper; a dashboard item also
needed lazy scroll-to-node. Test awaits now drain the paused looper and synchronize
Compose while waiting for actual Room work, retaining the original10s deadline
and all data assertions. No production query/evaluator behavior was weakened.
Run41502469552/head360af4d was cancelled before JVM tests executed when the
original dataset editorial-status warning was restored to preview and asserted
in the UI test. Superseded runs are not passing-build evidence.

## Final executed checks — SUCCESS

Tested feature head **40a7995c01f54d9a800f6fd6b50bd996210df806**,
[successful Actions run41502766949](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41502766949).

| Command/check actually executed | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | PASS:21 scheduler histories/20 statistics assertions |
| `python3 parity/verify_aspect_parity.py` | PASS:14 normalizations/28 planner objectives from pinned Java |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | PASS:5 tests |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | PASS:**311 tests,0 failures/errors/skipped**, including10 real Compose/Robolectric tests |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | PASS:APK0.4.1/code5 built |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | PASS:0 errors/fatals;24 warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | PASS:actual package/version/minAPI/permissions/debug signature |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | PASS:unsigned release built,lint0 errors/fatals;24 warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | PASS:unsigned contract; not an installable signed release |
| Room schema guard | PASS:committed compiler schemas1–9 unchanged |

The311 tests comprise295 previous methods and16 new:9 AspectComposeTest,
1 AspectNavigationComposeTest,3 AspectPronunciationTest,2 additional management
ViewModel tests and1 practice draft test. All passed. Actual new UI assertions:
source/requested Russian meaning/context, absent hidden target/examples in
unmerged semantics, approved alternatives after reveal, original incorrect text
never used for audio, normal/slow/replace/stop and missing-voice behavior with fake
TTS, IME submission/busy controls,320dp/2x font controls/scrolling/checkbox state,
bilingual search/archive/restore, original dataset editorial warning and no writes
before import confirmation, multiline accepted-answer editing and Back discard,
help at1.8x font, real NavHost/bottom-bar visibility and programmatic system Back.
SavedStateHandle reconstruction and Room tests verify draft/data behavior; they
are not actual hardware Activity recreation/process-death acceptance.

Each lint has the14 prior target/dependency advisories plus10 UnusedResources
warnings for replaced labels: ap_source_meaning, ap_target_meaning,
ap_ask_perfective, ap_ask_imperfective, aspect_stage, aspect_provenance_kind,
aspect_filter, aspect_stage_filter, aspect_relation_filter, aspect_provenance.
These obsolete strings do not affect behavior; no suppressions or unrelated
SDK/dependency upgrades were introduced to hide warnings. Minor string cleanup
remains. No resource errors, accessibility lint errors or prohibited permissions
were reported. Git comparison also verified all production data/domain/backup/
scheduler/manifest/schema files unchanged from the previous checked-out baseline.

## APK and remaining device checks

- [Debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41502766949/artifacts/13169968041),
  `bulgariantrainer-debug`, expires2026-11-16.
- [JUnit/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41502766949/artifacts/13170731599),
  `android-storage-test-reports`, expires2026-11-16.
- Extracted app-debug.apk SHA-256:
  `81fd4372d13eb7e32a9b891f53af064ad03ec36a7350d065cd3d71ffe0ec6b2a`.
- Debug certificate SHA-256:
  `7def5661e5f78230567c021f12f05cd8f1dd1ec7e65dcc2d1b4975fbe1f5f6db`.

Sign into GitHub if needed → successful run → Artifacts → download/extract ZIP.
Open app-debug.apk on Android8/API26+ and allow installation for the chosen file
manager/browser when requested. Open Главная → Видовые пары, explicitly import or
create content, then Практика; Как заниматься is available from the Info button.
The actual debug APK identity/version/API/permissions/signature were verified.

Save a **full** JSON backup before updates/signature changes. Update in place
requires the same applicationId/signing key and a higher versionCode. Hosted
debug keys can differ, so this code5 APK is not guaranteed to update an older
cloud debug APK. Do not uninstall valuable data to bypass a signature mismatch.
Use the existing persistent-key workflow in RELEASE_SIGNING.md for personal
updates; no signing keys/passwords were created, read, committed or logged here.
A private-key release workflow was not run; unsigned build success is not signing.

**No physical device/emulator, instrumentation run, real TalkBack/IME session,
airplane-mode run, physical Bulgarian voice check, actual rotation/process kill
or signed-update/data-preservation install was performed. No pixel screenshot
comparison was performed.** Compose native-graphics/semantics tests and fake TTS
are narrower evidence. ASPECT_UI_ANDROID.md supplies the repeatable manual
checklist for all these, including keyboard Back, maximum fonts/insets, SAF
providers, missing/local voices, restored sessions and backups. Unsubmitted
input/editor drafts use platform saved state, not guaranteed force-stop storage.

The final documentation-only follow-up records these results; all app, resource,
workflow, build, test, fixture, schema and version files remain byte-identical to
the tested head. Existing PR remains unmerged; main and the web repository are
unchanged. Older reports below are historical.

---

# Typed aspect-pair practice increment — 2026-11-01

Target starting checkout: `codex/android-foundation-parity` at
`9b0d842620276b3f54eca63659e20aecadc3da03`. Existing management/import/export,
all older learning modes, scheduling, statistics, TTS and logical backup were
preserved. Read-only actual web source/AGENTS/tests/migrations/dataset were
inspected at `be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a`; no web files/refs
were modified. No Android AGENTS.md exists in the tracked tree or checked local
ancestors. Default `main` remains unchanged; the existing feature PR is not merged.

## Implementation

- Native Compose typed practice in both directions/mixed; stage1 fresh default,
  explicit advanced stages, size/topic/namespace and NEW/DUE/MIXED, no archive or
  duplicate padding. Shortage requires explicit shorter-session consent.
- Port of actual aspect bounded assignment planner; snapshots and appropriate
  accepted arrays; exact NFC-first normalization preserving и/й/ѝ and particles.
  Required mismatch text, no linguistic/fuzzy/AI judgement.
- Durable Room queues/order/directions/snapshots/raw outcomes/reveal/position/status,
  explicit Next/final feedback, early completion and mistake review. Atomic,
  idempotent answers/reveals/progress/shared-scheduler changes; exact replay and
  captured session/question IDs protect retries/double/stale actions.
- Reveal is terminal REVEALED: no independent success, streak0, retry24hours;
  excluded from typed accuracy. Separate pair/direction progress/schedules;
  old mode tables/global statistics and scheduler algorithm unchanged.
- Non-destructive8→9 migration, committed compiler schema29tables; all24 prior
  entity contracts independently compared unchanged. Full backupv3/schema9,
  19sequences, original v1/v2 staged compatibility, complete aspect graphs and
  counters validated before restore. Content JSON remains content-only.
- Candidate0.4.0/code4, applicationId and dependency versions unchanged. JDK21 is
  added only to CI's frozen-web-Java parity harness; Gradle/Android targets remain17.
  No keys, credentials, SDK files, APKs or local.properties committed.

See ASPECT_PRACTICE_ANDROID.md for source/rule mapping, tests, timing differences
and device checks; the plan remains historical. Separate aggregate aspect
statistics and aspect TTS are outside this increment. The original guide file
remains missing from both available web refs; no guide/linguistic certification.

## Access and local checks actually executed

| Capability | Actual result |
| --- | --- |
| GitHub integration | Authenticated reads of both repositories; target writes and Actions logs/artifacts work. |
| Local checkout | Target hydrated from authenticated Git blobs after one failed clone; every blob/mode/tree and exact baseline commit verified. Target is a real local checkout. Web source inspected as actual pinned GitHub files, not a local web checkout or page summaries. |
| Shell networking | Clone failed connecting to proxy port8080; Gradle wrapper download failed with `java.net.SocketException: Operation not permitted`. Not an authorization failure; no repeated blocked download attempts. |
| Android build capability | Local Java21 compiler module works; SDK/adb/device/emulator and downloaded Gradle unavailable. Hosted Actions supplies JDK17, Android35/build-tools35.0.0 and wrapper Gradle8.11.1/AGP8.9.2. |

Local commands/results:

- `GRADLE_USER_HOME=/workspace/.gradle ./gradlew --no-daemon --console=plain testDebugUnitTest`:
  wrapper download socket denied; **no Gradle task executed locally**.
- `python3 parity/verify_web_parity.py`:21 actual scheduler histories and20
  statistics assertions verified.
- `python3 parity/verify_aspect_parity.py`: actual pinned Java methods executed;
  14 normalizations and28 planner objectives verified. Current aspect-web
  shared scheduler was also compared with the frozen older scheduler: only two
  AspectProgress delegation overloads were added; shared policy is unchanged.
- `python3 -m unittest discover -s scripts -p 'test_*.py' -v`:5 APK-contract
  Python tests passed; this does not verify a newly built APK by itself.
- `python3 /tmp/verify-aspect-migration.py`: Python SQLite migration DDL matches
  the Room compiler schema's columns/FKs/indexes for all29 tables. Initial
  diagnostic omitted optional `indices`; fixed diagnostic and reran successfully.
- XML/resource-reference validation:438strings, no missing references/duplicate
  names. `git diff --check` passed. `gradlew` remains Linux executable100755.

## Hosted checks

First run [41349568966](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41349568966),
head `30123169dd2123a8a2ffde42208dd6a9c6f79d53`: parity/Python checks passed;
main Kotlin compiled, new test compilation failed on `currentPosition` instead of
`position`. **Zero JVM tests and no APK/lint tasks executed.** Corrected the test.
The schema guard also required generated9.json; captured the actual KSP export,
verified unchanged prior24 contracts, committed it and reran on the updated head.

Final candidate `3475fbf574c2d9a65f7c2b1bdd8f783b77196532`:
[Actions run41349935032 — SUCCESS](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41349935032).
Actual executed commands and results:

| Command/check | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | PASS:21 scheduler histories,20 statistics assertions |
| `python3 parity/verify_aspect_parity.py` | PASS:14 normalizations,28 planner objectives from actual frozen Java21 source |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | PASS:5 tests |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | PASS:**295 tests;0 failures/errors/skipped** (276 previous +19 new) |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | PASS:debug APK built |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | PASS:0 errors/fatals;14 existing dependency/target advisories |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | PASS:identity/version/API/permissions/debug signature verified |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | PASS:unsigned release built;lint0 errors/fatals,14 existing advisories |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | PASS:unsigned contract/identity/version/permissions verified; not installable as a signed release |
| Exported Room schema guard | PASS:all schemas1–9 match committed compiler contracts |

New executed suites: AspectPlannerTest4, AspectPracticeRepositoryTest12,
AspectPracticeViewModelTest3. They cover both directions/approved alternatives,
required accepted/rejected forms, exact normalization, feasible balance/default
stage/archive/shortage, concurrent/replayed/stale actions, reveal failure scheduling,
independent directions/legacy isolation, raw snapshots after edits/Room reopen,
SQL-trigger rollback, fresh ViewModel recovery/frozen retry,8→9 migration,
active-session full backup, original-v2 restore, inconsistent backup rejection
and backward device-clock correction without erasing/reinterpreting timestamps.
The test reports contain every old and new suite. Lint advisories are retained,
not suppressed or addressed by unrelated dependency/target upgrades.

## APK, installation and remaining limits

- [Download debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41349935032/artifacts/13101382089),
  artifact `bulgariantrainer-debug`, expires2026-11-15.
- [Download JUnit/lint/Room reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41349935032/artifacts/13101207440),
  artifact `android-storage-test-reports`, expires2026-11-15.
- Extracted `app-debug.apk` SHA-256:
  `1fd3ac4a8fa1900459384e5d7649afa520e91cb7baba54bf7b9102413c3a9023`.
- Debug signing certificate SHA-256:
  `29051eaa362d7caa3f3100220209c80d03f4bedf07c18791f0df632ce32b8457`.

Sign into GitHub if required, open the successful run → Artifacts, download and
extract the ZIP, transfer/open `app-debug.apk` on Android8/API26+ and permit
installation for that file manager/browser when Android asks. Open Главная →
Видовые пары, explicitly import/create content, then Практика. Nothing imports
automatically. APK binaries/build outputs are artifacts, not Git-tracked files.

Make a **full** JSON backup before changing installed versions/signatures.
In-place update needs the same applicationId, the same signing certificate and a
higher versionCode; this candidate is0.4.0/code4. Different hosted runners can
create different debug keys, so successive debug APKs are not guaranteed updates.
Do not uninstall valuable data merely to bypass a signature mismatch. For regular
personal updates configure the existing persistent-key workflow as documented
in RELEASE_SIGNING.md. Its secrets/private signing/signed APK workflow were not
executed or verified here; unsigned release success is not release signing.

No emulator/physical device/adb is available, no androidTest runner is configured,
and **no instrumentation or physical-device checks were executed**. Follow
ASPECT_PRACTICE_ANDROID.md and PERSONAL_USE_CHECKLIST.md for actual force-stop
recovery, IME/rapid taps, navigation/rotation/small screens/TalkBack, local import
then airplane-mode practice, SAF backup/restore and same-key APK update/data
preservation. Room reopen/fake adapters do not prove Android process lifecycle,
keyboard, offline voice availability or pronunciation quality. Unsubmitted input
and unsaved setup drafts are not guaranteed force-stop durability.

The follow-up documentation commit records these actual results; application,
resources, tests, fixtures, schemas, version and workflows remain byte-for-byte
the tested candidate. Earlier reports below are historical, not newly rerun claims.

---

# Aspect-pair content storage/import increment — 2026-11-01

Target started at `3bdca012b2f4f53edfc1c4f9f0f6d69dc8512086`,
branch `codex/android-foundation-parity` (existing PR #1), not the README-only
default branch. Read-only web reference remains
`be6a91ff2ae06b8b0eae2461d8c7a8bf910ce57a`; its actual source/tests/migrations,
AGENTS and dataset from the preceding plan were used. Current web master merge
`2792dc3e4cb5d4762783140729e2c37ccac95567` contains that same tree.
No web files/refs or default branch were changed.

The managed execution environment is failed/pending and `exec_command: pwd`
returned **No usable execution environment is available** before running.
Status/diagnostics confirmed no usable runtime or retained network evidence.
This is not a socket-network denial and not missing GitHub authentication.
GitHub integration reads/writes and hosted Actions work; code was edited through
GitHub tree/commit tools on the existing feature branch. No local shell Gradle,
lint, build, instrumentation or device result is claimed.

## Implemented scope

- Dedicated Room dataset/pair/ordered-answer/import-receipt entities, DAO and
  repository. All learning fields/optional examples/root metadata/provenance are
  retained; stable namespace/external ID separate from internal IDs. Manual editor
  UUID persists in SavedStateHandle; identity cannot change on update.
- Native Главная → Видовые пары: viewing, manual creation/editing, archive/restore,
  bilingual/alternative search, exact filters and bounded25-row pagination;
  lifecycle-aware ViewModel state, loading/error/empty states and background DB work.
- Separate strict UTF-8/BOM aspect JSON v1 import via SAF/ContentResolver. Whole
  document validation, filename/path errors, read-only preview, ADD/UNCHANGED/
  UPDATE comparisons and explicit selection/confirmation. Changed content requires
  selection; malformed documents cannot partially save. No automatic import.
- One content transaction rechecks dataset/row versions and identity, commits
  selected writes plus UUID receipt, preserves ID/archive/old-mode data, rejects
  stale/changed confirmations and supports exact receipt replay after reopening.
- One-namespace content-only export validates the same format before provider
  writing; includes optional archive, approved arrays/examples/provenance/root
  metadata. Empty/over-limit exports fail clearly; no sessions/progress advertised.
  Per-pair source context and current root source definitions survive later imports;
  conflicts fail rather than silently dropping/renaming historical sources.
- Original100-pair material and explicit-preview asset both have exact reference
  Git blob **c29cd6d9aac696b37593a4b8d2f0f4f1443b80f4**;100 entries/212 accepted
  answers/16 paired examples, no independent linguistic proofreading claim.
- Additive Room7→8 migration creates only **four content tables** (24 total), not
  the plan's later practice tables. All20 existing exported entity contracts compare
  identical. Exact KSP schema8 identity **d95bf57821f3deaaa805685debd120c9** committed.
  No destructive fallback or rewrite of old content/history/settings/progress.
- Full backup v2/schema8 includes all24 tables/16 sequences. Legacy v1/schema7
  format/table/checksum is authenticated before isolated expansion/validation and
  confirmed transactional replacement. Corrupt new content/receipts fail in staging.
  Old-v1 restore contains no aspect content and replaces current data explicitly.
- AppId `com.danishbears.bulgariantrainer`, Kotlin/Compose/Room/dependency/tool
  versions unchanged; candidate versionCode **3**, versionName **0.3.0**.
  No new practice mode, aspect scheduling/statistics/TTS, backend/account/AI/sync.

Source map and operational limitations: ASPECT_PAIRS_ANDROID.md.
ANDROID_ASPECT_PAIRS_PLAN.md now marks this partial storage implementation
separately from its future practice/progress proposal.

## Actual CI executions and corrections

1. `4039a44e720f1a3a634005af4e8fb3664a888a40`,
   [run41334326752](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41334326752):
   main code/KSP compiled, test-source syntax failed; **zero JVM tests executed**,
   no APK/lint pass. Schema guard reported the newly generated8.json; captured exact
   output and compared every old entity contract before committing it.
2. `97988a7fc52c192e01b5c15b1964df8c06daa87e`,
   [run41334707696](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41334707696):
   failed test compilation on two missing test imports; **zero JVM tests executed**,
   APK/lint skipped. Committed schemas1–8 matched.
3. `ec50586256edcb9af6d93c038e979db2aba3f591`,
   [run41335363074](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41335363074):
   confirmed successful run. **276 JVM tests,
   zero failures/errors/skipped**; debug/unsigned-release assembly, both lints, APK
   identity/permission/signature checks and schemas1–8 passed. Times:2m24s JVM,
   40s debug,50s debug lint,1m52s release/lint. Both variants had zero errors and
   14 pre-existing SDK/dependency advisories, without suppression.
4. Final candidate `9f2a320ca706c327cbebc3c30f5b8738524b609a` adds stricter
   restored-receipt/source/example validation and its negative cases.
   [Successful run41336164726](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41336164726),
   job124936333305, exact head SHA above: GitHub API confirmed completed/success.

| Actually executed final command/check | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 pinned Java scheduler histories and20 web statistics assertions passed |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | Five APK contract tests passed |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | **276 tests, zero failures/errors/skipped**, BUILD SUCCESSFUL in2m57s |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in1m5s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in1m20s; zero fatal/errors,14 advisories |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | Actual ZIP, identity/version/minSdk/debuggable/permissions/signature passed |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | BUILD SUCCESSFUL in2m57s; zero fatal/errors,14 advisories |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | Valid unsigned release structure/identity/permission contract; not installable or release-signed |
| Committed Room schema guard | Exports1–8 match committed files |

All257 prior tests and19 new test methods passed. The new negative cases also
reject malformed restored receipts and control characters in examples. Both lint
variants retain only OldTargetApi(1) and GradleDependency(13), without suppression
or unrelated upgrades. APK reports appId `com.danishbears.bulgariantrainer`,
versionCode3/name0.3.0/minSdk26; no INTERNET or broad-storage permissions.
Wrapper mode100755 and all original build/manifest/toolchain blobs are unchanged.

[Debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41336164726/artifacts/13095218180):
artifact13095218180,11104176bytes, expires2026-11-15T18:29:44Z.
Extract `app-debug.apk` and install on Android8/API26+, or use `adb install -r`
when the installed signature matches. **Extracted APK SHA-256:**
`ccce0213c977eef2df886b235a4fd2ca68c6d8cc897892e7b76405baf204d9b7`.
Archive/ZIP digest (different from APK):
`b6d8b2e455a858a2000d425a4839eed4f8e83f0342b22e1b5275c89615360ac8`.

[JUnit/HTML/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/41336164726/artifacts/13095303189):
artifact13095303189,181507bytes, expires2026-11-15T18:29:43Z.
Sign in to GitHub if needed. Save trusted artifacts before expiry.

Debug certificate SHA-256:
`b30491eb812ec4a31fb5cfe67d67d03f00878654b9adacdb8ce50b79da7c5842`;
the preceding hosted run used a different debug certificate. Before a signature
transition, save/retain a verified full JSON backup; uninstalling erases local
app-private data. For repeatable in-place updates keep applicationId, the same
persistent release key and a greater versionCode; see RELEASE_SIGNING.md.
No physical signed update or release-signing success is implied.

Final follow-up changes only this report and ASPECT_PAIRS_ANDROID.md verification
notes, skips redundant CI, and is compared against the tested source/tree.
No APK/SDK/build output/credentials/private database/local.properties is tracked.

Coverage includes actual data round-trip/reimport, explicit updates/archive/IDs,
search/filter/pages/namespaces, stale previews, concurrent exactly-once confirm,
durable receipt retry, malformed/unsupported/UTF-8/duplicate-key files,
transaction rollback, sources retained across imports, schema7 upgrade comparing
all20 legacy tables/high-water marks and resuming existing modes, v2 round-trip,
authenticated v1 restore, stable editor UUID, ContentResolver preview/export and
lost preview. Existing257 tests remain in the full suite; nineteen new test methods
extend coverage (many have multiple input cases).

No emulator/device was available. Actual SAF dialogs/providers/cancellation,
keyboard/rotation/small screens/TalkBack, process force-stop, airplane mode and
same-key APK-to-APK data preservation remain the manual checks in
ASPECT_PAIRS_ANDROID.md. Mock ContentResolver/reopened native SQLite tests are not
physical-device acceptance. Release signing has not run and no new credentials
were generated; existing persistent-key setup requirements remain.

---

# Personal offline-use and release preparation — 2026-10-20

Starting target checkout: `codex/android-foundation-parity` at
`2de34df10c84e4255cc2e91b6a54e398500c5674`, clean and matching existing PR #1.
Existing work was preserved. Reference checkout/remote: `master` at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`, read-only and unchanged. GitHub API
confirmed access and pull/push permissions to both repositories. Existing local
checkouts were reused; no clone, project recreation or web modification occurred.
No target/nested/ancestor AGENTS.md exists; reference AGENTS.md was read.

Reviewed WEB_PARITY.md and actual Android repositories, DAOs, session ViewModels,
UI/document/TTS flows, migration tests and both existing workflows, against actual
web normalizer, typing planner, scheduler, imports, statistics and pronunciation
source/tests. Frozen fixture copies match all eight pinned source hashes. The
bundled sentence CSV is byte-exact to the reference: 100 data rows, 20 alternatives,
actual header `id,russian,bulgarian,alternativeTranslations,grammaticalExplanation,difficulty,topic`.

### Existing functionality retained

Vocabulary/accepted translations/metadata/archive, real counts and bilingual paged
search; controlled TXT/CSV and sentence CSV/JSON import/export; durable flashcards,
bidirectional typing and Russian→Bulgarian sentences with explicit self-assessment;
four independent review schedules; real-record statistics; local Bulgarian TTS
visibility/cancellation; manual full backup and validated transactional restore,
including history, IDs/sequences, schedules and training defaults. No mode or
unrelated redesign was added. Learning algorithms, applicationId and Room v7
schema are unchanged; no migration or destructive fallback was introduced.

### Changes and defects addressed

- Corrected stale parity/README/source-comment statements that still called
  scheduling and pronunciation deferred. Current overview and the detailed
  acceptance matrix separate implemented behavior from unexecuted device checks.
- Fixed lint's Android 12+ data-extraction policy gap: explicit all-domain
  cloud/device-transfer exclusions plus legacy backup rules supplement
  `allowBackup=false`. Manual JSON backup and in-place update data remain intact.
  Removed the unused foundation welcome resource reported by lint.
- Increased application version from code 1/0.1.0 to **code 2/0.2.0** in committed
  `version.properties`; preserved `com.danishbears.bulgariantrainer` and established
  Kotlin/Compose/Room/tool versions. Every future distributed update must increment
  code above installed versions and retain the same key/applicationId.
- Added conditional environment-based release signing with no embedded credentials,
  no debug-key fallback and a failure for partially supplied configuration.
- Added **Personal signed release** workflow: JDK17/SDK35, tests/lint before private
  key decoding, one owner-supplied persistent key, runner-temporary private file,
  no uploaded Gradle cache or configuration cache, cleanup, final signature/certificate check and
  a downloadable verified signed-APK artifact only after success.
- Extended baseline CI to build/lint unsigned release as well as debug, and verify
  actual APK manifest ID/version/minSdk/debuggable flags, permission scope, ZIP
  integrity and debug signature. Unsigned release is not an installable artifact.
- Added five Python APK contract tests and additional secret/key ignore patterns.
  RELEASE_SIGNING.md documents exactly four Secrets, a pinned public certificate
  variable, interactive key generation and encrypted backup, Actions/downloads,
  safe install/update and debug→release full-backup transition.

### Access and local execution

| Capability | Actual observation |
| --- | --- |
| GitHub integration | Both repositories accessible; target feature-branch commits/PR CI usable |
| Local source | Both exact checkouts present; reference remains clean |
| Shell networking | Gradle distribution download fails with `java.net.SocketException: Operation not permitted`; no repeated network retry |
| Local Android | Java 21.0.12.1 available (compiler module supports parity harness); no SDK, sdkmanager, adb, emulator or system Gradle found |
| Hosted Android | Existing GitHub Actions uses compatible JDK17, wrapper8.11.1, AGP8.9.2, Kotlin2.1.20, SDK/build-tools35 |

Actual local commands/results:

- `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest lintDebug assembleDebug`:
  stopped before bootstrap because default `/home/agent/.gradle` is not writable.
- Same command with `GRADLE_USER_HOME=/workspace/.gradle`: stopped downloading
  Gradle8.11.1 with the socket denial above. **No local Android task executed**;
  no Gradle test, lint or build pass is inferred from either attempt.
- `python3 parity/verify_web_parity.py`: passed 21 Java scheduler histories and
  20 assertions from actual pinned statistics test source.
- `node /workspace/bulgariantrainer/src/test/js/pronunciation.test.mjs`:
  nine named tests passed; mocked/browser-rule tests do not prove device voices.
- `python3 -m unittest discover -s scripts -p 'test_*.py' -v`: five tests passed.
- All workflow YAML parsed; each run script passed `bash -n`; inline Python parsed.
- Executed the release configuration-check script with an intentionally empty
  local signing environment: exit1, all missing names clearly reported, no key
  generated. This is a fail-closed smoke check, **not inspection of GitHub Secrets**.
- `git diff --check`, tracked-file guards and source XML checks passed. No app
  network/storage permissions; no committed APK/key/database/local.properties.
  Wrapper remains Git mode100755; Room schemas1–7 unchanged from starting revision.

### Hosted execution

First revision `b72520bda36a4f73935655b5b6a861b18f889503`,
[run39384195292](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39384195292),
failed before tests at Gradle Kotlin script configuration (47s): `java.util`
resolved through the Gradle `java` extension. Fixed with explicit
`import java.util.Properties`. **Zero JVM tests ran** and APK/lint steps were
skipped in that run. Also made signature-verification failure stop the signing
step explicitly before artifact upload, independent of shell pipeline defaults.

Corrected revision `3f1d68f234d292bf7e5e701eecb20d92fd24a404`,
[run39384458911](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39384458911):
**passed**: 257 JVM tests, no failures/errors/skips; `assembleDebug`, `lintDebug`,
`assembleRelease lintRelease`, debug APK signature/manifest checks and unsigned
release checks passed. Actual times: JVM3m1s, debug1m3s, debug lint1m14s,
release build/lint2m44s. Lint had zero errors and 16 warnings per variant, including
DataExtractionRules and UnusedResources. Those two prompted the narrow fixes above;
the remaining SDK/dependency-update advice does not justify an unrelated toolchain
upgrade in this personal-use task. No warning was suppressed.

Final candidate `5f60a34201aa73fc2ef4f8ca86f5d29df9374fe1`,
[run39385597476](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39385597476):
GitHub API confirmed `status=completed`, `conclusion=success`, exact head SHA
above, job `118504561095`. This is the tested application/build/workflow revision.

| Actual final command/check | Result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 Java histories and 20 web statistics assertions passed |
| `python3 -m unittest discover -s scripts -p 'test_*.py' -v` | Five APK contract tests passed |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | **257 tests, zero failures/errors/skipped**, BUILD SUCCESSFUL, 2m51s |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL, 58s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL, 1m11s; zero fatal/errors, 14 warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/debug/app-debug.apk --signing debug` | ZIP/manifest/version/minSdk/permissions/debug signature verified |
| `./gradlew --no-daemon --stacktrace --console=plain assembleRelease lintRelease` | BUILD SUCCESSFUL, 2m25s; zero fatal/errors, 14 release warnings |
| `python3 scripts/verify_apk.py app/build/outputs/apk/release/app-release-unsigned.apk --signing unsigned` | Unsigned release structure/identity/permissions verified; **not installable, not release signing** |
| Room export contract | Compiler exports match committed schemas1–7 |

The 14 warnings per variant are **OldTargetApi (1)** and **GradleDependency (13)**:
the pinned API35/AndroidX dependency set has newer available versions. They are
reported without suppression; unrelated version upgrades were intentionally not
introduced. DataExtractionRules and UnusedResources are resolved. Explicit backup
exclusions are XML-checked and accepted by build/lint; actual OEM backup/transfer
behavior remains a device check.

Both final APK checks report applicationId `com.danishbears.bulgariantrainer`,
versionCode **2**, versionName **0.2.0**, minSdk **26**; expected debuggability and
no INTERNET/MANAGE_EXTERNAL_STORAGE/READ_EXTERNAL_STORAGE/WRITE_EXTERNAL_STORAGE.
Extracted debug APK SHA-256:
`c6fd6d30168177a1ff423922fb9c7b1c8d4ada8270324b803bfa5d2f2b02b2c7`.
Its public debug certificate SHA-256 is
`28e2dcfa07e051ba966668c524fbf672a53f883943262af359cab19e5f33e46b`.
This differs from the previous run's debug certificate, demonstrating why cloud
debug builds are not a persistent-key update channel.

[Download final debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39385597476/artifacts/12247542044):
artifact **12247542044**, 10950790 bytes, expires **2026-11-03T07:25:47Z**.
Extract **app-debug.apk** and open it on Android8/API26+ (allow installation for
your file manager if asked), or use `adb install -r app-debug.apk`.
ZIP digest `41fb5347edfb10101e2bb94f2a426df2e4c4b0fbc0212b972808eb4806766ae7`
is the artifact archive hash, not the extracted APK hash above.
[JUnit/HTML/debug-and-release-lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39385597476/artifacts/12248025515):
artifact **12248025515**, 172678 bytes, expires **2026-11-03T07:25:46Z**.
Sign in to GitHub if required; artifacts expire, so keep a trusted local copy or
run a new build. ANDROID_BUILDS.md and RELEASE_SIGNING.md explain extraction,
installation, signature conflicts, full-backup transition and data-preserving updates.

The follow-up commit contains only BUILD_REPORT.md/WEB_PARITY.md documentation
and skips redundant CI. Application, resources, workflows, scripts, version and
build files are compared unchanged against the tested revision above.

### Remaining acceptance and signing status

No physical device/emulator is available; instrumentation and actual process
termination/rotation/IME/small-screen/airplane-mode/TTS-quality/update-install
checks were **not executed**. JVM native-SQLite reopen, concurrency and migration
coverage is distinct from those checks. Use PERSONAL_USE_CHECKLIST.md for the
feature-by-feature evidence map and reproducible device steps, including all
training modes, imports, duplicate actions, statistics and full backup/restore.
No large-history memory/low-storage or cloud document-provider stress acceptance
was performed. Backup remains bounded JSONv1/schema7 (32MiB/250000rows), not sync.

**Release signing is incomplete/unverified.** No release credentials were created,
read or supplied; available GitHub tools cannot inspect repository Secrets.
Personal signed release has not been dispatched and no release-key-signed APK
is claimed. Set four Secrets `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`,
`ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`, plus the public Actions variable
`ANDROID_SIGNING_CERT_SHA256`, following RELEASE_SIGNING.md. The workflow must
exist on main before manual dispatch becomes available. Existing PR #1 remains
open/unmerged; main is still the README baseline. A successful signed workflow
and real same-key, higher-version device update remain necessary.

Known web differences: standalone device Room storage/clock and UTC boundaries;
local Bulgarian voices only; no inferred sentence-word links; temporary unconfirmed
previews; stricter validation and serialized local mutations; explicit optional
sentence-difficulty export preflight; Android-only full JSON backup. Actual scoped
web typing imbalance is retained/displayed, with 15+15 only for unconstrained
eligibility. No backend/account/AI/generation/automatic import/sync is introduced.
See WEB_PARITY.md and PERSONAL_USE_CHECKLIST.md for exact rules and source/test map.

---

# Manual full backup increment — 2026-10-20

Target branch `codex/android-foundation-parity` started clean at
`a7ac0078bfacf2295b2896978ad436f076307954`, matching existing PR #1 through GitHub
integration. Read-only web `master` remains
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`. Existing checkouts reused and previous
work retained. No Android/nested/ancestor AGENTS.md exists; web Java instructions
were read and apply only to that read-only source. No reference files changed.

Inspected all Room tables, session repositories, SavedStateHandle defaults, SAF
flows, workflow and last successful TTS report (223 tests). Added a separate v1
full JSON snapshot/validation/confirmed transactional replacement flow. Room v7
adds only durable training defaults. No applicationId, Kotlin/Compose, toolchain,
release signing, CSV format or network/storage permission change. No automatic sync.

Local checks executed: `git diff --check`, `sh -n gradlew`, Python XML/resource
validation (353 resolved strings) and static count **253 @Test methods** (not an
execution/pass). `python3 parity/verify_web_parity.py` actually passed: 21 pinned Java scheduler
histories and 20 literal statistics assertions verified. Inspection initially requested a nonexistent
Entities.kt before reading actual VocabularyEntities.kt; no source was invented.

Runtime `java -version` reports 21.0.12.1; no javac executable, gradle, sdkmanager
or adb is on PATH. The compiler module remains available to the parity harness.
No local Android build is claimed. Previously socket-denied shell network access
was not retried; GitHub integration is independently usable. Managed environment
started pending then became ready; its current HTTP policy readiness was unknown,
not assumed enforced. Android validation uses existing hosted JDK17/SDK35 CI.

### First hosted execution and actual schema capture

Implementation `82687ebdc95593cfd0e0a779453943387a860a3e`,
[run 39380448606](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39380448606),
job `118488123915`, compiled successfully and ran
`./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest`:
**253 tests, two failures, zero errors/skipped**, BUILD FAILED in 2m 29s.
All 223 prior tests passed. The two new failing cases were the full four-mode
round-trip and pending-sentence file reopen. Their traces identify the validator's
`position >= 1` check: actual manual/import sentence alternatives use zero-based
positions. Corrected validation to accept nonnegative alternative positions while
keeping session questions one-based. No saved positions are rewritten.
`assembleDebug` and `lintDebug` were skipped by this failed run, not reported passed.

The pinned web guard passed. Schema guard verified versions 1–6, then failed
because newly generated 7.json was not yet committed. Captured the exact Room/KSP
file, identity **`f90419062fcaa4daf606ffc6b8de9558`**. Local JSON comparison confirms
all 19 existing table contracts are identical; only trainer_preferences is new.
Python/SQLite also executed the actual 6→7 CREATE TABLE SQL against exported v6
and compared its PRAGMA table_info with the generated v7 contract: passed.

Follow-up also rejects unpaired Unicode escapes and deeply nested encoded answer
JSON before parsing/binding, adds a CSV-alternative/receipt round-trip, and captures
the data epoch before asynchronous content-import preprocessing. Static test count
is now **256**, not a pass. ### Second hosted execution

Code `3265416039f42d218df5c41f5bd57fe2841aab9e`,
[run 39380928823](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39380928823),
job `118489624076`: `testDebugUnitTest` executed **256 tests**, one failure,
zero errors/skipped, BUILD FAILED in 2m 45s. The two original round-trip failures
are fixed. The only remaining failure was the new CSV fixture selecting the
nonselectable header row; fixed its selection to `row.selectable`, without changing
parser behavior. All production backup cases and previous 223 tests passed.
The reference guard and Room schemas **1–7** passed. APK/lint steps were skipped.
Added a further end-to-end case with finalized recognition, both typing directions,
automatic sentence matching and PARTIAL self-assessment, checking all four
schedules and grading-source statistics after restore. Static total is now 257.
### Final successful hosted execution

Tested application code **`d47a6acdbbda3a8b3c10f8bda986577746b3f56c`**,
[successful run 39381477249](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39381477249),
job `118491335659`. GitHub API confirmed `status=completed`,
`conclusion=success` and the exact `head_sha` above.

| Actual command/check | Final result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 pinned Java scheduler histories and 20 literal web statistics assertions verified |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 13s; **257 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 49s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 59s |
| Exported schema contract | Committed Room schemas **1–7** match compiler output |

All 223 prior tests and **34 new cases** passed: eight format/Unicode/version
cases, 18 real Room backup/rollback/WAL/history cases, seven SAF/confirmation/
preferences ViewModel cases and one exported-v6 migration case. The final all-mode
case preserves recognition, both typing direction schedules, sentence automatic
matching/PARTIAL self-assessment and their real grading-source statistics.

[Download APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39381477249/artifacts/12245269760):
artifact `12245269760`, **10,949,340 bytes**, expires `2026-11-03T06:41:58Z`.
Extract `app-debug.apk` before installing. ANDROID_BUILDS.md covers installation
and differing cloud debug keys; this task does not change signing or claim an
in-place device upgrade. GitHub reports ZIP digest
`sha256:6408f28d0692e924bdb4978518980e45879c7fc29361032e6970ad4edda0d1e0`;
this is not a separately measured extracted APK checksum. No artifact was locally
downloaded or installed.

[JUnit/HTML/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39381477249/artifacts/12246105186):
artifact `12246105186`, 151,213 bytes, expires `2026-11-03T06:41:58Z`.
Final `[skip ci]` follow-up records documentation only; application/workflow/build
files remain identical to the tested commit. PR #1 is updated without merging main.
No APK, SDK file/path, local.properties, credentials, build output, personal backup
or private database is committed.
Physical-device document providers, installation, process-death/low-storage,
large-history memory and TalkBack checks remain unperformed.

# Bulgarian pronunciation increment — 2026-10-19

Target `codex/android-foundation-parity` started clean at
`a9a197278b92f24378ae3a729cb9cd2ec498fece`. Existing Android work, Room v6 schemas,
applicationId and toolchain preserved. Read-only web checkout remains `master` at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`; actual pronunciation.js, its four
screen call sites and JS tests inspected. Both repositories are accessible through
the GitHub integration. Existing checkouts reused; no web files modified.
No Android/ancestor AGENTS.md exists; reference AGENTS.md read.

Added asynchronous Activity-owned Bulgarian-only TTS, installed/local voice
checks, normal/slow/stop, explicit setup/error/retry, protected visibility and
callback/lifecycle ownership. No changes to learning writes, schema, networking
permissions, dependencies, signing or build versions. PRONUNCIATION.md records
source mapping, platform differences and physical-device airplane-mode tests.

Local executed checks: `git diff --check`, Python XML/duplicate-string/resource
checks (327 resolved references). Static @Test count 223 is not a test pass.
Read-only web `node src/test/js/pronunciation.test.mjs` on Node v24.19.0 executed
**nine named tests, all passed**. `node --test src/test/js/pronunciation.test.mjs`
also exited 0 but reported one file-level test; it is not counted as nine named
cases. A combined inspection command tried reading WEB_PARITY.md relative to the
web checkout (file absent there); the actual Android file was inspected separately.
Local paths: java available; no javac executable, gradle, sdkmanager or adb.
The Java compiler module remains available for the existing parity harness.
No local Android build claimed, and previously socket-denied shell networking
was not retried. Cloud HTTP policy is enforced/unrestricted without configured
credentials; this is distinct from Android SDK/TCP access. Hosted CI remains the
Android build environment (JDK17/SDK35).

Initial implementation `6265fa37d9b82c6b8e166030d764a4755e5a8381` started
[run 39314597721](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39314597721),
job `118272677840`. Its fixture guard and JVM test steps completed successfully;
assembly was still in progress when a follow-up was prepared. The follow-up adds
session-status cancellation and moves dictionary voice settings into a lazy-list
header so expanded system guidance can scroll on a small screen. Its own full
CI execution is required before final build claims.

The initial run was subsequently **cancelled** by workflow concurrency after the
follow-up commit. Its logs show 223 tests with zero failures/errors/skipped and
`assembleDebug` success in 39s. Lint printed BUILD SUCCESSFUL but the step/run was
marked cancelled; the initial run is not reported as an overall successful run.

### Final successful hosted execution

Tested application code **`36b7649657daa635099d644ed352f6de62e67574`**,
[run 39315189594](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39315189594),
job `118274828184`. GitHub API confirmed `status=completed`,
`conclusion=success` and this exact `head_sha`.

| Actual command/check | Final result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 pinned Java scheduler histories and 20 literal web statistics assertions verified |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 3m 16s; **223 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 3s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m 16s |
| Schema contract | Committed Room schemas **1–6** match compiler exports; no schema change |

All 192 prior tests and 31 new cases passed: 23 fake-adapter controller cases,
six web visibility-policy cases and two real Room learning-integration cases.
Coverage includes async failure/timeout/retry, local voice selection, missing and
network-only voices, cancellation/replacement/rates, stale callbacks, disposal,
approved references, hidden targets, no-voice training and no playback grading.
The existing Java parity guard remains separate from the local nine JS cases.

[Download APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39315189594/artifacts/12218061473):
artifact `12218061473`, **10,877,048 bytes**, expires `2026-11-02T20:03:04Z`.
Extract `app-debug.apk`; ANDROID_BUILDS.md explains installation and cloud debug-key
incompatibility. GitHub's ZIP digest is
`sha256:8edee8e555e6dff4b264182d1b92110c1c0411565fe324eb53235bf4d7844355`,
not a separately measured extracted APK checksum. No local APK download/install
was performed.

[JUnit/HTML/lint/schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39315189594/artifacts/12218201214):
artifact `12218201214`, 129,624 bytes, expires `2026-11-02T20:03:03Z`.
A documentation-only `[skip ci]` follow-up records this evidence; application,
workflow and build files remain identical to the tested commit. Existing PR #1
is updated without merging main. No APK, build output, SDK path/file, credentials
or private database is committed.

 Faked-engine tests cannot
verify installed offline voice availability, audio output or pronunciation quality.
No physical device/emulator, airplane-mode or OEM settings check has been executed.

# Review scheduling and statistics increment — 2026-10-19

Target branch `codex/android-foundation-parity` started clean at
`84a466610e0cf7ee724f47c699c28dffcd2fc014`, matching GitHub integration.
Read-only web checkout remains `master` at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`. Actual scheduler, statistics,
selection, entities, V6 migration and tests were inspected; both checkouts reused.
No target/ancestor AGENTS.md was found. Reference Java instructions were read and
do not replace the existing Android stack. No reference files were edited.

Added literal scheduler/selection ports, independent schedules, scoped recovery,
transactional schedule/counter/session changes, explicit legacy migration, real
statistics and lifecycle UI. New Room v6 preserves v5 attempts/counters/queues,
adding only scope and scheduling facts. REVIEW_AND_STATISTICS.md maps sources,
cases, migration policy, UTC/device clock handling and reference defects.
No applicationId, UI toolkit, JDK/SDK/Gradle/AGP version, backend, AI or signing change.

Local checks actually executed: `git diff --check` for app/docs changes,
`git diff HEAD^ HEAD --check -- . ':!parity/reference'`, `sh -n gradlew`, Python XML
resource checks (306 resolved references), SQLite migration/fixture execution
with FKs enabled and unchanged old attempts/counters, and static count **192 test
methods** (not a pass). `python3 parity/verify_web_parity.py` **actually passed**:
21 histories executed through the pinned Java scheduler/original record methods;
20 literal statistics expectations verified against pinned integration-test source.
Exact copied source hashes/paths are committed in parity/reference/PROVENANCE.json.
The staged full-tree whitespace check reports an upstream extra EOF blank line in
parity/reference/AttemptResult.java. That frozen file deliberately remains byte-exact;
app/docs whitespace checks exclude pinned source copies and pass. Source hashes
are checked by the executable parity verifier.

Environment observations: shell temporarily failed with exec-server transport
disconnected, then a local `pwd` succeeded. Both GitHub integrations work. Earlier
socket-denied networking was not retried. Runtime 21.0.12.1 has no javac executable
in PATH, but `java --list-modules` reveals jdk.compiler: the reference verifier
successfully uses `java -m jdk.compiler/com.sun.tools.javac.Main`. This corrects the
previous assumption that lack of javac in PATH meant no usable compiler module.
Android SDK/Gradle bootstrap remain unavailable locally; no local Android build
is claimed. Cloud HTTP policy reports enforced/unrestricted, without configured
credentials; that does not establish TCP access. Hosted CI uses its existing JDK17
and SDK35 plus a new pinned-web fixture guard before JVM tests.

### First hosted execution and exact compiler schema capture

Code `208b751400411bd86472cddb60ac90d15fc45018`,
[run 39307721934](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39307721934),
job `118249011872`, executed:

| Command/check | Actual result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 Java scheduler histories and 20 literal web statistics assertions verified |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 3m 19s; **192 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 50s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 59s |
| Schema contract | Versions 1–5 verified; failed because generated `6.json` was not yet committed |

This first overall run failed the missing-schema guard; APK availability is not
workflow success. Captured the exact Room/KSP-generated v6 JSON, identity
`d539ac4e46ca9a1a6a5f1d8ad8ba0ed5`. Local Python/SQLite then compared all 17 old
table contracts: only the three session tables gain `study_scope DEFAULT 'MIXED'`;
two schedule tables are added. Executing the actual migration SQL against exported
v5 produces the same table/index/FK PRAGMAs as fresh compiler-generated v6.
The inspection script initially assumed optional `foreignKeys`/`indices` JSON
keys were always present; using optional-key reads corrected that script and the
comparison passed. No production migration change was needed.

### Final successful hosted execution

Tested code **`4392ab3043cd15bbc264d40d64bdfe70bc5ca8b8`**,
[successful run 39308758277](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39308758277),
job `118252573530`. GitHub API confirmed the completed run's `conclusion=success`
and exact `head_sha`; all required steps succeeded:

| Command/check | Actual final result |
| --- | --- |
| `python3 parity/verify_web_parity.py` | 21 identical Java scheduler histories; 20 literal web statistics assertions verified |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 47s; **192 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 3s |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m 10s |
| Schema guard | Committed Room schemas **1–6** match compiler exports |

All 165 previous tests and 27 new cases passed: eight scheduler/selection cases,
six statistics fixture/date/ranking cases, ten transactional scheduling/statistics
Room cases, one populated legacy-v5 upgrade case and two statistics ViewModel cases.
The 21 golden histories are assertions within those tests, not 21 extra test methods.

[Download APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39308758277/artifacts/12214608955)
(artifact `12214608955`, **10,839,804 bytes**, expires `2026-11-02T19:16:06Z`).
Extract `app-debug.apk` before installation; ANDROID_BUILDS.md covers installation
and why different cloud debug keys may prevent an in-place update. GitHub reports
ZIP artifact digest `sha256:2196ceb9866639a5b65801e6baac2e6acf1c6ababd3bef0235cf505c99de256e`;
this is not a separately measured extracted APK checksum. No local artifact download
or device installation was executed.

[JUnit, HTML test, lint and schema reports](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39308758277/artifacts/12214019699)
(artifact `12214019699`, 124,127 bytes, expires `2026-11-02T19:16:05Z`).
Final documentation-only follow-up records this evidence with `[skip ci]`;
application, workflow and build files remain identical to the tested commit.
The existing PR is updated without merging `main`. No APK, SDK path, credentials,
build output or private database is committed.
Device process-kill/time-zone/clock/DST/IME/accessibility checks remain unperformed.
Previous milestone evidence follows.

# Offline sentence increment — 2026-10-19

Target `codex/android-foundation-parity` started clean at
`3257b19570aa89b85e9e147a5794ced4bc72d63d`, matching GitHub integration.
Read-only reference remains `master` at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`; both existing checkouts were reused.
No target/ancestor/nested AGENTS.md was found; reference instructions and actual
sentence management/practice source, DTOs, migrations, browser UI and tests were
read. Existing Kotlin/Compose/Room, applicationId and toolchain are preserved.

Implemented sentence CRUD/archive/paging, optional metadata, approved alternatives,
multiline RU→BG practice, exact automatic matches, explicit pending self-assessment,
durable feedback/progress/summary/recovery and independent sentence counters.
No AI, generation, backend, startup import, vocabulary mastery or schedule added.
SENTENCES.md maps rules, representative cases, discrepancies and the v4→v5 migration.

Local commands/checks actually executed: `git diff --check`, `sh -n gradlew`,
Python XML/resource checks (268 resolved Kotlin string references) and static count
of 164 test methods (not a test execution). Python SQLite executed migration 4→5
with foreign keys enabled against exported v4 SQL: sentence/alternative IDs,
values and sequence high-water marks retained; nullable difficulty works. All new
migration fixture SQL statements were also checked against the actual v4 schema.
`java -version`: runtime 21.0.12.1. `shutil.which` finds no javac/gradle/sdkmanager/adb.
No local Android build is claimed. GitHub integration access was reconfirmed for
both repositories. Shell networking was previously blocked with socket operation
not permitted and was not repeatedly retried. Current cloud HTTP policy reports
enforced/unrestricted with no credentials; it is distinct from TCP/shell build
capability and the missing local tools.

### First hosted execution and exact compiler schema capture

Code `71315cdddc93a95adb31ee5e680842e7f5039e0b`,
[run 39301985450](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39301985450),
job `118229255441`, executed the following separate commands/checks:

| Command/check | Actual result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 50s; **164 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 1s; APK packaged/uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m 4s |
| Schema contract | Versions 1–4 verified; failed because newly generated `5.json` was not yet committed |

Overall run **failed** only at the missing-schema guard. Its APK artifact is
`12210829843`, reports `12211033410`; APK availability alone is not workflow success.
All 128 existing tests and 36 new tests passed: 24 sentence repository cases,
ten sentence/editor/list ViewModel cases and two exported-v4 migration cases.
The exact compiler-generated v5 JSON was captured from the guard diagnostic and
committed; actual identity **`18a2b4a0ce8d53b6710e88643e1c2014`** came from Room/KSP.
Structural comparison confirms 12 previous table contracts are identical; the
sentence table changes only difficulty nullability, with four new practice tables.
Python SQLite migrated exported v4 and matched table/foreign-key/index PRAGMAs for
all 17 tables against fresh compiler-exported v5 contracts.

A code-path review also found the export ViewModel replaced every specific export
failure with WRITE_FAILED, hiding the new missing-difficulty explanation. The
follow-up preserves that specific error and adds a SAF/ViewModel regression;
other write failures retain existing handling. A normalization fixture now includes
Bulgarian й so NFD submissions actually exercise canonical equivalence. Static test
count becomes **165**; executed follow-up results are recorded below.

### Final hosted verification: successful

Tested code: **`f61ad8c6a17450ba9e76320f895e78ed2b98ae7c`**, branch
`codex/android-foundation-parity`.
[Run 39302954478](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39302954478),
job `118232618011`, completed **successfully** on 2026-10-19. Hosted runner used
Temurin JDK 17.0.20+1, committed Gradle 8.11.1, AGP 8.9.2, Android platform 35
and Build Tools 35.0.0. Separate commands/checks actually executed:

| Command/check | Actual result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 3m 5s; **165 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 4s; debug APK packaged/uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m 9s; report uploaded |
| Committed Room schema contracts | Versions **1, 2, 3, 4 and 5 verified** against compiler exports |

All 128 previous tests passed. The 37 new cases comprise 24 sentence repository
checks, ten sentence management/practice ViewModel checks, two real exported-v4
migration checks and one SAF/ViewModel export-message regression. Recovery tests
close file databases and create fresh ViewModels with empty SavedStateHandle;
they do not claim physical Android OS process termination. The subsequent commit
only records documentation and does not change the tested application/workflow
or represent another application build.

Artifacts from the successful run (GitHub login/access may be required):

- [bulgariantrainer-debug ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39302954478/artifacts/12212419200):
  10,715,264 bytes; extract `app-debug.apk` before installation.
- [android-storage-test-reports ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39302954478/artifacts/12210704611):
  106,430 bytes; JUnit XML/HTML, lint reports and schema contracts.

Both expire 2026-11-02 under the existing 14-day policy. GitHub-reported SHA-256
of uploaded **ZIPs** (not the extracted APK):

```text
APK ZIP:     5312a962eee2d144978edfba424e927cb0aeb693937f9e9c62edbb0c222a996f
Reports ZIP: 05357e2245c3a090dff5dba0cf69ac6576236b1faa82664e14fcd6bd8cb0f4e4
```

GitHub integration access and local checkouts work for both repositories. The
web checkout remains clean at the pinned reference. Shell networking was previously
blocked and not retried; missing local compiler/SDK tools remain independent of
GitHub authorization. All successful Android commands above ran on hosted Actions.
No local SDK paths, credentials, APK/build/private database outputs are committed;
Linux wrapper mode stays 100755. Existing import/export/flashcard/typing work and
application identity are preserved. Scheduling and word associations remain deferred;
sentence practice never awards vocabulary mastery. No AI or generation is added.

Remaining device/emulator checks: install/upgrade with a compatible debug key,
airplane-mode practice, real OS process-kill/recovery around submit/self-rating/next,
multiline keyboard/IME resizing, rotation/navigation, rapid touch, large text and
TalkBack. See ANDROID_BUILDS.md for installation and cloud debug-key differences;
new builds are not guaranteed to update older debug APKs in place. No release
signing is configured. Earlier milestone evidence follows.

# Offline typing increment — 2026-10-19

Target branch `codex/android-foundation-parity` started clean at
`e8174ec0d667b27e65c87b5db0027011e01ca402`, matching GitHub integration.
Read-only reference `master` is unchanged at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`. Existing checkouts were reused.
No target/ancestor/nested AGENTS.md was found; reference instructions and actual
planner, evaluator, service, DTOs, entity, migrations, browser UI and tests were
read. Web Java conventions do not replace Android Kotlin/Compose/Room.

Existing dictionary/content-transfer/flashcard functionality is preserved. Added
balanced typing planning, strict exact normalization, transactional durable
submissions/feedback, independent direction counters, Room v4 additive migration,
lifecycle-aware UI and parity/concurrency/recovery/migration tests. TYPING.md
records source mappings, representative cases, suspected web defects and deferred
scheduler behavior. No toolchain/dependency/app identity change or release signing.

Local checks actually executed: `git diff --check` for app/docs changes,
`git diff HEAD^ HEAD --check -- . ':!parity/reference'`, `sh -n gradlew`, Python XML
parsing/string reference resolution (217 Kotlin references), static test method
count **128** (not an execution result). `java -version` is runtime 21.0.12.1;
`shutil.which` finds no javac/gradle/sdkmanager/adb. No local Android build is
claimed. Shell Gradle networking was previously denied with socket operation not
permitted; no identical blocked download was retried. GitHub integration access
works for both repositories. Cloud HTTP policy observation is unknown/not enforced,
with no configured credentials; that does not establish shell network access.

### First hosted run: fixture failures and compiler schema capture

Code `073b241f3165f921ac076ff32f933788b4f5177f`,
[run 39296560879](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39296560879),
job `118210499749`, actually executed:

```sh
./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest
```

Result: **128 tests executed, 126 passed, two failed**, zero errors/skipped;
BUILD FAILED in 3m 5s. The failures occurred in new test fixture setup:
`TypingRepositoryTest.emptyOrTranslationlessPoolNeverCreatesSession` used a
nonexistent `normalized_bulgarian` column instead of `normalized_text`;
`TypingMigrationTest` omitted mandatory sentence source-ID/filename/row columns.
Both fixtures were corrected and their INSERTs executed locally using Python
SQLite against the actual exported-v3 CREATE statements. Production code did not
change for those failures. All six typing ViewModel tests, five pure rules tests
and the 96 existing tests passed. **APK assembly and lint were skipped**; this
run produced no APK. Its reports artifact is `12209501646`.

The schema guard also failed because the new compiler-generated `4.json` had not
yet been committed. The exact file was captured from its diagnostic, decoded and
committed; identity **`60b12add3ca435a9eeb8c7130f4f5ae4`** came from Room/KSP.
Structural comparison confirms all nine v3 table definitions are unchanged and
only four typing tables are added. Python SQLite also executed migration 3→4
against exported v3 and compared table/foreign-key/index PRAGMAs to a fresh v4
export: matching contracts. These local checks do not replace Room migration tests.
Versions 1/2/3 guards passed in the first run; final v4 verification is recorded below.

### Final hosted verification: successful

Tested code: **`45203c3898cda5a21eb0717c0720135f5a956c65`** on branch
`codex/android-foundation-parity`.
[Run 39297229919](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39297229919),
job `118212784621`, completed **successfully** on 2026-10-19. The runner used
Temurin JDK 17.0.20+1, committed Gradle 8.11.1, AGP 8.9.2, Android platform 35
and Build Tools 35.0.0. The following separate commands/checks actually executed:

| Command/check | Actual result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 53s; **128 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 7s; debug APK packaged/uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m 2s; report uploaded |
| Committed Room schema contract | Versions **1, 2, 3 and 4 verified** against compiler exports |

All 96 existing tests passed. The 32 new tests comprise five pure typing rule
cases, 20 real Room repository cases, six ViewModel cases and the populated-v3
migration. Existing populated-v1/v2 tests now verify migration through to v4.
File reopen and fresh empty-SavedStateHandle tests demonstrate database recovery;
they do not claim a physical Android OS process-kill test. The following
commit records documentation only, with no application/workflow changes after
this tested code; it does not represent another application build.

Artifacts from this successful run (GitHub login/access may be required):

- [bulgariantrainer-debug ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39297229919/artifacts/12209895308):
  10,567,862 bytes; extract `app-debug.apk` before installation.
- [android-storage-test-reports ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39297229919/artifacts/12207609920):
  88,451 bytes; JUnit XML/HTML, lint reports and exported schema contracts.

Both artifacts expire on 2026-11-02 under the 14-day retention policy.
GitHub-reported SHA-256 digests of the uploaded **ZIPs**, not extracted APKs:

```text
APK ZIP:     c0cba1408d383f25fd92b342fcea47e855680ee8b27aa3be4d03fdd1acccdee3
Reports ZIP: e5a2d13fad33d6c4a1cad6e5492bae6c51e76faeee10148c74205fc8247e3600
```

GitHub integration access and local checkouts work for both repositories. The
read-only reference remains clean at the pinned commit. Shell networking remains
a previously observed independent blocker and was not retried. This workspace
still lacks a full local Android toolchain; all successful Android commands above
ran on GitHub Actions. No SDK paths, APK/build/database outputs or signing
credentials were committed; Linux wrapper mode remains 100755.

Remaining device/emulator checks: install/upgrade with compatible debug signing,
airplane mode, real OS process termination/relaunch around submit/acknowledge,
keyboard Done/IME resizing, rotation/navigation, rapid touch, large fonts and
TalkBack. See ANDROID_BUILDS.md for APK extraction/installation and debug-key
changes that can prevent updating an older cloud build in place. No release
signing or review scheduling is introduced.

The historical sections below preserve previous milestone evidence.

# Baseline and build evidence

## Durable flashcard increment — 2026-10-19

Starting target branch `codex/android-foundation-parity`, commit
`a3393a2c125a93955e5383ae1b835e3236c81d3d`, clean and matching GitHub. The read-only
reference remains branch `master`, commit `de0a3e883d51561123ca54b7d5dd2e53757baf0a`.
Existing checkouts, vocabulary/import/export work, applicationId, UI toolkit,
toolchain and workflows were preserved. No target/ancestor AGENTS.md was found;
web AGENTS.md and actual flashcard service/DTO/entity/JS/integration tests were read.
FLASHCARDS.md maps the exact sources and rules, including scheduling deferral.

Added Room v3 session/card/attempt/recognition tables with additive migration 2→3,
durable order/direction/answer snapshots/reveal/position/status, transactional
ratings/counters, replay/conflict protection, history-protected words and Compose
setup/training/recovery/summary. Recognition counters are shared across card
directions and isolated from future modes. No scheduler/NEW/DUE/mastery behavior,
other training mode, account/server, generated vocabulary or release signing added.

Local checks executed: `git diff --check`, staged whitespace checks, `sh -n gradlew`,
XML/string-reference verification (191 Kotlin resource references), and static
count of 96 test methods (not itself a test pass). `java -version` reports runtime
21.0.12.1; `shutil.which` finds no javac/gradle/sdkmanager/adb. No local JVM/Android
build is claimed and no previously blocked shell download was retried. GitHub
integration access was confirmed for both repositories and used for hosted builds.
Cloud environment HTTP policy currently reports state unknown, not enforced;
that setup observation is not evidence of shell networking or SDK availability.

### First hosted run

Code `fc63cbd823b7f3cfaab0c50fa5d41e723bb60999`,
[run 39271903831](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39271903831),
job `118126095384`, executed:

```sh
./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest
```

Actual result: **95 tests executed, 94 passed, one failed**; BUILD FAILED in
2m 29s. `FlashcardMigrationTest` failed while preparing its exported-v2 fixture,
before opening/migrating Room: the fixture reader assumed every entity contained
an `indices` array. Room omits it for index-free `import_receipts`. The reader was
fixed to treat the missing array as empty. The actual populated-v1→latest test,
20 repository parity/durability tests and six flashcard ViewModel tests passed.
APK assembly and lint were skipped, so this first run produced **no APK**.
The run's test-report artifact is `12195737851`. No success is claimed for it.

### Second hosted run and partial-pool selection fix

Code `937b011e6dc85d0fb8463d15c367b8203f398fb3`,
[run 39272656784](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39272656784),
job `118128744949`: 95 tests executed, 93 passed, two failed; BUILD FAILED in
2m 49s. The populated-v2 migration and all six ViewModel cases passed. Two
partial-pool tests failed with IllegalStateException in generated FlashcardDao
relation mapping (the initial run happened to pass them). Assembly/lint skipped.

The relation query previously combined SELECT * / RANDOM() / LIMIT. Room may reset
and re-execute the parent statement when building relation maps, allowing a
changed random subset on the second pass. Selection now fixes random IDs in a
scalar query and fetches word/translation relations in a separate deterministic
query inside the same transaction, preserving the sampled order. A new regression
repeats 3-of-12 selection twelve times and checks complete snapshots/relations.
Test logging now includes full exception traces, and schema verification also
runs after failures so compiler exports remain available for diagnosis; it still
fails on missing/mismatched committed schemas. Workflow permissions are unchanged.

### Third hosted run: code checks passed; schema capture required

Code `1768b17a50bcdc59564439af8a5773a251636e53`,
[run 39273484446](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39273484446),
job `118131609859`:

| Actual separate command/check | Result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 25s; **96 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 49s; APK packaged/uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 49s |
| Schema contract | Failed because compiler-generated `3.json` was not yet committed |

The overall run **failed** only at the missing-schema guard. The generated v3 JSON
was retrieved from its base64 diagnostic, decoded and committed without inventing
an identity hash. Its actual hash is `c096057d5434265d3679356753242cec`. Structural
comparison confirms all five v2 table definitions remain exactly unchanged; only
four learning tables are added. The guard remains strict and a follow-up run
checks generated v1/v2/v3 exports against the committed contracts.

### Final hosted verification: successful

Tested code: `7e0172d12ff1b95b05b174d19bd11bdd7a685249`.
[Run 39274478038](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39274478038),
job `118135077732`, completed **successfully** on 2026-10-19. The runner used
Temurin JDK 17.0.20+1, the existing Gradle 8.11.1 wrapper, Android platform 35 and
build-tools 35.0.0. The following commands/checks actually executed:

| Actual separate command/check | Result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 58s; **96 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 9s; debug APK packaged and uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 1m; report uploaded |
| Exported Room schema contract | Versions **1, 2 and 3 verified** against committed JSON |

The 96 tests include 28 new flashcard cases: 21 repository parity/persistence
tests, six ViewModel tests and one populated-v2 migration test. All 68 existing
vocabulary/import/export/editor tests also passed, including the updated
populated-v1→latest migration test. The subsequent documentation-only commit
records these results; it does not represent another application build.

Artifacts from that successful run (GitHub login/access may be required):

- [bulgariantrainer-debug ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39274478038/artifacts/12198030314):
  10,486,221 bytes; extract `app-debug.apk` before installation.
- [android-storage-test-reports ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39274478038/artifacts/12197616131):
  78,002 bytes; JUnit XML/HTML, lint reports and schema contracts.

Both artifacts expire on 2026-11-02 under the existing 14-day policy.
GitHub-reported SHA-256 digests of the uploaded **ZIPs** (not extracted APKs):

```text
APK ZIP:     f258ff2eb6651e20be10cab706fc896436ddfc70eb9000733a3d18cf7b95f2ef
Reports ZIP: 7aadad5574c153acb7204aec5bc0cf894d27da80785a7cd136c9702192c77a3d
```

No APK/build output or private database was committed. Local Android build
capability remains unavailable in this workspace; the successful execution above
was on GitHub Actions. The read-only web checkout remains unchanged at its pinned
reference commit. Scheduling is intentionally deferred, not a build blocker.

Real device/emulator checks remain unperformed; FLASHCARDS.md lists process-kill,
airplane mode, reveal visibility/accessibility, rapid taps, rotation and install/
upgrade acceptance. File reopen/fresh-ViewModel tests are real persistence evidence
but not a claim of Android OS process termination testing.

The sections below preserve previous milestone evidence.

## Content import/export increment — 2026-10-19

Target starting revision: `6c3990df744ca294dc309d4287a617948d6d26b9`, branch
`codex/android-foundation-parity`, clean and matching GitHub. Read-only reference
remains `master` at `de0a3e883d51561123ca54b7d5dd2e53757baf0a`. Existing app, tests,
workflows and parity work were preserved. There is no target/ancestor AGENTS.md;
web instructions, actual parsers/writers/tests and both available datasets were
inspected. Exact source map, formats and differences are in IMPORT_EXPORT.md.

Added document-picker import/creation flows, editable source-preserving previews,
explicit append/selection/confirmation, strict UTF-8/TXT/CSV/JSON parsing, sentence
content/alternatives, transactional confirmation receipts and CSV content exports.
One explicit sample-preview button exposes the unchanged 100-sentence dataset;
no launch-time import exists. Existing applicationId/Compose/toolchain are retained.
Room v2 uses additive migration 1→2; vocabulary table definitions are unchanged.
No training/progress mode, backend, storage permission or release signing added.

Local checks actually executed:

- `git diff --check`, `git diff --cached --check`, `sh -n gradlew`: passed.
- Python XML parsing/resource-reference resolution: 149 Kotlin resource references
  resolve; static count is 68 test methods (not itself an execution result).
- `git ls-files -s gradlew`: mode 100755 retained. `git check-ignore` confirms SDK
  location files, APK outputs, private SQLite data and `.env` remain ignored.
- `sha256sum` on the reference/bundled sentence CSV: identical
  `403b2a0416491d1e02c3db16459bbb878806da8904b34c320e0f758610441d0a`.
- Python strict UTF-8/CSV/JSON inspection: actual sentence header, 100 rows,
  20 alternatives; original TXT 397 records including 10 blank records.
- Structural comparison of exported schemas: v2 `words` and `translations` are
  identical to v1. V2 identity `bcea5278b79bd932a6e247746e21b2dc` came from Room/KSP.
- `java -version`: runtime 21.0.12.1. Python `shutil.which` found no `javac`,
  `gradle`, `sdkmanager` or `adb`. No local Android task execution is claimed.

GitHub integration reads/writes work; exact checkouts were reused. The earlier
local Gradle bootstrap failed with `SocketException: Operation not permitted`.
No identical blocked shell network/download command was retried in this increment.
Cloud policy reports unrestricted/enforced HTTP, but no TCP destinations are
listed and no credentials are configured. That setup is separate from working
GitHub integration and full JDK/SDK availability on hosted Actions runners.

### Initial hosted execution and compiler schema capture

Code `ccd94674ec2e01fac9316760217e88bf9bcb0a5f`,
[run 39254155286](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39254155286),
job `118065118754`:

| Actual separate command/check | Result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 22s; 67 tests, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 2s; APK produced/uploaded |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 54s |
| Room schema contract | Failed because the new compiler-generated `2.json` was not yet committed |

The overall initial run **failed**, despite tests/assembly/lint succeeding. The
schema guard was not bypassed: its diagnostic exported the generated v2 JSON,
which was retrieved from runner logs, decoded and committed for follow-up
verification. No hand-invented schema hash was used. Subsequent changes also
add an independent CSV/JSON quote-escaping round-trip case and refine preview UI.
Final verification is recorded separately below when executed.

### Final hosted verification: successful

Final tested code: `5defa7518f4956441cf83a4511d99400c1ea4142`.
[Run 39255088356](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39255088356),
job `118068247579`, completed **successfully** with full JDK 17 and Android SDK 35.
The following separate commands actually ran:

| Command/check | Actual result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 22s; **68 tests**, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 59s; debug APK packaged |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 54s |
| Schema contract | Both exported `1.json` and `2.json` structurally equal the committed files |

Executed suites: vocabulary repository 19, text normalization 5, validator 4,
content migration 1, content parser 10, content transfer repository 16, transfer
ViewModel/document provider 5, word editor ViewModel 8. The **32 added checks**
include no-write previews, actual dataset, original source ranges, malformed
UTF-8/CSV/JSON, append/duplicate/race/rollback safety, confirmation receipts after
reopen, format round-trips, provider streams and populated-v1 migration.

- [Download debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39255088356/artifacts/12187937054):
  `bulgariantrainer-debug`, artifact `12187937054`, 10,393,793 bytes.
  Extract `app-debug.apk` before installing. API-reported artifact ZIP SHA-256:
  `41d30bd57a1d835f682d3a006cb2ed420572f7103ad8582e3013ac7a654b1055`.
- [Download JUnit/lint reports and schemas](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39255088356/artifacts/12187837259):
  artifact `12187837259`, 62,012 bytes.

Artifacts expire 2026-11-02; GitHub sign-in may be required. Sizes/digests describe
ZIP artifacts, not a separately inspected extracted APK. The APK was not installed
or launched on a device. Follow-up documentation-only changes do not change this
tested application, schema, test code or workflow; they are marked `[skip ci]`.
The existing feature branch/PR #1 is updated; `main` is not merged by this task.

Device/emulator checks remain unperformed: actual picker/provider cancellation,
URI-grant failures, disk/provider write failure, IME/dialog layout, rotation and
OS process recreation, local-document airplane mode, accessibility and long
preview performance. Robolectric tests cover provider streams and ViewModel
state, not the OS picker or every DocumentsProvider. Content CSV is not a complete
progress/data backup; read its documented format limitations before relying on it.

The sections below retain historical milestones.

## Vocabulary UI and persistence increment — 2026-10-19

Starting target: branch `codex/android-foundation-parity`, commit
`66854f0e5c3a9606f81cfd6c11ebaea014282516`, initially clean and matching GitHub.
Reference: local branch `master` at `de0a3e883d51561123ca54b7d5dd2e53757baf0a`,
unchanged. No target/ancestor AGENTS.md exists; the web AGENTS.md and applicable
source/parity documentation were inspected. Existing checkouts were reused.

Already present: app identity, Compose/Material 3, compatible pinned toolchain,
Room v1 entities and transactional repository, normalization/search/archive,
20 real JVM/Robolectric tests, exported schema and Actions APK/report workflow.

Added: Russian dashboard with actual counts, bounded Room Paging dictionary with
bilingual search, active/archive filters, manual editor with alternatives and
metadata, archive/restore, shared field validation, lifecycle-aware ViewModels,
SavedStateHandle drafts, loading/empty/error states and 16 additional tests.
No schema/entity change, app identity change, demo records or training feature.

| Capability | This increment's observed result |
| --- | --- |
| GitHub integration | Repository read/write access works; used connected tools to update the existing PR #1 branch and trigger CI. |
| Local checkouts | Both repositories already present with real source and exact Git commits; no clone or project recreation. Reference remains clean. |
| Shell networking | Gradle distribution download failed with socket denial; not treated as missing GitHub authorization and not retried. |
| Local Android build | Java runtime only; no javac/sdkmanager/adb/standalone Gradle on PATH. Local tests and APK build did not reach Gradle task execution. |
| GitHub-hosted build | See the actual run result recorded below. Configuration alone is not counted as passing. |

Actual local command:

```sh
env GRADLE_USER_HOME=/tmp/bulgariantrainer-gradle ./gradlew --no-daemon testDebugUnitTest assembleDebug
```

Exit 1 while bootstrapping Gradle 8.11.1:
`java.net.SocketException: Operation not permitted`. No local JVM test or Kotlin
compilation is claimed. There was one attempt in this increment.

Executed static checks: `git diff --check`, `git diff --cached --check`,
`sh -n gradlew` and Python parsing of all four Android XML files passed.
All 63 Kotlin string-resource references resolve. These checks do not compile
Kotlin or substitute for AGP lint. `git ls-files -s gradlew` confirms Linux mode
100755. `git diff HEAD^ -- app/schemas .../TrainerDatabase.kt` was empty for the
implementation commit: Room remains version 1 with the original exported schema.

### Executed GitHub Actions result

Code commit: `95d4b6ae9650bfd709df3ce34e5ee56816c83d43`.
[Run 39247504111](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39247504111),
job `118042915140`, completed **successfully**. Runner used full Temurin JDK 17,
Android SDK 35/Build Tools 35.0.0, and the committed executable wrapper.
The following commands actually executed as separate steps:

| Command/check | Observed result |
| --- | --- |
| `./gradlew --no-daemon --stacktrace --console=plain testDebugUnitTest` | BUILD SUCCESSFUL in 2m 6s; 36 tests, zero failures/errors/skipped |
| `./gradlew --no-daemon --stacktrace --console=plain assembleDebug` | BUILD SUCCESSFUL in 1m 1s; debug APK packaged |
| `./gradlew --no-daemon --stacktrace --console=plain lintDebug` | BUILD SUCCESSFUL in 46s |
| JUnit XML summary | Repository 19, normalization 5, validator 4, ViewModel 8; total 36 |
| Exported Room schema contract | Generated v1 JSON structurally equals the committed schema |

The compiler reported a non-blocking deprecation for `Icons.Filled.List` in favor
of its AutoMirrored variant. Runner logs also warn about upstream action Node.js
runtime deprecations; setup, tests, packaging, lint and uploads still completed.
No claim of warning-free compilation or physical-device verification is made.

Artifacts (GitHub sign-in may be required; retention until 2026-11-02):

- [Debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39247504111/artifacts/12184760508),
  `bulgariantrainer-debug`, 10,117,648 bytes. Extract `app-debug.apk` before
  installing. API-reported ZIP SHA-256:
  `e7780e2f147e426cbcba96f2162b1500c405312c98b68a26bd09945c8c1f832d`.
- [JUnit/lint reports and exported schema](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39247504111/artifacts/12184645657),
  `android-storage-test-reports`, 48,360 bytes.

These are artifact ZIP digests/sizes, not an independently measured extracted
APK digest. Follow-up documentation-only changes do not alter the tested app,
dependencies, tests, schema or workflow. The existing PR #1 branch is updated;
`main` is not merged or replaced by this task. Debug signing is unchanged;
successive cloud-runner keys may differ, as explained in ANDROID_BUILDS.md.

### Device/emulator checks still required

No device or emulator was used. Verify fresh install is empty, manual Cyrillic
input, duplicate/length messages, adding/removing/selecting translations, edits,
archive/restore, search, restart persistence and airplane-mode operation. Check
rotation and process recreation with an unsaved long form, IME visibility, Back
confirmation, narrow screens, large font, dark mode, TalkBack and dictionary
scroll/search performance on the target phone. SavedStateHandle unit tests do
not establish Android OS process-kill behavior or recovery during an in-flight
write. No migration step is needed for this unchanged v1 schema; future schema
changes still require explicit preservation-tested migrations.

The following sections retain historical baseline evidence.

## Room vocabulary increment — 2026-10-19

Starting Android revision: `7043dedcbeea62945cecf954c62cd9a5c21ae8d9` on
`codex/android-foundation-parity`, clean locally and matching the connected GitHub
branch. The reference remains `master` at
`de0a3e883d51561123ca54b7d5dd2e53757baf0a`, with no tracked changes. GitHub tools
again confirmed authenticated login `Danishbears` and repository access. No clone
or project recreation was needed. There is no target/ancestor AGENTS.md; the
reference AGENTS.md was read, along with its actual normalization/word service,
entities, DTOs and normalization tests. The existing parity audit was retained.

Already implemented: Kotlin/Compose/Material 3 welcome screen, applicationId
`com.danishbears.bulgariantrainer`, official Gradle wrapper, compatible pinned
build configuration, complete parity audit and working Actions workflows.

Added: Room 2.7.2/KSP 2.1.20-1.0.32, an app-private v1 vocabulary database,
transactional validated repository, injected UTC clock, Unicode normalization,
search/archive/pagination/Flow support, and 20 JVM/Robolectric tests. The existing
welcome screen and applicationId are unchanged; no training modes or imports
were added. LOCAL_STORAGE.md describes the API, schema and limits.

Current local command results:

| Command | Observed result |
| --- | --- |
| `./gradlew assembleDebug` | Exit 1 before project evaluation: the default `/home/agent/.gradle` cache could not create its lock directory in the filesystem sandbox. |
| `env GRADLE_USER_HOME=/tmp/bulgariantrainer-gradle ./gradlew assembleDebug` | Exit 1 at distribution download: `java.net.SocketException: Operation not permitted`. No compilation/test tasks ran locally. After this socket denial, no further local Gradle/network retries were made. |
| `java -version`; `command -v javac sdkmanager adb gradle` | Java runtime 21.0.12.1 present; no javac, SDK commands, adb or standalone Gradle found. |
| `node src/test/js/pronunciation.test.mjs` from the read-only reference | 9 tests passed, zero failed/skipped; reference files unchanged. |
| `git diff --check`; `sh -n gradlew`; Python XML and workflow-YAML parsing | Passed. These are static checks, not a Kotlin/Room compilation result. |
| `sha256sum gradle/wrapper/gradle-wrapper.jar` and Python hashlib verification | Original official checksum unchanged. Wrapper/settings/SDK/AGP/Kotlin versions remain intact; only Room/KSP/test dependencies were added. |
| `git check-ignore local.properties app/build/outputs/apk/debug/app-debug.apk test.db test.db-wal .env` | All ignored; no local SDK paths, database contents, credentials or build outputs staged. Exported Room schema JSON is intentionally tracked as a migration contract. |

Initial Room CI execution:
[run 39228709486](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39228709486),
code commit `0079b9a4ca8b58648b66ed442946a28537e9b116`.
The existing workflow ran `./gradlew --no-daemon testDebugUnitTest lintDebug assembleDebug`
with full JDK 17 and SDK 35 and finished **BUILD SUCCESSFUL in 2m 30s**. KSP,
Kotlin compilation, the unit-test task, lint and APK packaging all executed.
This is new Room-code evidence, not the previous foundation's passing build.

The compiler-generated Room v1 schema has identity hash
`b3c43139a01c2d8d76ca272ad1d8982d` and was retrieved from the runner's export,
not hand-invented. It is now checked into `app/schemas/`. A follow-up CI check
compares the generated and committed schema structurally and summarizes executed
JUnit XML counts, preventing an empty NO-SOURCE task from appearing as a test pass.

- [Room debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39228709486/artifacts/12175712131):
  9,141,097 bytes; ZIP SHA-256
  `0b0de68368678e0034c756f72984f14aa2843a323403b2b26fc2634c15185101`.
- [Storage/lint reports and exported schema](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39228709486/artifacts/12175072676).

Physical-device/emulator checks and a local Android build remain unperformed or
blocked. The unchanged welcome screen does not yet expose vocabulary editing.

Final verified code revision: `623da1f3baa4a6ae034d5cab96c3c164a80f03fb`.
[Run 39229491461](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39229491461)
completed successfully after matching the actual web controller's search limits
(query max 255, part-of-speech max 100, default page size 20):

```text
./gradlew --no-daemon testDebugUnitTest lintDebug assembleDebug
BUILD SUCCESSFUL in 2m 43s
VocabularyRepositoryTest: 15 tests, 0 failures/errors/skipped
VocabularyTextTest:       5 tests, 0 failures/errors/skipped
STORAGE_TEST_TOTALS:     20 tests, 0 failures/errors/skipped
Room schema contract verified: app/schemas/com.danishbears.bulgariantrainer.data.TrainerDatabase/1.json
```

This includes actual Room/native-SQLite transaction, unique-key, foreign-key,
reopen durability, no-destructive-fallback and Flow-invalidation executions.
The intermediate run `39229370768` was cancelled when superseded by the final
code revision; no success is claimed for that cancelled run.

- [Latest Room debug APK ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39229491461/artifacts/12176357885):
  artifact `12176357885`, 9,141,200 bytes, retained until 2026-11-02;
  ZIP SHA-256 `e3f51c18c0ca9557e66a8c69806226dc576ae02b8c38204e3516894cc8c17709`.
- [Latest JUnit/lint reports and schema](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39229491461/artifacts/12176437766).

These digests describe artifact ZIPs, not separately downloaded APK bytes. Final
documentation-only changes do not alter the tested application or build workflow.
No further test/build rerun is needed for those documentation-only changes.

The sections below preserve the previous task's historical baseline evidence.

## Access and checkouts

| Capability | Observed result |
| --- | --- |
| GitHub integration | Authenticated login `Danishbears`; both repositories readable; metadata reports pull/push permission. Exact source fetched through GitHub tools. |
| Existing local checkouts | None initially under `/workspace`. The mounted `/workspace/.git` was empty/read-only. Both complete shallow checkouts were reconstructed through integration blob/tree/commit reads and Git SHA checks. No shell clone was attempted. |
| Shell network | Earlier `gh api user --jq '{login: .login}'` failed before reaching GitHub: `proxyconnect tcp ... socket: operation not permitted`. Cloud reports unrestricted/enforced HTTP policy, but shell sockets remain restricted. This is not evidence of missing GitHub authorization. No repeated shell repository-access retries were made in this audit. |
| Local Android build | Blocked: no Android SDK/command-line tools, no cached Gradle distribution, and Java runtime without `javac`. The debug-build command failed at Gradle download before compilation. |
| GitHub-hosted Android build | **Executed successfully** with full JDK 17, Android SDK 35 and Build Tools 35.0.0. Debug APK uploaded; lint passed. Unit-test task had NO-SOURCE. See the run below. |

Inspected source revisions:

```text
/workspace/bulgariantrainer
  branch: master
  commit: de0a3e883d51561123ca54b7d5dd2e53757baf0a
  root tree: 2aa0b62e59aa67acfe416341de99e28a39d9e605

/workspace/bulgariantrainer-android
  initial branch: main
  initial commit: d18ad8814b391c60b0e1ec2099a5c2251978b2c6
  initial root tree: d5830f0ddcfae219f5c8af0b01298c7b4a93453f
```

The target initially contained only README.md. There were no baseline Android
tests or build files to execute or repair. No existing applicationId or UI was
replaced. Reference `AGENTS.md` was read; no target/ancestor instructions existed.
The reference working tree remains clean.

## Toolchain inspection and preparation

Executed `java -version`: OpenJDK **21.0.12.1**, runtime and VM present.
`command -v javac`, `gradle`, `sdkmanager`, and `adb`: none on PATH.
Inspection of `/usr/lib/jvm/java-21-openjdk-amd64/bin` confirmed runtime tools
only, without javac. `/opt/android-sdk`, `/opt/android`, `/usr/local/android-sdk`,
and `/usr/lib/android-sdk` were absent. JAVA_HOME, ANDROID_HOME and ANDROID_SDK_ROOT
were unset. These checks do not establish a usable full Android toolchain.

Prepared project versions: Gradle 8.11.1, AGP 8.9.2, Kotlin/Compose compiler 2.1.20,
Compose BOM 2025.04.01, Activity Compose 1.10.1, SDK 35/Build Tools 35.0.0, bytecode
target 17, minimum SDK 26. Recommended build JVM is a full JDK 17; Gradle also
supports a full JDK 21. Versions are pinned without machine-specific paths.

Official wrapper scripts/JAR were retrieved through the GitHub integration from
`gradle/gradle` tag `v8.11.1`. Python hashlib verified the JAR's Git blob hash and
official release SHA-256:
`2db75c40782f5e8ba1fc278a5574bab070adccb2d21ca5a6e5ed840888448046`.
The wrapper pins the official distribution SHA-256
`f397b287023acdba1e9f6fc5ea72d22dd63669d59ed4a289a29b1a76eee151c6`.
Both checksum values came from the Gradle 8.11.1 GitHub release body.

No full JDK, Android SDK, AGP or Gradle distribution was installed locally:
shell download restrictions prevent completing that setup. Adding build files
and wrapper tooling does not establish that the Kotlin/Gradle configuration compiles.
README contains local Studio/setup commands. GitHub Actions has a separate JDK/SDK
setup workflow; its execution is reported separately below.

## Commands actually executed

Reference directory `/workspace/bulgariantrainer`:

| Command | Result |
| --- | --- |
| `git branch --show-current`; `git rev-parse HEAD`; `git rev-parse 'HEAD^{tree}'` | Exact branch/commit/tree listed above. Every fetched source blob independently matched its Git SHA before checkout. |
| `git status --porcelain`; `git diff --exit-code HEAD`; `git fsck --no-reflogs` | Exit 0, no changes or object errors. The reference is read-only for this task. |
| `node --test src/test/js/pronunciation.test.mjs` | Exit 0; Node v24.19.0 reported one passing file-level test. |
| `node --test --test-reporter=tap src/test/js/pronunciation.test.mjs` | Exit 0; same file-level result. |
| `node src/test/js/pronunciation.test.mjs` | Exit 0; all **9 named tests passed**, zero failed/skipped. This established case-level execution despite the test-runner reporting difference. |
| `timeout 20s env MAVEN_USER_HOME=/tmp/bulgariantrainer-maven sh ./mvnw -Dmaven.repo.local=/tmp/bulgariantrainer-m2 clean verify` | Exit **124**. Output: `Terminated` and `wget: Failed to fetch https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.16/apache-maven-3.9.16-bin.zip`. Maven bootstrap did not finish; **no JUnit/Spring/Flyway tests executed**. `sh` was used because upstream mvnw is not executable; upstream file mode was preserved. |
| Python csv/json inspection of `data/bulgarian_sentences_100.csv` | 100 records, 20 alternatives, difficulties 1/2. Source file unchanged. |

Android directory `/workspace/bulgariantrainer-android`:

```sh
env GRADLE_USER_HOME=/tmp/bulgariantrainer-gradle \
  ./gradlew --no-daemon testDebugUnitTest assembleDebug
```

Exit **1**, with:

```text
Downloading https://services.gradle.org/distributions/gradle-8.11.1-bin.zip
Exception in thread "main" java.net.SocketException: Operation not permitted
```

This failed in GradleWrapperMain before Gradle project evaluation, dependency
resolution, test discovery, Android resource compilation, Kotlin compilation,
or APK packaging. Neither requested task executed. **No local debug APK exists.**
The tool cache was outside the repository; no local.properties or SDK paths were
created. A second attempt with the same shell network failure would add no evidence.

Additional executed checks:

- `sh -n gradlew`: exit 0, wrapper shell syntax valid.
- Python `xml.etree.ElementTree.parse` on all four Android XML files: parsed.
  This is an XML syntax check, not Android resource/manifest validation by AGP.
- Python `hashlib`: official wrapper checksum and Git blob SHA verified.
- `git diff --check`: exit 0; staged additions are also checked before delivery.
- `git check-ignore local.properties app/build/outputs/apk/debug/app-debug.apk .gradle/caches .env signing.keystore`:
  all ignored. No credentials, SDK paths, APKs or build outputs are committed.

## GitHub Actions execution

`.github/workflows/android.yml` defines full JDK 17 and Android SDK setup, then:

```sh
./gradlew --no-daemon testDebugUnitTest lintDebug assembleDebug
```

It uploads `app/build/outputs/apk/debug/app-debug.apk` only if that file exists.

Observed runs:

1. [Run 39225697599](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39225697599),
   commit `74776d35dc47c58f4b8c7a71d4280d1526b7a16b`: failed during
   `android-actions/setup-android@v3` because its default package list requested
   obsolete SDK package `tools`. The Gradle build step was skipped. The workflow
   was corrected to explicitly install only `platform-tools`, followed by pinned
   platform/build-tools packages; checkout and setup-java were updated to v5.
2. [Run 39226090667](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39226090667),
   commit `d07a29ed142f0fa7e011bd2324df325237c677c2`: **success**.
   JDK Temurin 17.0.20+1 and SDK setup succeeded. Logs show `compileDebugKotlin`,
   `processDebugResources`, `packageDebug`, `assembleDebug`, and `lintDebug`
   executing, then **BUILD SUCCESSFUL in 2m 26s**. `testDebugUnitTest` and its
   compilation tasks reported **NO-SOURCE**; there are no Android test sources
   in this foundation and no passing training tests are claimed.

[Download the debug APK artifact ZIP](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39226090667/artifacts/12173967650)
(GitHub sign-in may be required). Artifact name `bulgariantrainer-debug`,
ID `12173967650`, ZIP size 8,849,662 bytes, retention until 2026-11-02.
The artifact ZIP SHA-256 reported by upload-artifact and the artifacts API is
`0d298ad7c059f58c36a61214cf7d428bf1a5b6b77106b4c78fdeafc8a51b11e3`.
This is the ZIP digest, not a separately measured APK digest. The APK has not
been installed or launched on a device in this task.

The subsequent commit `5ece22545da9f7b365ff93d251dfbff967a02c4d` adds a separate
[pinned reference baseline workflow](.github/workflows/web-reference.yml), with
read-only checkout of web commit `de0a3e883d51561123ca54b7d5dd2e53757baf0a`
under `web-reference`, JDK 21, `sh ./mvnw --batch-mode clean verify`,
`node src/test/js/pronunciation.test.mjs`, and `git diff --exit-code`.
It changes no Android app source/build version. Its execution outcome is recorded
below from actual runner logs.

### Pinned web reference baseline: executed

[Run 39226473668](https://github.com/Danishbears/bulgariantrainer-android/actions/runs/39226473668)
checked out the immutable web commit above with read-only credentials and used
Temurin JDK **21.0.12+1**. The job completed successfully:

| Executed command | Actual result |
| --- | --- |
| `sh ./mvnw --batch-mode clean verify` | **BUILD SUCCESS**, 103 tests, zero failures/errors/skipped; total Maven time 36.992 s. Included vocabulary, imports, flashcards, typing, sentence, scheduling, statistics, application and migration suites. |
| `node src/test/js/pronunciation.test.mjs` | **9 tests passed**, zero failed. |
| `git diff --exit-code` | Success; tracked reference source unchanged after verification. |

Surefire reports were uploaded as `pinned-web-reference-test-reports` on that run.
These are genuine baseline executions on GitHub-hosted infrastructure. They do
not remove the local shell/JDK/SDK limitations above. No reference code was edited
or pushed, and suspected uncovered defects in WEB_PARITY are not validated by the
existing suite passing.

## Remaining evidence gaps

- New regression cases for suspected defects listed in WEB_PARITY (the existing
  103-test Java baseline, including migrations/concurrency/scheduling, did pass).
- Local Android toolchain installation and local build remain blocked; the cloud
  runner did successfully resolve dependencies, compile Kotlin/resources, lint and package an APK.
- Device/emulator startup, visual review, Cyrillic rendering, accessibility and airplane-mode checks.
- All future training features: intentionally not implemented by this task.

The Android build claim is based on executed runner logs and an uploaded artifact.
No Java integration test, device check, or training feature is claimed successful
on the basis of source inspection or configuration alone.
