Security policy
================

Reporting a vulnerability

Please do not publish passwords, signing keys, access tokens, private diagnostic archives, or details that would put users at risk in a public issue.

Use GitHub's private vulnerability reporting feature for this repository when it is enabled. If private reporting is unavailable, contact the maintainers through a private channel listed on the repository owner's GitHub profile. Do not attach exploit code or sensitive device logs to a public issue.

Supported versions

Security fixes are developed against the latest maintained source branch. Older builds may not receive fixes. Until a stable release and support window are published, no older APK should be assumed to be maintained.

What to include

A useful report includes the affected commit or release, Android version range, reproduction steps, expected and actual behavior, and relevant sanitized logs. Remove account names, device serial numbers, private file paths, tokens, and other personal information before sharing.

Response expectations

The maintainers will acknowledge reports as soon as practical, assess severity and affected versions, and coordinate a fix and disclosure timeline with the reporter. No fixed response-time guarantee is currently offered.

Release security requirements

Production releases must use signing keys stored outside source control, verify the final APK signature, publish SHA-256 checksums, retain build provenance, and pass the release checks documented in PRODUCTION_READINESS.md.
