# VAPE-V4-Minecraft

A client-side Fabric mod project for Minecraft Java 1.21.11, designed for singleplayer use.

## Current status

This is an early development build, not a finished recreation of Vape V4. The project uses an original dark/red ClickGUI layout inspired by the general category-and-module interface pattern. It does not use Vape's proprietary logo or artwork.

- Minecraft: Java Edition 1.21.11
- Loader: Fabric
- Java: 21
- Open the menu with Right Shift
- Configuration: `.minecraft/config/vapev4.properties`

## Current working feature

- Sprint Assist: enables vanilla sprint while the player is moving.

## Planned safe utility features

The registry includes informational and visual feature ideas, but entries marked as planned are not implemented yet. Combat automation, automated aiming/attacking, reach manipulation, packet manipulation, and anti-cheat bypass features are intentionally excluded.

## Build

Run:

```bash
gradle build
```

The remapped mod JAR is produced in `build/libs/`.

GitHub Actions builds the project on pushes to `main` and uploads the JAR as an Actions artifact. The artifact is not a permanent GitHub Release.

## Install

1. Install Fabric Loader for Minecraft 1.21.11.
2. Launch the game once with the Fabric profile.
3. Put the built JAR into `.minecraft/mods`.
4. Start Minecraft Java 1.21.11 with Fabric.
5. Press Right Shift to open the menu.
