# Player Tab

A module that extends the player list (tab) overlay: optionally shows extra info next to each player — game mode tag, distance from the camera and latency — and scales the whole tab list via a configurable scale factor. Toggled via config.

## Classes

- [PlayerTabConfig.java](../modules/player-tab/src/main/java/ru/obabok/playertab/PlayerTabConfig.java) — module config class: enables extra player info in the tab list and sets its scale.
- [PlayerTabModuleInit.java](../modules/player-tab/src/main/java/ru/obabok/playertab/PlayerTabModuleInit.java) — client-side entry point of the module: registers the `PlayerTab` config in the configuration system.
- [PlayerTabOverlayMixin.java](../modules/player-tab/src/main/java/ru/obabok/playertab/mixin/PlayerTabOverlayMixin.java) — mixin for `PlayerTabOverlay`: prepends game mode / distance / latency info to player entries and applies a scale transform around the tab list rendering.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `tabInfo` | boolean | `false` | Show game mode, distance and latency next to players in the tab list |
| `tabScale` | float | `1.0` | Scale factor of the player tab overlay |
