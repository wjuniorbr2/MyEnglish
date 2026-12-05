# MyEnglish reporting incident and deployment

## Incident on December 4, 2026

The `/exec` URL embedded in desktop release 0.4.7 returned HTTP 404 and an HTML page to an unauthenticated GET. Three other deployment URLs from the source history returned the same result. The 0.4.7 Android client sends submissions to that URL. An unavailable endpoint prevents completions from reaching the script, regardless of lesson or practice type. The GET probes sent no activity data.

Deployment ownership, access settings, version history, execution logs, and account quota usage still require the Apps Script owner. The 404 establishes the failure at the endpoint. The owner needs to check whether the deployment was archived, replaced, or made inaccessible. In **Deploy → Manage deployments**, compare the active URL and execution identity with the released build. In **Executions**, filter for web app invocations and check failures around the reported phone tests. If a matching invocation exists, inspect the exception for authorization, spreadsheet access, lock timeout, or quota errors. The production workbook was accessible in read-only mode. Its General tab used the `America/Sao_Paulo` timezone and had 21 weekly blocks in ascending order. [Google web app guide](https://developers.google.com/apps-script/guides/web) · [Apps Script quotas](https://developers.google.com/apps-script/guides/services/quotas)

The old app saved reports only after a detected send failure, retried on selected navigation screens, and discarded reports after a loosely matched success response. The old script could return success even when the General write threw. It also ignored submission IDs and routed reports by receipt time. These defects could hide a partial write or create duplicates after a timeout even with a working deployment.

## Saved activities and retry

- SQLite stores each completed activity, UUID, full local student identity, lesson, type, report, completion time, and synchronization status. The app still sends the existing abbreviated student name to Sheets. Finishing a practice session with recorded activity saves one record. A homework completion saves after the existing correction checks pass.
- Practice counters query the same records, including pending ones. Written uses `#2E7D32`, listening uses `#1565C0`, and spoken uses `#C62828`.
- WorkManager retries with a network constraint and backoff. A periodic worker also picks up work after interruptions. A report remains pending until a successful JSON response echoes the same UUID.
- Apps Script writes the UUID alongside each detailed student row and records it in the General marker note under a script lock. Retries reuse the same row and summary marker, including after a partial sheet write. Students outside the General roster continue to appear in their detailed tabs.
- The script finds the original Sunday–Saturday week in the workbook timezone. New blocks are inserted by week after the one-time reorder. Historical blocks keep their existing layout. In an older homework section with one marker cell, additional submissions appear in that cell's note.

## Recovering reports from installed apps

Install the signed update over the existing app. Keep its application ID `br.com.wjunior.myenglish` and preserve app data. The migration imports the old `my_english_pending_reports` queue into SQLite, including homework stored under the historical `pending_practice_reports` key. It retains each saved UUID and timestamp and leaves the legacy preference intact. Older builds assigned that timestamp after the failed request, so it can differ from the completion time shown in the report text. That older text did not store a timezone. For a legacy report whose abbreviated name matches the current profile, the app attributes it to that profile. Earlier reports carry only the abbreviated name, so identity is limited by the old data.

A completion can be replayed only if its report survived on the device. Earlier versions discarded acknowledged reports and sometimes never saved a failed attempt if the process stopped before the failure callback. A homework draft or completion stamp alone cannot establish a completed report and its timestamp. The old server did not record IDs, so a timed-out request that wrote a legacy row can still appear twice on replay. Compare candidate historical matches in the detailed student tab by student, lesson, activity, time, and report text before correcting any duplicates.

## Stage and deploy

1. Sign in as the Apps Script owner and locate the project responsible for reporting. Compare the deployed source and manifest with GitHub. Keep any unrelated script files and settings. Back up the workbook before changing production.
2. In a separate Apps Script project, copy `MyEnglishAPI.gs` and set the following **Script Properties**. Use a disposable test workbook for all test submissions. For checking preservation of formatting and formulas, run the reorder on a private copy of the production workbook separately.
   - `SPREADSHEET_ID` is the workbook ID.
   - `SUMMARY_STUDENTS` is a JSON array of display names in the General roster. Use `["QA Reporting Test"]` in an empty staging workbook. For a production workbook or a layout copy, copy the current roster from the General sheet in its existing order and retain its size.
3. Deploy the staging project as a web app running as the deploying account. The current Android reporting client does not send Google credentials, so the web app must be reachable without Google sign-in. Confirm the chosen access setting with the owner and any Workspace restrictions. Check that the staging `/exec` URL returns JSON with `protocolVersion: 2` without a session. [Google deployment settings](https://developers.google.com/apps-script/manifest/web-app-api-executable)
4. Build a debug app pointed at staging. Finish written, listening, and spoken practices and homework in lessons 8 and 5 under the staging student name. Repeat one activity offline and force-stop or restart the test phone before reconnecting. Verify that the local counter increments once and the pending report reaches both tabs after reconnecting. Temporarily remove the staging workbook setting to make the script reject a submission, restore it, and verify automatic replay. Resend a staging UUID after successful receipt and check that it adds no second row or marker. Run `reorderGeneralWeeks` on the private layout copy and check the merged headers, formulas, totals, notes, and colors before migrating production.
5. After staging passes, apply the same code and production Script Properties in the original Apps Script project. Run `reorderGeneralWeeks` from the editor against production after the backup and copy check. Update an existing deployment if it is still manageable, or create a new web app deployment. Save the resulting verified `/exec` URL for Android builds. The old app only benefits from the server repair if its original URL can be restored.
6. Build with the verified production URL and the existing upload signing setup. Check the current maximum Play Console version code, then upload to internal testing. Update a device running the Play Store build in place to verify that pending reports survive. Promote to production after sign-off.

## Build on desktop or laptop

Track GitHub `master`. Android Studio uses the existing SDK and local configuration. Put the SDK path and any existing app API key in the ignored `local.properties`. Set `myEnglishReportUrl` in your user Gradle properties or via `-PmyEnglishReportUrl=<verified-exec-url>`. Builds with a blank URL save locally and skip transmission. Keep signing keys, Apps Script configuration, and the live roster outside Git.

## Verification

- `node --test google-apps-script/reporting.test.cjs` runs synthetic Apps Script tests for all six activity types, repeated IDs, partial-write rejection and replay, timezone boundaries, late submissions, and historical block movement.
- `.\gradlew.bat testDebugUnitTest connectedDebugAndroidTest bundleRelease` builds the app and runs JVM and Android tests. The Android tests use synthetic records to verify per-student and per-lesson counts, offline queue retention, reopening SQLite, retry and acknowledgment handling, and legacy queue import after reopening. A Compose test finishes a written session with two answers and checks that only the written counter increments once.
- An additional emulator check confirmed that a pending written practice retained its UUID, completion time, and pending status through an app process restart, emulator reboot, and in-place debug APK reinstall.
- The scripted tests use an emulated Sheets service. Production permissions, quota usage, execution logs, real Apps Script redirects and writes, and the signed Play Store upgrade still need the staging checks above. The release bundle from local validation is unsigned and has no reporting endpoint configured.


## Live staging and workbook migration on December 4, 2026

A standalone staging web app served protocol 2 from a separate synthetic workbook. Live POSTs recorded all six activity types, a second completion of the same homework, and a delayed report in its original week. Two repeated UUIDs each produced one detailed row and one summary marker. The endpoint rejected a malformed UUID and accepted a legacy request without a UUID or completion timestamp.

A debug emulator build used the real staging endpoint. Its worker kept a synthetic submission pending with connectivity disabled, then synchronized it after reconnection. A second submission stayed pending after the server rejected it with an intentionally invalid staging workbook setting. The worker retried automatically and acknowledged the same record after the setting was restored.

A private native backup contains all 11 workbook tabs. The reorder was rehearsed on a separate owner-only copy of that backup. After staging passed and production samples matched the backup, the Sheets API moved production's 21 weekly blocks as whole rows. The week beginning November 29, 2026, is first and the week beginning July 12, 2026, is last. Sampled values, formula fields, notes, and formats matched across the move. Production workbook sharing is Restricted.

The staging web app uses anonymous transport because Android does not sign into Google. The GET handler returns service metadata only. The POST handler validates activity type and UUID and escapes formula-leading text. These checks do not authenticate student identity. An anonymously accessible production deployment would accept plausible forged submissions and consume the owner's execution quota. The private workbook protects direct reads independently of web app posting permissions.


The replacement production web app is active with anonymous transport. An unauthenticated health request returned protocol 2. A synthetic production submission was posted twice with the same ID and both responses acknowledged it. The workbook contains exactly one corresponding row in the separate QA Production Probe tab and no corresponding marker in General. The workbook is still owner-only. The original deployment URL remains unavailable, so installed releases pointing to it need an app update to use the replacement endpoint.


The signed Android bundle for version 0.4.8 (version code 23) matched the prior upload certificate. Google Play accepted it and shows it as available to internal testers. The production Play track was left untouched. Play reported advisory warnings for missing deobfuscation and native debug symbols. The in-place Play upgrade and recovery of queued records on a real student installation remain to be confirmed on a tester phone.


On the owner’s phone, Android reported `INSTALL_FAILED_UPDATE_INCOMPATIBLE` when Play tried to replace the installed 0.4.7. The installed APK was signed with the desktop Android debug certificate. Its certificate matched the local debug build, while Android rejected the differently signed Play build. After backing up the phone’s app data, a 0.4.8 debug APK using the production endpoint and the matching certificate installed over 0.4.7 by USB. All five pending reports were imported, acknowledged and verified as single detailed spreadsheet rows, with their saved timestamps preserved. This verifies the in-place recovery path for that sideloaded installation. A Play-to-Play upgrade still needs an existing Play-signed installation for verification.
