WinDroid Pro
============

A Windows application runtime for ARM64 Android

WinDroid Pro brings a Wine-based Windows application environment to Android. The project combines an Android interface with an integrated runtime engine, container management, application importing, graphics configuration, and a desktop session.

WinDroid Pro is actively developed. It is not a universal Windows emulator, and compatibility varies with the application, its dependencies, Android version, device hardware, graphics drivers, available memory, and runtime configuration. A successful build does not prove that a Windows application will run correctly.

Project status
--------------

This repository is a development project undergoing engineering, security, compatibility, and licensing work. Do not treat an APK as a production release unless its exact build has passed the release checks and device qualification described in PRODUCTION_READINESS.md.

The current Android project targets API 28 to preserve its existing runtime execution model. This is a significant compatibility and security limitation that must be addressed or explicitly justified before a broad public release. The current configuration should not be assumed suitable for Google Play distribution.

What the project is designed to do
----------------------------------

- Prepare the Wine-based runtime in application-private storage.
- Create and manage Windows application containers.
- Import extracted Windows application folders through Android's document picker.
- Keep imported application files available to supported containers.
- Launch compatible Windows executables through the integrated engine.
- Provide a Windows desktop session with display and input integration.
- Offer graphics and runtime configuration options.
- Discover supported USB devices through Android's USB host APIs.

Feature boundaries
------------------

Android USB discovery is not Windows guest USB passthrough. A device appearing in the Android device list does not mean a Windows application can use it.

The original project also contains service-management and WSL concepts. These must not be described as working Windows services or a Linux userspace environment unless the required backend is present and tested end to end. The WSL interface intentionally reports that its backend is unavailable.

The application is for compatible Windows software. It does not emulate console operating systems or console hardware.

Compatibility and performance
-----------------------------

There is no universal compatibility guarantee. Begin testing with applications that have modest graphics and memory requirements. Modern games may depend on unsupported drivers, Windows components, anti-cheat systems, or graphics features.

Graphics profiles are configuration starting points, not performance guarantees. Results depend on the device GPU, Android graphics stack, Vulkan and OpenGL support, driver implementation, and the application itself. Change one setting at a time and record the result.

Root access is not a general requirement for the documented application workflow. Do not publish personal device identifiers, build fingerprints, serial numbers, private paths, or unredacted diagnostic logs in public reports.

Getting started
---------------

1. Review the build requirements and known limitations.
2. Clone the repository with its pinned runtime submodule.
3. Build the debug application and run the automated checks.
4. Verify the runtime payload included in the APK.
5. Install the debug APK on a supported ARM64 Android device.
6. Complete runtime setup.
7. Create a container and open its desktop session.
8. Import a complete, already-extracted Windows application folder.
9. Select the executable and the container in which it should run.
10. Record compatibility results and relevant sanitized diagnostics.

Build from source
-----------------

Clone the repository and its submodules:

```sh
git clone --recurse-submodules https://github.com/esooLsIeicuJehT/win_droid_pro.git
cd win_droid_pro/WinDroidPro
```

Install the Python tooling:

```sh
python3 -m pip install -r scripts/requirements.txt
```

Build and test:

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest :runtime:testDebugUnitTest :app:lintDebug
```

Verify the packaged runtime:

```sh
python3 scripts/verify_runtime.py app/build/outputs/apk/debug/app-debug.apk
```

The current build configuration uses JDK 17, Python 3.10 or later, Android SDK 35, Android NDK 27.2.12479018, and CMake 3.22.1. Review WinDroidPro/BUILD_INSTRUCTIONS.md for environment setup and troubleshooting.

The GitHub Actions workflow builds debug variants and uploads artifacts only after its build and verification steps succeed. A failed or cancelled workflow is not a usable release artifact.

Documentation
-------------

- Build instructions: WinDroidPro/BUILD_INSTRUCTIONS.md
- Build from an Android device: BUILD_ON_ANDROID.md
- Quick start: WinDroidPro/QUICK_START.md
- User guide: WinDroidPro/USER_GUIDE.md
- Test plan: WinDroidPro/TEST_PLAN.md
- Production readiness and release blockers: PRODUCTION_READINESS.md
- Deployment guidance: WinDroidPro/DEPLOYMENT_GUIDE.md
- Third-party software notices: THIRD_PARTY_NOTICES.md
- Project licensing policy: LICENSE_POLICY.md
- Security reporting: SECURITY.md
- Contribution guide: CONTRIBUTING.md

Security and privacy
--------------------

Do not commit signing keys, passwords, access tokens, private device identifiers, private paths, diagnostic dumps containing personal information, or local build configuration.

Review diagnostic reports before sharing them. Remove serial numbers, account names, usernames, private file paths, tokens, and unrelated personal information. Public reports should contain only the technical details needed to reproduce a problem.

Release credentials must remain outside source control. A previously committed signing key was identified in repository history and must be considered compromised. Never use that key to sign a release. Generate a new production key and protect it independently.

Runtime components and licensing
--------------------------------

The root LICENSE applies to original project material that the project is entitled to license under MIT. It does not relicense the Winlator engine, Wine, Box64, Mesa, graphics drivers, translation layers, Android dependencies, or other third-party components.

Each bundled component keeps its own license and redistribution requirements. Review THIRD_PARTY_NOTICES.md and LICENSE_POLICY.md. The component inventory is not yet a completed compliance certification. Exact versions, checksums, notices, corresponding source obligations, and the contents of each release APK must be audited before distribution.

Release policy
--------------

Do not describe a build as production-ready until:

- The runtime source and every distributed binary have verified provenance.
- The full dependency and runtime license review is complete.
- The app's Android target and permission model have passed security review.
- Release signing uses a newly generated key stored outside source control.
- Automated tests, lint, native checks, and runtime integrity verification pass.
- The supported workflows have been tested on physical hardware.
- Advertised features work end to end and unsupported features are clearly identified.
- The exact APK, checksums, notices, source availability, and build provenance are retained with the release.

See PRODUCTION_READINESS.md for the release gates and outstanding work.

Contributing
------------

Contributions should explain the user problem, implementation, tests, known limitations, and any compatibility or licensing impact. Avoid claiming support based only on a successful compile. Report verified behavior separately from assumptions and untested behavior.

See CONTRIBUTING.md before opening a pull request.

License
-------

See LICENSE for original WinDroid Pro material, LICENSE_POLICY.md for the project licensing boundary, and THIRD_PARTY_NOTICES.md for upstream components and their separate obligations.
