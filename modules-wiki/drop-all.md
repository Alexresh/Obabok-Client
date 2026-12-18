# Drop All

A module that adds a "drop all" button to container screens: a small trash-icon button next to the inventory GUI throws every item from the opened container (chests, etc.) into the world with a single click. The button can be toggled on/off via config.

## Classes

- [DropAllConfig.java](../modules/drop-all/src/main/java/ru/obabok/dropall/DropAllConfig.java) — module config class with an `enabled` flag for showing the drop-all button.
- [DropAllModuleInit.java](../modules/drop-all/src/main/java/ru/obabok/dropall/DropAllModuleInit.java) — client-side entry point of the module: registers the `DropAll` config in the configuration system.
- [DropAllButtonMixin.java](../modules/drop-all/src/main/java/ru/obabok/dropall/mixin/DropAllButtonMixin.java) — mixin for `AbstractContainerScreen`: adds a renderable trash button next to the container GUI that drops all non-empty items from it on click.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Show the "drop all" button in container screens |
