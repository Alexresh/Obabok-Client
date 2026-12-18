# Light Sections

A module for inspecting light engine section states: it mirrors the light section storage into a shadow map, collects per-section states (empty flag and neighbor count) around the player within a configurable radius, draws them as billboard labels over sections in two rows (sky/block layers), and adds a `/chunksection` command to toggle or set section states directly.

## Classes

- [ChunkSectionCommand.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/ChunkSectionCommand.java) — registers the `/chunksection set <layer> empty|neighbors <count>` command that toggles or raw-writes a light section's state byte at the player's position.
- [LightSectionsConfig.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/LightSectionsConfig.java) — module config class: enables visualization and sets the collection radius in blocks around the player.
- [LightSectionsModuleInit.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/LightSectionsModuleInit.java) — entry point of the module: registers the `LightSections` config, keeps shadow/state maps, collects section states every client tick and renders billboard labels over sections.
- [LayerLightSectionStorageLayerAccessor.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/mixin/LayerLightSectionStorageLayerAccessor.java) — mixin accessor exposing `LayerLightSectionStorage.layer` (which light layer the storage belongs to).
- [LayerLightSectionStorageMixin.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/mixin/LayerLightSectionStorageMixin.java) — mixin for `LayerLightSectionStorage`: mirrors every `putSectionState` call into the module's shadow map.
- [LayerLightSectionStorageStatesAccessor.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/mixin/LayerLightSectionStorageStatesAccessor.java) — mixin accessor exposing the private `sectionStates` map of `LayerLightSectionStorage`.
- [LevelLightEngineAccessor.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/mixin/LevelLightEngineAccessor.java) — mixin accessor exposing the block and sky light engines of `LevelLightEngine`.
- [LightEngineStorageAccessor.java](../modules/light-sections/src/main/java/ru/obabok/lightsections/mixin/LightEngineStorageAccessor.java) — mixin accessor exposing the section storage inside a `LightEngine`.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Enable light section state collection and labels |
| `sectionRadius` | int | `32` | Collection radius around the player in blocks |
