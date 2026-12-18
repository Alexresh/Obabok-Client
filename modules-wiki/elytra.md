# Elytra

A module that controls whether the player can start gliding (elytra flight) while standing in water or lava: by default `tryToStartFallFlying` is blocked in liquids, and this module lets you allow takeoff from water and/or lava via config. This makes it possible to launch into elytra flight directly from liquid without stepping onto solid ground first.

## Classes

- [ElytraConfig.java](../modules/elytra/src/main/java/ru/obabok/elytra/ElytraConfig.java) — module config class: flags allowing elytra takeoff while the player is in water or lava.
- [ElytraModuleInit.java](../modules/elytra/src/main/java/ru/obabok/elytra/ElytraModuleInit.java) — entry point of the module: registers the `Elytra` config in the configuration system.
- [PlayerMixin.java](../modules/elytra/src/main/java/ru/obabok/elytra/mixin/PlayerMixin.java) — mixin for `Player`: modifies the "is in liquid" check in `tryToStartFallFlying` so that water/lava takeoff is permitted when enabled by config.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `allowWaterTakeoff` | boolean | `false` | Allow starting elytra flight while in water |
| `allowLavaTakeoff` | boolean | `false` | Allow starting elytra flight while in lava |
