# KazinakVisual

Client-side Fabric mod for Minecraft 1.21.11 (Java 21).

## Current foundation

- Right Shift opens the dark KazinakVisual ClickGUI.
- Categories: Combat, Visuals, Movement, Player, CrystalCraft and Interface.
- Initial module list and settings panel layout.
- GitHub Actions workflow builds the mod and uploads the JAR artifact.

## Build

Run `gradle build` with Java 21. The distributable JAR is created in `build/libs/`.

## Planned implementation

The GUI is the first development milestone. Module toggles, persistent settings, HUD widgets and the AutoZaxod reconnect workflow are being implemented in follow-up steps. AutoZaxod will only reconnect to a user-selected server using normal client connection behavior; it will not bypass bans, queues, authentication or server restrictions.
