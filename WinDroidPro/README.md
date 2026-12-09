WinDroid Pro Android project

This directory contains the Android Studio project.

Start with the repository README for the project overview, implemented features, compatibility limits, security guidance, and licensing information.

Project guides

- Build instructions: BUILD_INSTRUCTIONS.md
- Quick start: QUICK_START.md
- User guide: USER_GUIDE.md
- Device test plan: TEST_PLAN.md
- Deployment guide: DEPLOYMENT_GUIDE.md

Project structure

The :app module contains the Android application, user interface, database, and application integration.

The :runtime module prepares the runtime source and assets from the pinned vendor/winlator submodule. Keep the upstream revision and its license notices in sync when changing runtime components.

A successful build confirms that the project compiled. It does not establish compatibility with every Windows application or Android device.
