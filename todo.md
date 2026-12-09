Remaining release work

WinDroid Pro is an active development project. A successful build is only one part of release qualification. The current implementation scope and known limitations are documented in README.md and PRODUCTION_READINESS.md.

Release and qualification tasks

- Complete physical-device acceptance testing across the Android versions and GPU families the project intends to support.
- Record repeatable application compatibility results, including failures and useful diagnostics.
- Validate native dependencies on devices using 16 KB memory pages. Do not claim support until the bundled libraries have been checked or rebuilt as required.
- Create a production signing key outside the repository and configure the approved CI secret storage.
- Verify runtime source, version, checksums, licenses, and build provenance before distributing runtime artifacts.
- Confirm that every user-facing setting changes real runtime behavior and that unsupported features are clearly identified.
- Complete USB permission, descriptor ownership, transfer timeout, and physical-device validation before claiming Windows USB passthrough.
- Keep documentation, release notes, and feature claims aligned with tested behavior.

Known scope limits

Windows USB driver passthrough and the original WSL and service-manager concepts are not part of the verified runtime workflow. Do not describe them as implemented until a real backend and end-to-end tests exist.
