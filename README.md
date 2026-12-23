# Info TAB

Fabric mod that displays player info in the tab list for Minecraft 1.21.1: current dimension, AFK status, and more.

> A fork of [Dimension Viewer](https://www.curseforge.com/minecraft/mc-mods/dimension-viewer) by Ewan Selkirk (a.k.a. Sick_Stick_10), ported to Fabric and reworked by Stalking Dragons. MIT licensed, same as the original. Not affiliated with or endorsed by the original author.

## Status

Beta (`0.0.0-beta.1`). Fabric port of the NeoForge 1.21.1 line for the same Minecraft version. `./gradlew build` and `./gradlew runServer` verified on the dedicated server: `Done`, no errors, mod loads. Client-side rendering (nametag `[AFK]`, activity ping) is not verified headless.

## Features

- Shows each player's dimension in the tab list
- **AFK Detection** — players inactive for 10+ minutes show an `[AFK]` prefix in the tab list and above their head
- AFK status resets on movement, world interaction, chat, mouse look, mouse clicks or key presses
- Per-dimension colours (Overworld, Nether, End, and modded dimensions)
- Configurable format with tokens: `%dim:name%`, `%dim:id%`, `%dim:namespace%`, `%dim:path%`
- Dimension aliases (custom display names)
- Configurable tag position (prepend or append)
- `/infotab` command for runtime configuration
- Translated into 12 languages: English, Spanish (Spain and Mexico), Portuguese (Brazil), French, German, Italian, Russian, Polish, Japanese, Korean, Simplified Chinese and Traditional Chinese
- Config stored in `config/info_tab.json` (edit the file and restart to change defaults)
- Requires Fabric API

## Requirements

| Component | Version |
|---|---|
| Minecraft | 1.21.1 |
| Fabric Loader | 0.19.5+ |
| Fabric API | 0.116.17+1.21.1 |
| Java | 21+ |

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) 0.19.5+ and the [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.1.
2. Download the JAR from CurseForge.
3. Place it in the `mods` folder on both the server and clients — the client is required for the AFK nameplate and input-based activity detection.

## Building

```bash
./gradlew build
```

The JAR is generated at `build/libs/info_tab-1.21.1-fabric-0.19.5-<version>.jar`.

## Credits & License

Fork of [Dimension Viewer](https://www.curseforge.com/minecraft/mc-mods/dimension-viewer) by **Ewan Selkirk** (a.k.a. *Sick_Stick_10*), ported to Fabric and reworked by **Stalking Dragons**. MIT licensed — see [LICENSE](LICENSE).
