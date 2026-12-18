# Explosion Render

A module that visualizes explosions in the world: when an explosion packet arrives from the server, a colored highlight is drawn at the explosion center with configurable size and lifetime. The highlight also carries a label showing the explosion coordinates, block count and radius, which helps debug where and how large explosions occurred. Toggled via config.

## Classes

- [ExplosionRenderConfig.java](../modules/explosion-render/src/main/java/ru/obabok/explosionrender/ExplosionRenderConfig.java) — module config class: enables explosion highlighting and sets the highlight size, lifetime in ticks and color (ARGB).
- [ExplosionRenderModuleInit.java](../modules/explosion-render/src/main/java/ru/obabok/explosionrender/ExplosionRenderModuleInit.java) — client-side entry point of the module: registers the `ExplosionRender` config in the configuration system.
- [ClientPacketListenerMixin.java](../modules/explosion-render/src/main/java/ru/obabok/explosionrender/mixin/ClientPacketListenerMixin.java) — mixin for `ClientPacketListener`: on receiving an explosion packet, adds a timed colored highlight at the explosion center with a label containing coordinates, block count and radius.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Highlight explosions in the world |
| `size` | float | `0.2` | Size of the explosion highlight |
| `ticks` | int | `60` | Lifetime of the highlight in ticks |
| `color` | OColor | `A0FFFF00` | Highlight color (ARGB) |
