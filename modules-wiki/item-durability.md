# Item Durability

A module that shows the remaining durability of items as text: when an item's durability bar is drawn in GUI, a small number with the remaining damage points (max damage minus current damage) is rendered on top of it, colored like the vanilla durability bar. Toggled via config.

## Classes

- [ItemDurabilityConfig.java](../modules/item-durability/src/main/java/ru/obabok/itemdurability/ItemDurabilityConfig.java) — module config class with an `enabled` flag for the digital durability display.
- [ItemDurabilityModuleInit.java](../modules/item-durability/src/main/java/ru/obabok/itemdurability/ItemDurabilityModuleInit.java) — client-side entry point of the module: registers the `ItemDurability` config in the configuration system.
- [GuiGraphicsExtractorMixin.java](../modules/item-durability/src/main/java/ru/obabok/itemdurability/mixin/GuiGraphicsExtractorMixin.java) — mixin for `GuiGraphicsExtractor`: inside item bar rendering, draws a scaled text with the remaining durability over each damaged item's bar.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Show remaining durability numbers on item bars |
