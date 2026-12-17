Using WinDroid Pro

Installation and first launch

1. Install the ARM64 APK on a compatible Android device. The application currently targets Android API 28 because of the runtime execution requirements.
2. Keep several gigabytes of free storage available for the runtime and additional space for applications and games.
3. Open the application and select Install runtime. Keep the application open until setup finishes.
4. Open Manage Containers, create a container, and choose a graphics profile. The available profiles have different compatibility and performance trade-offs.
5. Start the Windows desktop and confirm that display, touch, keyboard, controller input, and audio behave as expected.

Importing an application

1. Open Game library and choose Import folder.
2. Select the complete, already-extracted Windows application folder.
3. Include supporting DLL files, data files, and subfolders. The executable may depend on files that sit beside it.
4. Select the imported executable and choose the container in which it should run.
5. Use Import files for standalone installers or individual files when a complete folder is not available.

Archive extraction for ZIP, 7z, and RAR files is not built in. Extract archives before importing them.

Imported folders are shared through the D: drive in new containers. Existing containers retain their configured mappings and receive an available drive letter when needed. Software installed inside a container uses the C: drive. Removing a container removes its own C: files and settings, but does not remove shared imported folders.

Graphics and compatibility

The available graphics profiles are starting points. The best choice depends on the device GPU, Android graphics drivers, Vulkan support, the Windows application, and its rendering requirements.

Use the default profile for an initial test. If an application displays incorrectly or fails to start, create a separate container with the compatibility profile and a lower resolution. Change one setting at a time so the cause of a change is clear.

Vortek uses the device's Vulkan support. Turnip is intended for Qualcomm Adreno graphics and is not a universal graphics driver. Do not select a driver solely because its name sounds faster.

Lower resolutions can reduce graphics workload, but they cannot fix unsupported Windows APIs, missing dependencies, DRM restrictions, anti-cheat requirements, or insufficient CPU and memory resources. Root access and storage-backed memory expansion do not guarantee compatibility or performance.

Runtime settings

Use Runtime settings to review the options supported by the installed runtime. Some advanced options depend on the selected container and graphics backend. A setting should only be considered supported when it changes actual runtime behavior.

During a Windows session, Android Back opens the runtime drawer. Use Exit to close the session before starting another application or container.

Troubleshooting

Runtime setup fails
- Read the displayed error and confirm that sufficient storage is available.
- Retry setup after resolving the reported problem.
- Do not clear application data unless you have backed up containers and imported files.

The Windows desktop does not appear
- Review the startup stage and elapsed time shown by the application.
- If startup takes longer than expected, choose Keep waiting, View report, or Exit.
- Exiting the wait screen should not delete the container.
- Open Startup report from the home screen to review the latest saved diagnostics.

An application will not start
- Confirm that the Windows desktop opens correctly.
- Check that the complete application folder and its supporting files were imported.
- Try the compatibility profile in a separate container.
- Review the application's Windows requirements. Some programs require additional runtime components.

Logs and diagnostics
- Enable Wine or Box64 logging in Runtime settings when needed.
- Reproduce the issue and open the Logs view from the session drawer.
- Review diagnostic reports before sharing them. Remove usernames, private file paths, device identifiers, and unrelated personal information.

USB support

The USB screen lists devices detected by Android. Device discovery is not the same as Windows USB passthrough. The current application does not provide general Windows driver installation or arbitrary USB device routing into Wine.

Backups and removal

Back up valuable containers and imported application files before uninstalling the application or clearing its storage. Those actions can remove local containers, runtime data, and imported files. The advanced runtime interface includes container export and import functions.

Compatibility reports

When reporting a problem, include the application name and version, Android version, device GPU family, selected profile, resolution, error message, and steps needed to reproduce the issue. Share only the technical details required to investigate the problem.


Network setting limitation
--------------------------

The container networking option currently changes Windows Internet Settings proxy values. It does not create a firewall, block direct network sockets, or isolate an application from the network. Software that ignores the proxy can still connect. Do not rely on this option to safely run untrusted Windows applications.


USB read behavior
-----------------

USB reads currently run on an I/O dispatcher, but the native read operation can wait indefinitely for device data. Cancelling the calling coroutine does not currently interrupt that native wait. Avoid starting a read unless the caller can safely manage its lifetime. A bounded and cancellable read implementation is still required for production use.
