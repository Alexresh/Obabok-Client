# Sound Render

A module that visualizes sounds in the world: when a sound is played, a colored timed highlight (a box with the sound event's identifier as label) is drawn at its position via `LevelRender`. Size, lifetime and color are configurable. Toggled via config.

## Classes

- [SoundRenderConfig.java](../modules/sound-render/src/main/java/ru/obabok/soundrender/SoundRenderConfig.java) — module config class: enables sound highlighting and sets highlight lifetime in ticks, color (ARGB) and size.
- [SoundRenderModuleInit.java](../modules/sound-render/src/main/java/ru/obabok/soundrender/SoundRenderModuleInit.java) — client-side entry point of the module: registers the `SoundRender` config in the configuration system.
- [SoundManagerMixin.java](../modules/sound-render/src/main/java/ru/obabok/soundrender/mixin/SoundManagerMixin.java) — mixin for `SoundEngine`: on every played sound, adds a timed colored highlight at the sound's position labeled with its identifier.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Highlight played sounds in the world |
| `soundRenderTicks` | int | `5` | Lifetime of the sound highlight in ticks |
| `soundEventColor` | OColor | `80FFFF00` | Color of the sound highlight (ARGB) |
| `soundEventSize` | float | `0.2` | Size of the sound highlight box |
