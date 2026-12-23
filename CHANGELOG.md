# Changelog


## [1.1.4] - 2026-12-07

### Changed

- **Traducciones**: los mensajes del comando `/infotab` (ayuda y confirmaciones) y el prefijo `[AFK]` pasan de texto fijo en inglés a claves traducibles (`info_tab.command.*`, `info_tab.afk.prefix`) con `translatableWithFallback`, en `en_us` + 12 idiomas (51 claves). La detección del prefijo en el nombre flotante ya no depende del idioma.
- **Metadatos**: `logoFile` pasa a `iconFile` en la plantilla de `neoforge.mods.toml`.
- **Documentación**: descripción de CurseForge con la cabecera nueva (subtítulo en `<h3>`, insignias en una línea, `<hr>` antes de Overview) y tabla de versiones al día.

## [1.1.3] - 2026-11-20

### Added

- **Traducciones**: idiomas nuevos `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw` y `es_es`; el mod queda con la pauta de 12 idiomas (más `en_us`) en las 21 claves de la pantalla de configuración.
- **Documentación**: descripción de CurseForge unificada para los 12 builds (Fabric, Forge y NeoForge × 1.21.1, 26.1.2, 26.2 y 26.3) con la sección de idiomas; README con los idiomas; `project.env` con los IDs de loader y versión de Minecraft correctos para este build.

### Fix

- **CI**: `PUBLIC_OPTIONAL` vuelve a `"LICENSE NOTICE libs/"` en `.gitlab-ci.yml`, deshaciendo el commit `ci: publish optional public wiki paths`. La allowlist anterior añadía `wiki/ mkdocs.yml .github/`, que podía publicar la wiki privada y los workflows del repositorio en el snapshot público. La wiki no la construye la CI: vive en los repos `.wiki.git` de GitLab y GitHub.

## [1.1.2] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.1.1] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [1.1.0] - 2026-08-19

### Change

- **Actualización de NeoForge**: actualizado de 26.2.0.45-beta a 26.2.0.57.
- **Nombre de JAR con versión del cargador**: el artefacto ahora se compila como `info_tab-26.2-neoforge-26.2.0.57-1.1.0.jar`.
- **Documentación del workflow**: actualizada `docs/WORKFLOW_INFO_TAB_26-2.md` para reflejar la nueva rama de trabajo.

## [1.0.3] - 2026-08-18

### Change

- **Actualización de NeoForge**: actualizado de 26.2.0.37-beta a 26.2.0.45-beta.
- **Nombre de JAR con versión del cargador**: el artefacto ahora se compila como `info_tab-26.2-neoforge-26.2.0.45-beta-1.0.3.jar`.
- **Documentación del workflow**: actualizada `docs/WORKFLOW_INFO_TAB_26-2.md` para reflejar la nueva rama de trabajo.

Todas las versiones notables de Info TAB (26.2) están documentadas aquí.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
y este proyecto adhiere a [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

Para el historial completo de la versión 26.1.2, ver `info_tab/26.1.2/CHANGELOG.md` (rama `minecraft/26.1.2/neoforge-26.1.2.76/production`).
---

## [1.0.2] - 2026-08-12

### Change

- **Nombre de JAR con versión del cargador**: el artefacto ahora se compila como `info_tab-26.2-neoforge-26.2.0.37-beta-1.0.2.jar` (se añade la versión de cargador/NeoForge al nombre del archivo). Empaquetado y documentación; sin cambios de funcionalidad.


## [1.0.1] - 2026-08-05

### Change

- **Recompilado contra NeoForge `26.2.0.37-beta`**: bump de `neo_version` en `gradle.properties` (`26.2.0.32-beta` -> `26.2.0.37-beta`). Verificado con `runServer` (arranque sin errores).

## [1.0.0] - 2026-07-31

### Changed
- Primera versión estable del port a Minecraft 26.2 / NeoForge 26.2.0.32-beta, confirmado su funcionamiento correcto tras las betas 0.0.0-beta.1 a 0.0.0-beta.3.

## [0.0.0-beta.3] - 2026-07-31

### Fixed
- **Crash on player join**: `META-INF/services/com.skd.infotab.platform.services.IConfigHelper` was missing from the initial 26.2 port, so `ServiceLoader` found no implementation and `Services.<clinit>` threw a `NullPointerException` the first time `PlayerListHandler` tried to render a tab list name — crashing the integrated/dedicated server as soon as a player joined. Restored the missing service file.

## [0.0.0-beta.2] - 2026-07-30

### Changed
- **Breaking**: `mod_id` normalizado de `infotab` a `info_tab` para coincidir con el nombre de la carpeta del proyecto, según la convención estándar del workspace. Cambia el canal de red (`info_tab:activity_ping`), el namespace de assets (`assets/info_tab/`), y el nombre del JAR generado (`info_tab-26.2-neoforge-<version>.jar`). El comando `/infotab` y el paquete Java (`com.skd.infotab`) no cambian.

## [0.0.0-beta.1] - 2026-07-30

### Added
- Port inicial a Minecraft 26.2 / NeoForge 26.2.0.32-beta, partiendo del estado estable de la versión 26.1.2 (`1.0.5`): dimensión en tab list, detección de AFK (movimiento, interacción, chat, ratón/teclado), tag `[AFK]` en tab list y nametag flotante, aliases de dimensión, colores por dimensión, comando `/infotab`.
