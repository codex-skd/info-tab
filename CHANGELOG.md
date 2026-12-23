## [0.0.0-beta.5] - 2026-12-07

### Changed

- **Traducciones**: los mensajes del comando `/infotab` (ayuda y confirmaciones) y el prefijo `[AFK]` pasan de texto fijo en inglés a claves traducibles (`info_tab.command.*`, `info_tab.afk.prefix`) con `translatableWithFallback`, en `en_us` + 12 idiomas (51 claves). La detección del prefijo en el nombre flotante ya no depende del idioma.
- **Documentación**: descripción de CurseForge con la cabecera nueva (subtítulo en `<h3>`, insignias en una línea, `<hr>` antes de Overview) y tabla de versiones al día.

## [0.0.0-beta.4] - 2026-11-20

### Added

- **Traducciones**: idiomas nuevos `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw` y `es_es`; el mod queda con la pauta de 12 idiomas (más `en_us`) en las 21 claves de la pantalla de configuración. En Fabric el mod aún no tiene pantalla de configuración, así que estos textos no se ven en juego por ahora.
- **Documentación**: descripción de CurseForge unificada para los 12 builds (Fabric, Forge y NeoForge × 1.21.1, 26.1.2, 26.2 y 26.3) con la sección de idiomas; README con los idiomas; `project.env` con los IDs de loader y versión de Minecraft correctos para este build.

### Fix

- **CI**: `PUBLIC_OPTIONAL` vuelve a `"LICENSE NOTICE libs/"` en `.gitlab-ci.yml`, deshaciendo el commit `ci: publish optional public wiki paths`. La allowlist anterior añadía `wiki/ mkdocs.yml .github/`, que podía publicar la wiki privada y los workflows del repositorio en el snapshot público. La wiki no la construye la CI: vive en los repos `.wiki.git` de GitLab y GitHub.
- **Licencia**: se añade el `LICENSE` del port, con el aviso de copyright de Dimension Viewer (Ewan Selkirk) junto al de Stalking Dragons, y `mod_license` pasa de `All Rights Reserved` a `MIT`, igual que en las ramas 1.21.1 y 26.2. El README enlaza al original en CurseForge y declara la licencia MIT. Sin el fichero, el snapshot público se publicaba sin el aviso que la licencia MIT exige.

## [0.0.0-beta.3] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [0.0.0-beta.2] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [0.0.0-beta.1] - 2026-10-14

### Feature

- **Port a Fabric 26.1.2**: primera build de Fabric para Minecraft 26.1.2 (Fabric Loader 0.19.5, Fabric API 0.155.3+26.1.2, Java 25), a partir de la rama `neoforge-26.1.2.76` de 26.1.2 (`1.0.7`). Mismo comportamiento: dimensión en la tab list, tag `[AFK]` en tab list y nametag, aliases, colores, comando `/infotab`.
- **Técnico**: build con `net.fabricmc.fabric-loom`, metadata en `fabric.mod.json`, entrypoints `main`/`client` y mixins propios (`ServerPlayerMixin` para el nombre de la tab list, `EntityRendererMixin` para el tag `[AFK]` en el nametag, `MouseHandlerMixin`/`KeyboardHandlerMixin` para detectar input en el cliente).
- **Config**: de `ModConfigSpec` (TOML de NeoForge) a `config/info_tab.json` con Gson, manteniendo claves, valores por defecto y rangos; la abstracción `IConfigHelper` se mantiene (implementación `FabricConfigHelper`).
- **Red**: payload `info_tab:activity_ping` cliente→servidor con `PayloadTypeRegistry` + `ServerPlayNetworking`/`ClientPlayNetworking`.
- **Nombre del JAR**: `info_tab-26.1.2-fabric-0.19.5-0.0.0-beta.1.jar`.
