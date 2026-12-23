# Info TAB (1.21.1) — Changelog

Branch `minecraft/1.21.1/neoforge-21.1.259/production`. History independent of the 26.2 branch.

## [1.0.5] - 2026-12-07

### Changed

- **Traducciones**: los mensajes del comando `/infotab` (ayuda y confirmaciones) y el prefijo `[AFK]` pasan de texto fijo en inglés a claves traducibles (`info_tab.command.*`, `info_tab.afk.prefix`) con `translatableWithFallback`, en `en_us` + 12 idiomas (51 claves). La detección del prefijo en el nombre flotante ya no depende del idioma.
- **Documentación**: descripción de CurseForge con la cabecera nueva (subtítulo en `<h3>`, insignias en una línea, `<hr>` antes de Overview) y tabla de versiones al día.

## [1.0.4] - 2026-11-20

### Added

- **Traducciones**: idiomas nuevos `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw`; el mod queda con la pauta de 12 idiomas (más `en_us`) en las 21 claves de la pantalla de configuración.
- **Documentación**: descripción de CurseForge unificada para los 12 builds (Fabric, Forge y NeoForge × 1.21.1, 26.1.2, 26.2 y 26.3) con la sección de idiomas; README con los idiomas; `project.env` con los IDs de loader y versión de Minecraft correctos para este build.

## [1.0.3] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.0.2] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.0.1]

### Changed

- NeoForge bumped 21.1.249 → 21.1.259. New branch `minecraft/1.21.1/neoforge-21.1.259/production`.
  No gameplay changes.

### Fixed

- **CI**: `PUBLIC_OPTIONAL` vuelve a `"LICENSE NOTICE libs/"` en `.gitlab-ci.yml`, deshaciendo el commit `ci: publish optional public wiki paths`. La allowlist anterior añadía `wiki/ mkdocs.yml .github/`, que podía publicar la wiki privada y los workflows del repositorio en el snapshot público. La wiki no la construye la CI: vive en los repos `.wiki.git` de GitLab y GitHub.

## [1.0.0] - 2026-09-09

First stable release for **Minecraft 1.21.1 / NeoForge 21.1.249** (Java 21). Consolidates the
`0.0.0-beta.1` → `0.0.0-beta.2` line with no further code changes. This build has been running in
the *(Develop) Mystical Realms* modded-server pack.

### Summary of the beta line

- **beta.1** — initial API port of the stable 26.2 line (1.1.0), 14 classes, no dependencies, no
  real mixins. Full feature set unchanged: dimension in the tab list, per-dimension colours, token
  format, aliases, prepend/append placement, the `[AFK]` tag in the tab list and above the head,
  the `/infotab` command and the config screen. 26.2 → 1.21.1 API reversions: `Identifier` →
  `ResourceLocation`; `ResourceKey<Level>.identifier()` → `.location()`;
  `RenderNameTagEvent.CanRender` → `RenderNameTagEvent`; `ClientPacketDistributor` →
  `PacketDistributor`; `Minecraft.gui.screen()` → `Minecraft.screen`.
- **beta.2** — bundled the Spanish (`es_es`) locale: all 21 keys (creative-tab name and every
  config-screen label, including the per-dimension colour options).

### Notes

- No gameplay change relative to `0.0.0-beta.2`. Verified: `./gradlew clean build` is green;
  `./gradlew runServer` reaches `Done` with 0 FATAL.
- Same CurseForge project as the 26.2 line (`1599911`); pick the file that matches your Minecraft
  version.

## [0.0.0-beta.2] - 2026-09-08

### Added

- **Spanish (`es_es`) locale**: full translation of all 21 keys (creative-tab name and every
  config-screen label, including the per-dimension colour options). Taken from the Mystical Realms
  Translation & Fixes resource-pack QA pass so it ships with the mod. No code change.

## [0.0.0-beta.1] - 2026-09-02

### Added

- **Initial port to Minecraft 1.21.1 / NeoForge 21.1.249** (Java 21). API port of the stable
  26.2 line (1.1.0), 14 classes, no dependencies, no mixins (the `.mixins.json` configs are
  empty scaffold). Full feature set unchanged: dimension in the tab list, per-dimension colours,
  token format, aliases, prepend/append placement, the `[AFK]` tag in the tab list and above the
  head, the `/infotab` command and the config screen.

### Technical

- 26.2 → 1.21.1 API reversions:
  - `net.minecraft.resources.Identifier` → `net.minecraft.resources.ResourceLocation`
    (`CommonUtils`, `CustomCommands`, `PlayerListHandler`, `network/ActivityPingPacket`).
  - `ResourceKey<Level>.identifier()` → `.location()`.
  - `RenderNameTagEvent.CanRender` → the single `RenderNameTagEvent` (the sub-event split does
    not exist in NeoForge 21.1).
  - `net.neoforged.neoforge.client.network.ClientPacketDistributor` →
    `net.neoforged.neoforge.network.PacketDistributor` (`sendToServer`).
  - `Minecraft.gui.screen()` → `Minecraft.screen`.
- Build: `net.neoforged.moddev` `2.0.142` retargeted to NeoForge 21.1.249 / Java 21;
  `modLoader` / `loaderVersion` + the `minecraft` dependency added to `neoforge.mods.toml`;
  `pack.mcmeta` `pack_format` → 34.
- Verified: `./gradlew build` OK; `./gradlew runServer` → `Done (6.3s)`, 0 FATAL, mod loads,
  gametest namespace registered, no info_tab warnings. Client-side rendering not verified in-game.
