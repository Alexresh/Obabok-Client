# Spectator

A module that replaces the vanilla spectator hotbar GUI with a custom "SpectatorScreen": two scrollable lists (players and entities) where player entries show skin faces, entity entries render living entities or items, clicking teleports the spectator to the entity, and hovering shows UUID/position tooltips. Toggled via config.

## Classes

- [SpectatorConfig.java](../modules/spectator/src/main/java/ru/obabok/spectator/SpectatorConfig.java) — module config class with the `newSpectatorScreen` flag enabling the custom spectator screen instead of the vanilla one.
- [SpectatorModuleInit.java](../modules/spectator/src/main/java/ru/obabok/spectator/SpectatorModuleInit.java) — client-side entry point of the module: registers the `Spectator` config in the configuration system.
- [SpectatorScreen.java](../modules/spectator/src/main/java/ru/obabok/spectator/SpectatorScreen.java) — custom spectator screen with player and entity selection lists, skin rendering, teleport-on-click and UUID/position tooltips on hover.
- [MinecraftMixin.java](../modules/spectator/src/main/java/ru/obabok/spectator/mixin/MinecraftMixin.java) — mixin for `Minecraft`: redirects the vanilla spectator hotbar selection so that, when enabled, opening the spectator GUI shows `SpectatorScreen` instead.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `newSpectatorScreen` | boolean | `false` | Use the custom spectator screen instead of the vanilla one |
