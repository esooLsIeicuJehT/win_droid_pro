Distribution and deployment

Build the application using BUILD_INSTRUCTIONS.md and run the automated checks before distributing an APK.

Release signing

Release APKs are unsigned by default. Sign them with a private key generated and stored outside the repository. Keep signing credentials in an approved secret store. Never commit a keystore, signing password, access token, or private key.

Use the same signing identity for future updates. If the signing key is lost, users may not be able to install an update over an existing installation.

Release verification

Before publishing a build:

1. Confirm that the intended source revision and runtime submodule revision are recorded.
2. Run unit tests, Android lint, native compilation, and runtime payload verification.
3. Confirm that all runtime components have documented sources, versions, checksums, and licenses.
4. Sign the APK using the approved release key.
5. Verify the APK signature and generate a SHA-256 checksum.
6. Install the signed APK on physical ARM64 Android hardware.
7. Complete the relevant checks in TEST_PLAN.md.
8. Review THIRD_PARTY_NOTICES.md and include required notices with the distribution.

Do not describe an application or device combination as supported unless it has been tested. Do not describe the project as production-ready while any release blocker in PRODUCTION_READINESS.md remains unresolved.

Distribution format

The current runtime is intended for sideloaded APK distribution. Review Android platform requirements and the target distribution channel before changing the target SDK or packaging model.

Keep the source revision, build instructions, runtime provenance, license notices, checksum, and release notes available alongside each published version.
