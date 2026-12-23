# Info TAB (1.20.1, Fabric) — Changelog

Branch `minecraft/1.20.1/fabric-0.19.5/production`. History independent of the other branches.

## [0.0.0-beta.1] - 2026-12-07

### Added

- **Port**: primer build para Minecraft 1.20.1 (Fabric Loader 0.19.5 + Fabric API 0.92.6, Java 17), portado desde la línea 1.21.1 con el mismo comportamiento: dimensión en la lista de jugadores, prefijo `[AFK]` (lista y nombre flotante), comando `/infotab`, configuración, y mensajes traducibles en `en_us` + 12 idiomas (51 claves).
- **Red**: el aviso de actividad del cliente usa canales (`FriendlyByteBuf`) en vez de payloads, que no existen en 1.20.1.
