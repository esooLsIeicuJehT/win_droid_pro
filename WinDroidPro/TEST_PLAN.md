WinDroid Pro validation plan

Automated checks

Run the following checks from the WinDroidPro project directory.

- Host-side script tests: python3 -m unittest discover -s scripts -p 'test_*.py' -v
- Application unit tests: ./gradlew :app:testDebugUnitTest
- Runtime unit tests: ./gradlew :runtime:testDebugUnitTest
- Android build and lint: ./gradlew :app:assembleDebug :app:lintDebug
- Runtime payload verification: python3 scripts/verify_runtime.py app/build/outputs/apk/debug/app-debug.apk

The checks cover archive handling, native library preparation, path safety, Windows filename validation, import behavior, startup diagnostics, Android packaging, and required runtime assets.

Physical device acceptance

A successful build does not replace testing on physical ARM64 Android hardware. Run these checks on each Android version and GPU family the project intends to support.

Before testing, record the device model, Android version, physical memory, GPU and driver, Vulkan support, kernel page size, APK version, and signing certificate. Keep this information in controlled test records. Remove serial numbers, account identifiers, private paths, and other personal data before publishing a report.

Installation and runtime setup

- Install the APK on a clean test device.
- Confirm that the home screen opens without a crash.
- Complete runtime setup and confirm that readiness remains after restarting the application.
- Confirm that low storage produces a useful error.
- Interrupt setup by force stopping the application, then reopen it and retry.
- Confirm that existing container data remains intact during a runtime update.

Container and desktop behavior

- Create a container using each supported graphics profile.
- Confirm that the Windows desktop opens.
- Test touch, keyboard, mouse, controller input, audio, rotation, suspend, resume, and clean session exit.
- Confirm that a container cannot be launched while provisioning has failed or is incomplete.
- Remove a test container and confirm that its private files are removed without deleting shared imported application folders.

Application import and launch

- Import a complete folder containing an executable, supporting DLL, and data file.
- Confirm that the folder structure is preserved.
- Launch the executable from the application library.
- Import and run a standalone installer where supported.
- Import the same folder more than once and confirm that one import does not overwrite another.
- Cancel the document picker, deny access, rotate during import, and test invalid Windows filenames.
- Confirm that interrupted imports do not leave visible partial entries.

Startup diagnostics

- Confirm that startup stage and elapsed time are displayed.
- Confirm that a slow start offers wait, report, and exit actions.
- Confirm that exiting the wait screen preserves the container.
- Reopen the saved report from the home screen after restarting the application.
- Reproduce an executable or process startup failure and confirm that the application displays a useful error instead of an endless loading state.

Graphics and compatibility

- Test each graphics profile on every supported GPU family.
- Confirm that Vulkan capability checks prevent unsupported backends from being selected.
- Test a lightweight Windows application before testing demanding games.
- Record application name and version, profile, resolution, observed behavior, crash details, and repeatability.
- Test fallback behavior when Vulkan is unavailable or initialization fails.

USB behavior

- Confirm that Android device discovery and permission requests work.
- Verify descriptor ownership and cleanup.
- Test interface claim and release, control transfers, bulk transfers, timeouts, cancellation, device removal, and reconnection.
- Do not claim Windows guest USB passthrough until a real guest integration is implemented and verified.

Memory page-size and native library checks

- Record the kernel memory page size on each test device.
- Validate all bundled native libraries on 4 KB and 16 KB page-size devices before claiming support for both.
- Rebuild or replace incompatible upstream binaries and retain provenance for each replacement.

Reporting results

For each test, mark the result as passed, failed, blocked, or not tested. Include reproduction steps and relevant logs for failures. Distinguish observed results from assumptions. A successful desktop launch does not establish compatibility with every Windows application.
