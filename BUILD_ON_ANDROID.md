Building from an Android device

The supported build path for this project is GitHub Actions or a desktop Linux, macOS, or Windows environment with the required Android build tools.

To build through GitHub Actions:

1. Open the WinDroid Pro repository on GitHub.
2. Open the Actions tab.
3. Select the APK build workflow.
4. Choose the branch you want to build.
5. Start the workflow and wait for every job to finish.
6. Download the APK artifact from the successful workflow run.
7. Review the workflow logs and verify the artifact before installing it.

The official Android NDK relies on host executables that are not supported in a standard Android or Termux environment. Building directly inside Termux is not currently a supported workflow. A separate Termux toolchain port would need its own implementation and testing.

For a reproducible desktop build, follow WinDroidPro/BUILD_INSTRUCTIONS.md. For installation and application setup, follow WinDroidPro/USER_GUIDE.md.
