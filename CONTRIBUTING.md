Contributing to WinDroid Pro
============================

Thanks for helping improve the project. Useful contributions are specific, reproducible, and honest about what has and has not been tested.

Before opening a pull request

- Check the existing issues and pull requests for related work.
- Keep changes focused. Separate unrelated cleanup from behavior changes.
- Do not commit signing keys, passwords, access tokens, personal device identifiers, private paths, generated runtime archives, or proprietary files.
- Check the license of every source file, binary, font, image, and other asset you add.
- Do not describe a feature as working unless its real implementation and test evidence are included.

Code and documentation

- Prefer clear names and straightforward control flow.
- Write comments to explain intent, constraints, or non-obvious decisions. Avoid comments that merely repeat the code.
- Keep user-facing messages calm, specific, and actionable.
- Preserve JNI names, manifest contracts, database compatibility, and upstream interfaces unless the change deliberately updates every dependent call site.
- Keep public documentation free of personal device details and private development paths.
- Use plain headings and readable lists. Keep code, commands, paths, and identifiers exact.

Testing

Run the checks relevant to your change from the WinDroidPro directory:

```sh
python3 -m pip install -r scripts/requirements.txt
./gradlew :app:testDebugUnitTest :runtime:testDebugUnitTest :app:lintDebug
./gradlew :app:assembleDebug
```

For runtime packaging changes, also run:

```sh
python3 scripts/verify_runtime.py app/build/outputs/apk/debug/app-debug.apk
```

A successful build is not proof of end-to-end compatibility. For changes that affect runtime setup, graphics, input, audio, containers, or application launching, include physical-device test results when available. Clearly label anything that has not been tested.

Pull request description

Explain the user problem, the implementation, important trade-offs, tests run, device classes tested, known limitations, and any license or dependency impact. Include before-and-after screenshots only when they help explain a user-visible change.

Licensing

By submitting a contribution, you confirm that you have the right to submit it under the project licensing policy. See LICENSE_POLICY.md and THIRD_PARTY_NOTICES.md before adding upstream code or distributable assets.
