# Boat

A module that fixes boat orientation when placing it: while the player places or picks up a boat, the player's rotation "snaps" to the nearest cardinal direction (multiples of 90°), and after use it is restored to its previous value. This lets you place boats strictly along axes without manually aligning the player.

## Classes

- [BoatConfig.java](../modules/boat/src/main/java/ru/obabok/boat/BoatConfig.java) — module config class with a single `fixedBoatRotation` flag to enable fixed boat rotation.
- [BoatModuleInit.java](../modules/boat/src/main/java/ru/obabok/boat/BoatModuleInit.java) — client-side entry point of the module: registers the `Boat` config in the configuration system.
- [MultiPlayerGameModeMixin.java](../modules/boat/src/main/java/ru/obabok/boat/mixin/MultiPlayerGameModeMixin.java) — mixin for `MultiPlayerGameMode`: when a BoatItem is used, temporarily snaps the player's rotation to the nearest 90° and restores it afterwards.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `fixedBoatRotation` | boolean | `false` | Fix boat rotation when placing/picking up a boat |
