# Entity Nametag

A module that renders extra nametags above entities in the world: custom names, health (current/max), entity IDs, tropical fish variants (base color, pattern, pattern color), horse attributes (jump strength, max health, movement speed) and item entity info (item name/count, optionally its internal health value). Each line is toggled separately via config.

## Classes

- [EntityNametagConfig.java](../modules/entity-nametag/src/main/java/ru/obabok/entitynametag/EntityNametagConfig.java) — module config class: flags enabling the nametags and each info type (health, entity ID, tropical fish/horse/item info).
- [EntityNametagModuleInit.java](../modules/entity-nametag/src/main/java/ru/obabok/entitynametag/EntityNametagModuleInit.java) — client-side entry point of the module: registers the `EntityNametag` config and hooks its listener into `SubmitsRender`.
- [NametagSubmitsListener.java](../modules/entity-nametag/src/main/java/ru/obabok/entitynametag/NametagSubmitsListener.java) — submits listener that collects entity info lines (custom name, health, tropical fish pattern, horse attributes, item name/count, entity ID) and renders them as nametags above entities.
- [ItemEntityAccessor.java](../modules/entity-nametag/src/main/java/ru/obabok/entitynametag/mixin/ItemEntityAccessor.java) — mixin accessor for `ItemEntity`: exposes its private `health` field so the listener can display item health.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Enable entity nametags |
| `health` | boolean | `false` | Show current/max health of living entities |
| `entityId` | boolean | `false` | Show entity IDs |
| `tropicalFishInfo` | boolean | `false` | Show tropical fish base color, pattern and pattern color |
| `horseInfo` | boolean | `false` | Show horse attributes (jump strength, max health, movement speed) |
| `itemInfo` | boolean | `false` | Show item entity info (name/count) |
| `itemHealth` | boolean | `false` | Also show the internal health value of item entities |
