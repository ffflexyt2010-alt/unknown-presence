# UNKNOWN PRESENCE — MC BROS SMP

A server-only Fabric horror mod prototype targeting Minecraft Java 26.3.

## What this first prototype does

- Runs only on the dedicated server (`environment: server`).
- Periodically triggers rare creepy messages and vanilla horror sounds for players.
- Includes cave ambience, Enderman stare/scream, and Warden heartbeat sound events.
- Does not require players to install the mod or a resource pack for these sounds/messages.

## Important limitations of v0.1

This is the first playable foundation, not the full creature release. It does **not yet** spawn visible Herobrine/Null/Entity 303 models, perform real chase AI, or use custom audio. Vanilla sound playback is compatible with unmodded clients; custom character appearances and custom sound files would need a resource pack or a different client-side presentation method. The fake Herobrine join line is only a chat scare, not a real player joining.

## Build requirements

- Minecraft Java 26.3 development environment
- JDK 25
- Fabric Loader 0.20.1 or newer compatible with 26.3
- Fabric API 0.166.0+26.3 (or a later 26.3-compatible release)
- Gradle 9.6+

From this folder run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

## Install

1. Back up the server and world.
2. Confirm the host is running Fabric for Minecraft 26.3 (not Paper/Spigot).
3. Install a matching Fabric API build in the server `mods` folder.
4. Put `unknown-presence-0.1.0.jar` in the server `mods` folder after building.
5. Restart the server and inspect the console for mod loading errors.

No client installation is required for the current vanilla-sound/text prototype.
