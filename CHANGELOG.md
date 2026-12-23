# Info TAB (1.20.1, Forge) — Changelog

Branch `minecraft/1.20.1/forge-47.4.23/production`. History independent of the other branches.

## [0.0.0-beta.1] - 2026-12-07

### Added

- **Port**: primer build para Minecraft 1.20.1 (Forge 47.4.23, Java 17), portado desde la línea 1.21.1 con el mismo comportamiento: dimensión en la lista de jugadores, prefijo `[AFK]` (lista y nombre flotante), comando `/infotab`, configuración, y mensajes traducibles en `en_us` + 12 idiomas (51 claves).
- **Red**: el aviso de actividad del cliente usa canales (`FriendlyByteBuf`) en vez de payloads, que no existen en 1.20.1.
