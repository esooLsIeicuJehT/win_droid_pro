Third-party software and license notices
==========================================

WinDroid Pro is a combined application. Its top-level MIT license applies only to original project material that the project is legally entitled to license under MIT. It does not replace, extend, or override the licenses of upstream code, bundled binaries, fonts, assets, runtime components, or Android dependencies.

This file is an inventory of known upstream projects, not a certification that every binary in every build has completed license review. A component must not be shipped until its exact version, source revision, license, notices, source-availability obligations, and redistribution terms have been verified.

Upstream engine

The Android application incorporates the Winlator engine from:

https://github.com/brunodev85/winlator-app

Pinned source revision:

3981d86efa4f333b2a34a7da8b6521476cd8c8b9

The repository submodule is located at:

WinDroidPro/vendor/winlator

The checked-in upstream license is LGPL 2.1. Preserve the upstream copyright notices and license text. Review the exact license in the pinned source before preparing a release. The source preparation process in WinDroidPro/scripts/prepare_runtime.py applies project integration changes to a staging copy; it does not change the upstream license.

Known runtime and graphics components

The upstream runtime distribution and source tree identify or may include the following projects. Their presence and exact versions in a particular APK must be confirmed from that APK's runtime manifest and the corresponding source revision.

- Wine: LGPL-family licensing. Verify the exact license files and source obligations for the shipped build.
  https://gitlab.winehq.org/wine/wine
- Box64: MIT.
  https://github.com/ptitSeb/box64
- Mesa and VirGL: multiple licenses may apply to different files and subcomponents.
  https://gitlab.freedesktop.org/mesa/mesa
- DXVK: zlib license.
  https://github.com/doitsujin/dxvk
- VKD3D-Proton: LGPL-family licensing; verify the exact release and notices.
  https://github.com/HansKristian-Work/vkd3d-proton
- Vortek: review the license at the exact pinned revision.
  https://github.com/brunodev85/vortek
- Gladio: review the license at the exact pinned revision.
  https://github.com/brunodev85/gladio
- Winlator runtime distribution and glibc patches: review the license and notices for the exact source and binary set.
  https://github.com/brunodev85/winlator
- PulseAudio, FluidSynth, libadrenotools, Vulkan layers, graphics drivers, and other transitive libraries may be included by upstream. Identify each shipped component and retain its own license and notices.

Android and build dependencies

The application also uses AndroidX, Kotlin, Jetpack Compose, Hilt, Room, Kotlin Coroutines, Gradle plugins, Android build tools, and other dependencies declared in the Gradle build files. Their licenses and transitive dependencies must be collected from the resolved dependency graph for each release. Do not infer a complete inventory from the direct dependency declarations alone.

Required release compliance record

For every component included in a release APK, record:

1. Component name and purpose.
2. Exact version, source revision, and download or build origin.
3. SHA-256 checksum of the distributed artifact.
4. SPDX license identifier and the actual license text.
5. Copyright notices and attribution requirements.
6. Whether modifications were made and where those changes can be reviewed.
7. Whether corresponding source must be provided, how it is provided, and for how long.
8. Any patent, trademark, redistribution, or additional notice conditions.
9. The APK paths containing the component and its notices.

Release rules

- Keep upstream license files and copyright notices intact.
- Provide corresponding source when a license requires it. A link to a moving upstream branch is not a substitute for the exact corresponding source.
- For modified LGPL components, provide the required notices, source or written source offer where applicable, and a practical way to replace or relink the covered library as required by the license.
- Do not remove license files merely to reduce APK size.
- Generate a software bill of materials for the exact release artifact and retain it with release records.
- Re-run the license audit whenever a runtime archive, submodule pin, Gradle dependency, native library, or asset changes.
- Do not claim that the project is fully license-cleared until the release compliance record is complete and reviewed.

For the project-wide licensing boundary and contributor guidance, see LICENSE_POLICY.md.
