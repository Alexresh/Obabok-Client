# Armor HUD

A module that renders the player's armor icons next to the hotbar in the game UI. For each equipped item, its durability is shown: damaged items get a text overlay with the remaining durability points on top of the icon, colored like the item's durability bar. Position and spacing are configurable via config.

## Classes

- [ArmorHudConfig.java](../modules/armor-hud/src/main/java/ru/obabok/armorhud/ArmorHudConfig.java) — module config class: enables armor damage display and sets HUD position (side, X/Y offsets, spacing between icons).
- [ArmorHudModuleInit.java](../modules/armor-hud/src/main/java/ru/obabok/armorhud/ArmorHudModuleInit.java) — client-side entry point of the module: registers the `ArmorHud` config in the configuration system.
- [ArmorHudMixin.java](../modules/armor-hud/src/main/java/ru/obabok/armorhud/mixin/ArmorHudMixin.java) — mixin for `Hud`: hooks into hotbar rendering and draws the 4 armor slots next to it, including remaining durability text on damaged items.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `armorDamage` | boolean | `false` | Show armor damage (remaining durability) next to the hotbar |
| `right` | boolean | `true` | Which side of the hotbar center to draw the armor on (`true` — right side) |
| `offsetX` | int | `10` | X offset from the hotbar edge |
| `offsetY` | int | `-20` | Y offset (negative — upward) |
| `spacing` | int | `20` | Distance between armor icons |
