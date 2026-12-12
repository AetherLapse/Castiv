# Decompiled source — provenance and limits

Everything here is **recovered from a binary**, not the original tree. Read this before touching anything.

## How it was made

```bash
jadx 1.5.7 -d out --no-debug-info -j 2 app-debug.apk
```

- Input: `app-debug.apk`, 5.7 MB, the last working Castiv build
- `AndroidManifest.xml` is decoded from the binary — it is valid XML but its comments are gone
- `res/` is the compiled resource set, decoded back to individual files (layouts, drawables, strings, values)
- `src/` holds the app's own classes only; library code (androidx, kotlin stdlib, DTD) was left out

## What is here

| File | Size | Role |
|---|---|---|
| `CastService.java` | 75 KB | foreground cast service, session lifecycle |
| `DlnaClient.java` | 46 KB | SSDP discovery + SOAP/AVTransport control |
| `MainActivity.java` | 36 KB | UI entry, permissions, device + media lists |
| `MediaServer.java` | 25 KB | the reverse mode: phone as DLNA server |
| `MediaLoader.java` | 10 KB | phone media enumeration |
| `MediaAdapter.java`, `DeviceAdapter.java` | 12 / 8 KB | list adapters |
| `DlnaDevice.java`, `MediaItem.java`, `MediaKind.java` | small | models |

`R.java` is deliberately **not** committed — it is generated per build and 600 KB of noise. Gradle will make its own.

## What is not here, and why it matters

- **No Gradle project.** There is no `build.gradle.kts`, no wrapper. The original was Kotlin; jadx returns
  decompiled **Java**. It will not compile as-is — it needs a project scaffold and a pass to fix decompiler artefacts
  (synthetic accessors, obfuscated lambdas, `$` names).
- **Kotlin → Java loss.** Named parameters, default arguments, coroutines, and `data class` conveniences are
  expanded or mangled. Method names on app classes survive; local variable names do not (`p0`, `p1`, `v2`).
- **Comments and documentation** are gone. There were none to recover.
- **Signing** is gone too — the debug key lived on the old host.

## Manifest facts recovered from the binary

- `package="com.vinayak.toshibacast"` — to become `com.aether.castiv`
- `versionCode=1`, `versionName=1.0`
- `minSdk 26`, `targetSdk 34`, `compileSdk 34`
- Permissions: network + wifi multicast (SSDP), foreground service (media playback), notification, read media
  video/image/audio, overlay (`SYSTEM_ALERT_WINDOW`)

## The honest assessment

This is **reference source**, not a working project. It is enough to read exactly how the app worked — the SSDP
search, the SOAP calls, the media server — and to rebuild it faithfully. It is not enough to `gradlew assembleDebug`
on day one.
