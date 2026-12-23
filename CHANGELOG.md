# Info TAB (1.19.2, Forge) — Changelog

Branch `minecraft/1.19.2/forge-43.2.3/production`. History independent of the other branches.

## [0.0.0-beta.2] - 2026-12-23

### Fixed

- **El mod no cargaba en Forge 43**: el JAR publicado de `0.0.0-beta.1` se compiló antes de corregir `loader_version_range` y pedía `javafml [47,)`. Recompilado con `[43,)`; sin cambios de código. Revisado el JAR; sin probar en juego.

## [0.0.0-beta.1] - 2026-12-21

### Added

- **Port**: primer build para Minecraft 1.19.2 (Forge 43.2.3, Java 17), portado desde la línea Forge 1.20.1 con el mismo comportamiento: dimensión en la lista de jugadores, prefijo `[AFK]` (lista y nombre flotante), comando `/infotab`, configuración y mensajes traducibles en `en_us` + 12 idiomas.
- **Compatibilidad 1.19.2**: `Component.translatable` en lugar de `translatableWithFallback`, `sendSuccess` con `Component`, `player.level` como campo, `ModLoadingContext` para registrar la config y `pack_format` 9.
