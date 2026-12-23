# Changelog


## [0.0.0-beta.6] - 2026-12-07

### Changed

- **Traducciones**: los mensajes del comando `/infotab` (ayuda y confirmaciones) y el prefijo `[AFK]` pasan de texto fijo en inglés a claves traducibles (`info_tab.command.*`, `info_tab.afk.prefix`) con `translatableWithFallback`, en `en_us` + 12 idiomas (51 claves). La detección del prefijo en el nombre flotante ya no depende del idioma.
- **Metadatos**: `logoFile` pasa a `iconFile` en la plantilla de `neoforge.mods.toml`.
- **Documentación**: descripción de CurseForge con la cabecera nueva (subtítulo en `<h3>`, insignias en una línea, `<hr>` antes de Overview) y tabla de versiones al día.

## [0.0.0-beta.5] - 2026-12-01

### Changed

- **NeoForge 26.3.0.115**: la línea pasa de NeoForge `26.3.0.26-beta` a `26.3.0.115` (rama `minecraft/26.3/neoforge-26.3.0.115/production`). El JAR exige NeoForge `26.3.0.115` o superior.

### Fix

- **Crash al arrancar en NeoForge 26.3.0.115**: FML 12.0.x elimina `ModConfig.Type.COMMON` y el mod fallaba con `NoSuchFieldError` al registrar la configuración. Ahora se registra como `ModConfig.Type.LOCAL`, que conserva el comportamiento anterior (cada lado lee su propia configuración, sin sincronización servidor→cliente). El fichero pasa de `config/info_tab-common.toml` a `config/info_tab-local.toml`: se crea con los valores por defecto y los ajustes anteriores hay que copiarlos a mano.

## [0.0.0-beta.4] - 2026-11-20

### Added

- **Traducciones**: idiomas nuevos `es_mx`, `pt_br`, `fr_fr`, `de_de`, `it_it`, `ru_ru`, `pl_pl`, `ja_jp`, `ko_kr`, `zh_cn`, `zh_tw` y `es_es`; el mod queda con la pauta de 12 idiomas (más `en_us`) en las 21 claves de la pantalla de configuración.
- **Documentación**: descripción de CurseForge unificada para los 12 builds (Fabric, Forge y NeoForge × 1.21.1, 26.1.2, 26.2 y 26.3) con la sección de idiomas; README con los idiomas; `project.env` con los IDs de loader y versión de Minecraft correctos para este build.

### Fix

- **CI**: `PUBLIC_OPTIONAL` vuelve a `"LICENSE NOTICE libs/"` en `.gitlab-ci.yml`, deshaciendo el commit `ci: publish optional public wiki paths`. La allowlist anterior añadía `wiki/ mkdocs.yml .github/`, que podía publicar la wiki privada y los workflows del repositorio en el snapshot público. La wiki no la construye la CI: vive en los repos `.wiki.git` de GitLab y GitHub.

## [0.0.0-beta.3] - 2026-10-30

### Changed

- **Variables de CurseForge**: `docs/curseforge/project_vars.md` pasa a `docs/curseforge/project.env` (formato env: `PROJECT_ID`, `GAME_VERSIONS`, `RELEASE_TYPE`, `RELATIONS`). La documentación genérica se centraliza en `codex-docs/reference/CURSEFORGE.md` y los scripts de subida y consulta leen el nuevo fichero.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.

## [0.0.0-beta.2] - 2026-10-29

### Changed

- **Tokens de CurseForge**: el token de subida y la clave Core ya no se guardan en `docs/curseforge/project_vars.md`; se leen de las variables de entorno de usuario `API_MOD_UPLOAD_CURSEFORGE` y `API_MOD_GET_CURSEFORGE`. Los scripts de subida y consulta se han adaptado y la documentación se ha actualizado.
- **Sin cambios en el mod**: solo documentación y tooling. Versión **exenta de subida a CurseForge** (no hay JAR nuevo que publicar); se versiona por ser un cambio de proceso importante.
