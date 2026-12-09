WinDroid Pro production readiness

Current status: pre-production. Do not publish this project as a production-ready Windows emulator until the release gates below have been completed and documented.

A successful debug build is useful evidence that the source compiles. It does not prove that the runtime can install, that a Windows application can launch, or that the experience is stable on supported hardware.

Completed hardening recorded in this branch

- The build workflow uses supported GitHub Actions and builds from the Android project directory.
- Unit tests, Android lint, native compilation, and debug APK assembly are included in the automated build process.
- Release signing credentials are no longer stored in source code.
- A previously committed signing key was removed from the current source tree. Because it remains in repository history, it must be treated as compromised and must never be used for a release.
- Runtime verification checks required payloads and rejects missing, undersized, or incorrectly formatted archives.
- Runtime extraction rejects path traversal, links, unsupported entry types, excessive entry counts, and excessive expanded size.
- USB JNI entry points validate transfer parameters and Java buffer bounds before native I/O.
- Native library loading reports failure instead of leaving callers waiting indefinitely.
- Unneeded legacy storage, package installation, foreground service, and broad file provider access were removed.
- UI actions that previously implied a successful launch without starting a process were corrected.
- Simulated WSL behavior is no longer presented as a working feature.
- Native Wine initialization does not report success unless the runtime executable is available.

Release gates

1. Runtime source and payload

- Confirm the pinned upstream source revision and the exact runtime components included in the build.
- Record source, version, checksum, license, and build provenance for every distributed runtime component.
- Verify that the Wine, Box64, graphics, audio, and translation components form a compatible runtime stack.
- Ensure the build fails when required runtime content is absent or invalid.
- Retain a reproducible process for preparing and verifying the runtime payload.

2. Runtime installation and application launch

- Install runtime components into application-private storage.
- Verify executable permissions and runtime library search paths.
- Create and initialize a complete Wine prefix.
- Launch a selected Windows executable through a supervised process lifecycle.
- Capture useful output, exit status, and actionable errors.
- Support process cancellation and cleanup.
- Confirm that failed or interrupted setup can be retried without damaging existing container data.

3. Graphics integration

- Verify each supported graphics backend on the GPU families claimed by the project.
- Install graphics translation components into the correct Wine prefix locations.
- Check Vulkan and OpenGL capabilities before enabling a backend.
- Verify fallback behavior when a graphics API or driver is unavailable.
- Publish only tested graphics profiles and compatibility claims.

4. Container lifecycle

- Confirm that container creation provisions a complete and usable prefix.
- Track meaningful states such as provisioning, ready, running, failed, and stopped.
- Prevent launch when provisioning has not completed.
- Persist useful launch results and diagnostics.
- Test container update, export, import, deletion, and recovery.

5. Application library

- Verify importing complete application folders through Android's document picker.
- Preserve supporting files and folder structure.
- Persist imported application records correctly.
- Confirm that the Run action starts the selected executable in the selected container.
- Report launch failures rather than showing a success message when no process starts.

6. Settings and user interface

- Verify that every visible setting is persisted and applied to the runtime.
- Remove controls that are decorative, unsupported, or only change temporary interface state.
- Explain advanced settings in plain language.
- Make unsupported features visibly unavailable rather than implying that they work.

7. USB support

- Use Android USB permission requests and owned file descriptors.
- Verify attach, detach, claim, release, control transfer, and bulk transfer behavior on physical hardware.
- Add timeouts and cancellation for blocking operations.
- Document tested device classes and limitations.
- Do not advertise Windows guest USB passthrough until the guest integration exists and passes end-to-end tests.

8. Signing and software supply chain

- Generate a new production signing key outside the repository.
- Store signing credentials only in an approved secret store.
- Verify APK signatures and generate release checksums.
- Record dependency and runtime provenance.
- Include all required third-party notices and corresponding source availability.

9. Release automation

- Require tests, lint, runtime integrity checks, and signed artifact verification before publishing.
- Prevent release publication when a required check fails.
- Keep debug and production signing credentials separate.
- Retain build logs and release metadata.

10. Device qualification

- Test clean installation, first launch, runtime setup, container creation, application launch, and cleanup on physical ARM64 Android devices.
- Test every Android version and GPU family the project claims to support.
- Validate native libraries on devices using both 4 KB and 16 KB memory pages before claiming support for both.
- Record crashes, application-not-responding events, memory use, storage requirements, and repeatable compatibility results.
- Remove personal identifiers and private device details from any public test report.

Known feature boundaries

Android USB device discovery is not the same as Windows USB passthrough. WSL and Windows service-manager concepts from the original design are not verified runtime features. Do not advertise them as implemented until a real backend and end-to-end tests exist.

Release decision

A production release is acceptable only when the runtime source and payload are verified, automated checks pass, release signing is external to source control, supported hardware has completed acceptance testing, and every advertised feature works end to end.

Record the evidence for each release gate. If a requirement has not been tested, mark it as not tested rather than assuming that it works.
