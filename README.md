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

The previous build host was lost, so the source is being restored from the last known good copy. Until that
import lands this repository carries only this note.

## Build

Standard Android Gradle project — Kotlin, `./gradlew assembleDebug`. Not yet verified on this host (no
Android SDK or build JDK installed).
