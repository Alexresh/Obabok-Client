# Screen Class Names

A module that shows the current screen's class name in-game: when enabled, the fully qualified class name of every rendered `Screen` is drawn in red at the top-left corner. Useful for debugging GUI code. Toggled via config.

## Classes

- [ScreenClassNamesConfig.java](../modules/screen-class-names/src/main/java/ru/obabok/screenclassnames/ScreenClassNamesConfig.java) — module config class with an `enabled` flag for showing screen class names.
- [ScreenClassNamesModuleInit.java](../modules/screen-class-names/src/main/java/ru/obabok/screenclassnames/ScreenClassNamesModuleInit.java) — client-side entry point of the module: registers the `ScreenClassNames` config in the configuration system.
- [ScreenMixin.java](../modules/screen-class-names/src/main/java/ru/obabok/screenclassnames/mixin/ScreenMixin.java) — mixin for `Screen`: when enabled, draws the screen's class name at position (0, 0) during rendering.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Show the current screen's class name on screen |
