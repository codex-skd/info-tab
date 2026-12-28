# Info TAB

Forge mod (MinecraftForge, not NeoForge) that displays player info in the tab list: dimension, AFK status, and more.

## Features

- Shows the dimension of each player in the tab list
- **AFK Detection** — players inactive for 10+ minutes show a `[AFK]` prefix in the tab list and above their head
- AFK status resets on movement, world interactions, chat, mouse look, mouse clicks, or key presses
- Per-dimension colors (Overworld, Nether, End, and modded dimensions)
- Configurable format with tokens: `%dim:name%`, `%dim:id%`, `%dim:namespace%`, `%dim:path%`
- Dimension aliases (custom display names)
- Configurable tag position (prepend or append)
- `/infotab` command for runtime configuration
- Translated into 12 languages: English, Spanish (Spain and Mexico), Portuguese (Brazil), French, German, Italian, Russian, Polish, Japanese, Korean, Simplified Chinese and Traditional Chinese
- No external dependencies

## Requirements

- **MinecraftForge** 52.1.16 or newer (not NeoForge)
- **Minecraft** 1.21.1
- **Java** 21

## Installation

1. Download the JAR from CurseForge
2. Place it in the `mods` folder on both the server and clients — the client is required for the AFK nameplate and input-based activity detection

## Building

```bash
./gradlew.bat build
```

The JAR is generated at `build/libs/info_tab-1.21.1-forge-52.1.16-<version>.jar`.

## Credits & License

Fork of [Dimension Viewer](https://www.curseforge.com/minecraft/mc-mods/dimension-viewer) by **Ewan Selkirk** (a.k.a. *Sick_Stick_10*), ported to Forge and reworked by **Stalking Dragons**. MIT licensed — see [LICENSE](LICENSE).
