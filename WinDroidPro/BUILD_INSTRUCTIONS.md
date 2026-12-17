Build instructions

WinDroid Pro is built with Android Studio tooling, Gradle, and a pinned upstream runtime submodule. Use a supported desktop build host or GitHub Actions. Building directly inside a standard Android or Termux environment is not currently supported because the official Android NDK depends on host executables.

Build requirements

- Linux, macOS, or Windows
- JDK 17
- Python 3.10 or later
- Android SDK platform 35
- Android build tools 34.0.0
- Android NDK 27.2.12479018
- CMake 3.22.1
- Git with submodule support

First build

Run these commands from the repository root:

```sh
git submodule update --init --recursive
cd WinDroidPro
python3 -m pip install -r scripts/requirements.txt
sdkmanager "platforms;android-35" "build-tools;34.0.0" "platform-tools" "ndk;27.2.12479018" "cmake;3.22.1"
sdkmanager --licenses
```

Set JAVA_HOME to your JDK 17 installation and ANDROID_HOME to your Android SDK directory. You can also create an ignored local.properties file containing the absolute SDK path.

On Windows, use gradlew.bat. If the Python executable is named python rather than python3, set WINDROID_PYTHON=python.

Run the checks and build a debug APK:

```sh
python3 -m unittest discover -s scripts -p 'test_*.py' -v
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
python3 scripts/verify_runtime.py app/build/outputs/apk/debug/app-debug.apk
```

The debug APK is written to app/build/outputs/apk/debug/app-debug.apk. The first build downloads Gradle and dependency artifacts, prepares the pinned runtime, relocates required runtime paths, and compiles native code. Allow several gigabytes of free build storage.

Runtime source and reproducibility

The runtime preparation process expects the pinned upstream submodule revision. Review the upstream changes and all local patches together whenever the pin is updated. Do not update the runtime revision without reviewing licensing, native compatibility, binary relocation, and the runtime verification tests.

The application ID and runtime directory names are part of the runtime integration. Changing com.windroidpro or the rfs runtime directory requires reviewing guest executable paths and the path relocation logic. Preserve the existing relocation constraints unless the binary patching process is redesigned and tested.

Optional diagnostic build

To build the separate diagnostic installation, add -PwindroidCheck=true to the Gradle command. This produces WinDroid Pro Check with a separate application ID and private runtime directory. It requires its own runtime setup and does not share containers or imported applications with the main installation.

Release build

The release variant is signed by Gradle using a production keystore supplied outside source control. Before the first release, create a keystore only if this application has not already been distributed. If an earlier release exists, use the same signing identity so users can install updates.

Keep the keystore in a protected location outside the repository and make a secure backup. Do not commit the keystore, passwords, or signing properties. Configure these environment variables in the shell or release build environment:

- WINDROID_RELEASE_STORE_FILE: absolute path to the keystore file.
- WINDROID_RELEASE_STORE_PASSWORD: keystore password.
- WINDROID_RELEASE_KEY_ALIAS: alias of the signing key.
- WINDROID_RELEASE_KEY_PASSWORD: signing key password.

For a first release only, a keystore can be created with keytool:

```sh
mkdir -p "$HOME/.keys"
keytool -genkeypair -v \
  -keystore "$HOME/.keys/windroid-release.jks" \
  -alias windroid-release \
  -keyalg RSA -keysize 4096 -validity 10000
```

Set the four environment variables using your own values, then build:

```sh
export WINDROID_RELEASE_STORE_FILE="$HOME/.keys/windroid-release.jks"
export WINDROID_RELEASE_STORE_PASSWORD="your-keystore-password"
export WINDROID_RELEASE_KEY_ALIAS="windroid-release"
export WINDROID_RELEASE_KEY_PASSWORD="your-key-password"
./gradlew :app:assembleRelease
```

Use a secrets manager or protected CI secrets for automated builds. Avoid placing passwords directly in shell history or committed Gradle property files. The release build fails before packaging if the required values are missing or the keystore file does not exist.

Verify the generated APK signature with the Android SDK build tools:

```sh
apksigner verify --verbose --print-certs app/build/outputs/apk/release/app-release.apk
```

Keep the signing identity and keystore backup for the lifetime of the application. Losing the key can prevent existing installations from receiving updates.

GitHub Actions

The Build APK workflow checks out the repository and submodules, installs the required build tools, runs automated tests and lint, builds the APK, verifies runtime contents, and uploads build artifacts. Review the complete workflow result and logs before using an artifact.

A successful CI run confirms that the configured checks passed. It does not replace physical-device acceptance testing or establish compatibility with every Windows application.
