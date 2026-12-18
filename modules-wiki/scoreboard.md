# Scoreboard

A module that scales the scoreboard sidebar: applies a configurable scale transform to the vanilla sidebar rendering. Toggled via config with `scoreboard_scale` (1.0 = vanilla size).

## Classes

- [ScoreboardConfig.java](../modules/scoreboard/src/main/java/ru/obabok/scoreboard/ScoreboardConfig.java) — module config class: sets the scale factor of the scoreboard sidebar.
- [ScoreboardModuleInit.java](../modules/scoreboard/src/main/java/ru/obabok/scoreboard/ScoreboardModuleInit.java) — client-side entry point of the module: registers the `Scoreboard` config in the configuration system.
- [HudMixin.java](../modules/scoreboard/src/main/java/ru/obabok/scoreboard/mixin/HudMixin.java) — mixin for `Hud`: wraps sidebar rendering with a push/translate/scale transform so the scoreboard is drawn at the configured scale.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `scoreboard_scale` | float | `1.0` | Scale factor of the scoreboard sidebar |
