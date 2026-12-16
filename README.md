# AutoFarm FreeRotation Add-on (Minecraft 1.21.11)

This repository is a **separate cosmetic Fabric add-on** for the uploaded `autofarm-1.0.1.jar`.
It does not rewrite or reconstruct AutoFarm's original source code.

## What it does

- `/freerotation` toggles a gentle left/right head-sway animation.
- `/freerotation true` enables it; `/freerotation false` disables it.
- It changes only the local player's rendered head yaw, intended for third-person view.
- It does not change movement direction, send spoofed rotation packets, or bypass anti-cheat.

## Important limitation

Because the uploaded AutoFarm file was a compiled JAR and no original source project was supplied, this is an add-on project, not a rebuilt AutoFarm release. The cosmetic animation is local-only and **will not be visible to other players**. A server-visible independent head rotation while preserving movement would require manipulating network rotation behavior; this project intentionally does not do that or attempt to evade server anti-cheat.

## Build

Requires Java 21. Run:

```bash
gradle build
```

The add-on JAR is created in `build/libs/`.

## Install

1. Keep the original `autofarm-1.0.1.jar` in the Minecraft `mods` folder.
2. Copy the built `autofarm-freerotation-1.0.0.jar` from `build/libs/` into the same `mods` folder.
3. Launch Fabric 1.21.11 with Java 21.
4. In game, use `/freerotation`.

The original AutoFarm JAR is included in `libs/` only as the reference binary supplied for this task; Gradle does not merge it into the add-on.
