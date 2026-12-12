# Castiv

DLNA/UPnP casting for Android — built for a **Toshiba 40V35RP**, whose media player speaks DLNA but has no
Miracast receiver, which is why the stock screen-cast on a Realme phone never finds the TV.

## What it does

- **SSDP discovery** — locates the TV on the local network
- **File casting** — browse the phone's media and push it to the TV's built-in player over AVTransport
- **Reverse mode** — optionally runs the phone as a DLNA media server, so the TV can browse the phone's files
- Screen-mirroring (Miracast) is deliberately out of scope: the TV has no receiver for it

## Lineage

| Name | Package | State |
|---|---|---|
| ToshibaCast | `com.vinayak.toshibacast` | first working build, `app-debug.apk`, ~5.7 MB |
| Castiv | `com.aether.castiv` | final name **and** final package namespace |

Package naming for all Aether Android projects: **`com.aether.<app>`** — never `com.vinayak.*` again. Applied here on
the first import of the source.

## Source status

The build host that held the original tree is gone, so the source here was **recovered from the last APK**
(`app-debug.apk`, 5.7 MB) with jadx 1.5.7:

- `decompiled/src/com/vinayak/toshibacast/` — the app's own 10 classes in decompiled Java
- `decompiled/res/` — decoded resources (layouts, drawables, values)
- `decompiled/AndroidManifest.xml` — decoded manifest
- **`decompiled/NOTES.md` — read this before touching anything**; it lists what recovered and what did not

That is reference source, not a buildable project: the original was Kotlin, there is no Gradle scaffold, and decompiler
artefacts still need fixing. The APK itself is attached to the `v1.0-recovered` release.

## Rebuild plan

1. Scaffold a Gradle project (`com.aether.castiv`, `minSdk 26`, `targetSdk 35`), Kotlin
2. Port the decompiled classes back to Kotlin, starting with `DlnaClient` (discovery + AVTransport) since it is the
   part that actually made the TV respond
3. Re-issue permissions from the decoded manifest, confirm SSDP multicast on the Realme
4. First build target: `Castiv-v3.8.apk`

## Build

Needs an Android SDK and JDK — **not present on this host**, so nothing here can be compiled yet. Standard
`./gradlew assembleDebug` once the project exists.
