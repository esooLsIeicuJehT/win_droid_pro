WinDroid Pro
============

A practical Windows application runtime for ARM64 Android

WinDroid Pro is an Android application for running compatible Windows software through a bundled Wine-based runtime and ARM translation components. It combines runtime setup, container management, a Windows desktop session, game and application importing, graphics profiles, and touch and controller configuration in one interface.

The project is under active development. Compatibility depends on the Windows application, its dependencies, the Android device, available memory, graphics drivers, and the selected runtime configuration. A successful Android build does not prove that a particular Windows application will run correctly.

Project status
--------------

This repository contains an actively developed implementation and a documented release qualification process. It should not be treated as a finished, universally compatible Windows emulator. Check the production readiness document and the latest CI results before distributing a build.

Implemented functionality
-------------------------

- Runtime setup using the pinned upstream runtime source.
- Wine container creation, configuration, launch, and removal.
- Container data persistence through the application database.
- Importing extracted Windows application and game folders through Android's document picker.
- Shared imported game folders that can be accessed by supported containers.
- Launching imported executables from the application library.
- A Windows desktop session with display, audio, touch, keyboard, and controller integration.
- Runtime profiles for different graphics compatibility and performance trade-offs.
- Advanced runtime configuration for supported engine options.
- Android USB device discovery and listing.

Feature boundaries
------------------

Some concepts from the original project remain planned work rather than completed runtime features. In particular, Windows USB driver passthrough is not currently implemented. Listing a USB device in Android does not mean that a Windows guest can use it. WSL behavior, Windows service management, and other simulated or incomplete integrations must not be represented as working features.

The application does not emulate console operating systems or console hardware. It is intended for compatible Windows software only.

Compatibility and performance
-----------------------------

There is no universal compatibility guarantee. Older or less demanding applications are generally more appropriate for initial testing than modern games with demanding graphics, memory, driver, or anti-cheat requirements.

Graphics profiles are starting points, not promises of performance. The best profile depends on the device GPU, Android graphics stack, Vulkan support, driver implementation, and the application being tested. If a title fails to start, test a lower resolution and the compatibility profile before changing multiple settings at once.

Root access is not a general requirement for the documented application workflow. Device-specific behavior should be recorded in test reports without putting an individual contributor's hardware identifiers, build fingerprints, serial numbers, or private configuration in public documentation.

Getting started
---------------

1. Install the required desktop build tools listed in the build instructions.
2. Clone this repository with its pinned runtime submodule.
3. Build the debug application and run the automated tests.
4. Verify the runtime payload included in the APK.
5. Install the APK on a supported ARM64 Android device.
6. Open the application and complete the runtime setup.
7. Create a container and launch its Windows desktop.
8. Import a complete, already-extracted application folder through the game library.
9. Select the executable and the container in which it should run.
10. Record the application name, runtime profile, device class, result, and any useful diagnostics when testing compatibility.

Build from source
-----------------

Clone the repository and its submodules:

```sh
git clone --recurse-submodules https://github.com/esooLsIeicuJehT/win_droid_pro.git
cd win_droid_pro/WinDroidPro
```

Install the Python tooling used by the project:

```sh
python3 -m pip install -r scripts/requirements.txt
```

Build and run the unit tests:

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

Verify the runtime payload in the generated APK:

```sh
python3 scripts/verify_runtime.py app/build/outputs/apk/debug/app-debug.apk
```

The supported build environment currently requires JDK 17, Python 3.10 or later, Android SDK 35, Android NDK 27.2.12479018, and CMake 3.22.1. Refer to the detailed build instructions for setup, environment variables, troubleshooting, and release builds.

You can also use the repository's GitHub Actions workflow to build a debug APK. Download the artifact only after the workflow has completed successfully and review its logs if any verification step fails.

Documentation
-------------

- Build instructions: WinDroidPro/BUILD_INSTRUCTIONS.md
- Build from an Android device: BUILD_ON_ANDROID.md
- Quick start: WinDroidPro/QUICK_START.md
- User guide: WinDroidPro/USER_GUIDE.md
- Test plan: WinDroidPro/TEST_PLAN.md
- Production readiness and release blockers: PRODUCTION_READINESS.md
- Deployment guidance: WinDroidPro/DEPLOYMENT_GUIDE.md
- Third-party licenses: THIRD_PARTY_NOTICES.md

Security and privacy
--------------------

Do not commit signing keys, passwords, access tokens, personal device identifiers, private paths, diagnostic dumps containing personal information, or local build configuration. Keep release credentials in an approved secret store and outside source control.

Before sharing a diagnostic report, review it for device identifiers, usernames, file paths, installed application names, and other information that should not be public. Public test reports should contain only the technical details needed to reproduce a result.

Runtime components and licensing
--------------------------------

WinDroid Pro integrates upstream runtime components that retain their own licenses and distribution requirements. The application repository license does not automatically apply to Wine, Box64, graphics drivers, translation layers, or other bundled dependencies. Review THIRD_PARTY_NOTICES.md and the pinned upstream source before redistributing a build.

The runtime source is included as a pinned submodule. Keep the pin and its provenance documentation synchronized when updating the runtime.

Release policy
--------------

A release must not be described as production-ready until the runtime payload has verified provenance, release signing is configured securely, automated checks pass, the supported application workflows have been tested on physical hardware, and every advertised feature works end to end.

See PRODUCTION_READINESS.md for the release gate and remaining qualification work.

Contributing
------------

Contributions should include a clear description of the user-facing change, relevant test coverage, and any compatibility or licensing impact. Avoid claiming support based only on a successful compile. Report verified behavior separately from assumptions and untested behavior.

License
-------

See LICENSE for the application license and THIRD_PARTY_NOTICES.md for upstream component licenses and attribution.
