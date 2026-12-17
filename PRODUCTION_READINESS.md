WinDroid Pro production readiness
===================================

Current status: pre-production and not release-cleared.

The latest verified master workflow run on 2026-12-17 passed both Android build matrix variants, including unit tests, lint, binary relocation checks, and runtime packaging verification. This confirms the automated checks for that commit; it does not prove that the runtime installs, a Windows application launches, or the experience is stable on supported hardware.

Verified repository observations

- The root project contains an MIT license for original project material.
- The Winlator engine is included as a pinned submodule at 3981d86efa4f333b2a34a7da8b6521476cd8c8b9 and has its own LGPL 2.1 license.
- Release signing values are read from Gradle properties or environment variables rather than literal passwords in the current app build file.
- The build workflow includes unit tests, lint, binary relocation checks, runtime APK verification, and debug artifact upload.
- The latest verified CI run passed both configured build variants. Physical-device and end-to-end runtime validation remain outstanding.
- The service manager source contained an invalid reference to an undefined action variable. This branch corrects that implementation and makes its errors more useful.
- The Android manifest used a tools:ignore attribute without declaring the tools XML namespace. This branch corrects the namespace declaration.
- The manifest still requests legacy external storage permissions. Their necessity and replacement must be reviewed before a release.
- The app currently targets Android API 28 to preserve the existing runtime execution model. This is a major release limitation and requires an explicit security and distribution decision.
- A signing key was previously committed to repository history. Treat it as compromised even though it is not present in the current source tree. Generate a new production key.

Release gates

1. Runtime source and payload

- Confirm the pinned upstream source revision and the exact runtime components included in the build.
- Record source, version, checksum, license, and build provenance for every distributed runtime component.
- Verify that Wine, Box64, graphics, audio, and translation components form a compatible runtime stack.
- Ensure the build fails when required runtime content is absent or invalid.
- Retain a reproducible process for preparing and verifying the runtime payload.
- Confirm that the runtime archives in the repository are complete, non-placeholder files and that the APK contains the expected payload.

2. Runtime installation and application launch

- Install runtime components into application-private storage.
- Verify executable permissions and runtime library search paths.
- Create and initialize a complete Wine prefix.
- Launch a selected Windows executable through a supervised process lifecycle.
- Capture useful output, exit status, and actionable errors.
- Support process cancellation and cleanup.
- Confirm that failed or interrupted setup can be retried without damaging existing container data.
- Test first-run setup, upgrades, rollback, interrupted installation, and recovery with real APKs.

3. Android platform and security model

- Resolve the API 28 target SDK limitation. Do not simply raise targetSdk without testing the runtime's executable-memory and linker behavior on supported Android releases.
- Decide whether the project is sideload-only or intends to support Google Play. Document the consequences of that choice.
- Review all manifest permissions and remove permissions that are not required by a verified feature.
- Replace legacy shared-storage access with the Storage Access Framework or app-private storage wherever possible.
- Review every exported activity, receiver, service, provider, intent filter, and file-sharing path.
- Require explicit Android USB permission and validate the lifetime and ownership of every file descriptor.
- Review network access, imported executable handling, archive extraction, path validation, and native entry points.
- The current container networking toggle only changes Windows Internet Settings proxy values. It does not block direct sockets or provide a network sandbox. Do not use it as a security boundary for untrusted applications.
- Test the app under current Android background execution, notification, and foreground-service rules.

4. Graphics integration

- Verify each supported graphics backend on the GPU families claimed by the project.
- Install graphics translation components into the correct Wine prefix locations.
- Check Vulkan and OpenGL capabilities before enabling a backend.
- Verify fallback behavior when a graphics API or driver is unavailable.
- Publish only tested graphics profiles and compatibility claims.
- Test driver changes, shader cache behavior, resolution changes, and application shutdown.

5. Container lifecycle

- Confirm that container creation provisions a complete and usable prefix.
- Track meaningful states such as provisioning, ready, running, failed, and stopped.
- Prevent launch when provisioning has not completed.
- Persist useful launch results and diagnostics.
- Test container update, export, import, deletion, and recovery.
- Verify that user data survives application upgrades and failed runtime updates.

6. Application library

- Verify importing complete application folders through Android's document picker.
- Preserve supporting files and folder structure.
- Persist imported application records correctly.
- Confirm that the Run action starts the selected executable in the selected container.
- Report launch failures rather than showing a success message when no process starts.
- Test filenames with spaces, Unicode, long paths, missing files, and revoked document permissions.

7. Input, audio, and USB

- Test touch, mouse, keyboard, gamepad, clipboard, audio output, and audio input separately.
- Verify attach, detach, claim, release, control transfer, and bulk transfer behavior on physical USB hardware.
- Native USB reads use a 250 ms poll timeout and retry sentinel. The Kotlin read loop checks coroutine cancellation between native calls, limiting cancellation delay to approximately one poll interval under normal scheduling. Physical attach, detach, unplug, concurrent close, and transfer tests are still required before treating USB as production-ready.
- Document tested device classes and limitations.
- Do not advertise Windows guest USB passthrough until guest integration exists and passes end-to-end tests.
- Do not claim audio or controller support based only on the presence of a UI setting or native library.

8. Licensing and software supply chain

- Complete the component-level compliance record described in THIRD_PARTY_NOTICES.md.
- Generate an SPDX or CycloneDX software bill of materials for the exact release APK.
- Record component versions, source revisions, checksums, licenses, copyright notices, modifications, and source availability.
- Include all required upstream license texts and notices in the APK and release bundle.
- Provide corresponding source or written offers when required by the applicable license.
- Review LGPL replacement and relinking obligations for the modified engine and libraries.
- Re-run the audit whenever a submodule pin, runtime archive, Gradle dependency, native library, or asset changes.
- Obtain qualified legal review before commercial or large-scale distribution.

9. Signing and release automation

- Generate a new production signing key outside the repository.
- Store signing credentials only in an approved secret store.
- Verify the final APK signature and signing certificate fingerprint.
- Generate SHA-256 checksums for every release artifact.
- Require tests, lint, runtime integrity checks, license checks, and signed artifact verification before publishing.
- Prevent release publication when a required check fails.
- Keep debug and production signing credentials separate.
- Retain build logs, dependency inventory, SBOM, checksums, and release metadata.

10. Privacy and diagnostics

- Document what data the application collects, stores, transmits, and logs.
- Avoid collecting device identifiers unless a feature genuinely requires them.
- Provide a clear user-controlled diagnostic export with sensitive values redacted by default.
- Do not upload logs or device data without clear user action and disclosure.
- Test deletion and retention behavior for imported files, containers, and diagnostic data.
- Publish a privacy notice before any release that collects or transmits user data.

11. Device qualification

- Test clean installation, first launch, runtime setup, container creation, application launch, and cleanup on physical ARM64 Android devices.
- Test every Android version and GPU family the project claims to support.
- Validate native libraries on devices using both 4 KB and 16 KB memory pages before claiming support for both.
- Record crashes, application-not-responding events, memory use, storage requirements, thermal behavior, and repeatable compatibility results.
- Remove personal identifiers and private device details from any public test report.

Known feature boundaries

Android USB device discovery is not the same as Windows USB passthrough. WSL is not implemented as a Linux userspace backend. The service manager must not be described as a complete Windows service-control implementation until its command execution and real service behavior are verified. Unsupported features must remain clearly identified in the app and documentation.

Release decision

A production release is acceptable only when the runtime source and payload are verified, the Android security model is approved, license obligations are met, automated checks pass, release signing is external to source control, supported hardware has completed acceptance testing, and every advertised feature works end to end.

Record evidence for each gate. If a requirement has not been tested, mark it as not tested rather than assuming that it works.
