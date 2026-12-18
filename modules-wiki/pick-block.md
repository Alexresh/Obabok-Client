# Pick Block

A module that makes pick-block (middle click in creative) preserve block state properties: instead of the server's plain item, the picked stack gets a `BLOCK_STATE` component with all block properties (e.g. axis, slab type), both on the client-side path and when handling the server response. Toggled via config.

## Classes

- [PickBlockConfig.java](../modules/pick-block/src/main/java/ru/obabok/pickblock/PickBlockConfig.java) — module config class with the `copyBlockState` flag for preserving block state on pick-block.
- [PickBlockModuleInit.java](../modules/pick-block/src/main/java/ru/obabok/pickblock/PickBlockModuleInit.java) — entry point of the module: registers the `PickBlock` config in the configuration system.
- [MultiPlayerGameModeMixin.java](../modules/pick-block/src/main/java/ru/obabok/pickblock/mixin/MultiPlayerGameModeMixin.java) — mixin for `MultiPlayerGameMode`: client-side pick-block implementation that builds an item stack with all block state properties and puts it into the inventory (selecting or adding it).
- [ServerGamePacketListenerImplMixin.java](../modules/pick-block/src/main/java/ru/obabok/pickblock/mixin/ServerGamePacketListenerImplMixin.java) — mixin for `ServerGamePacketListenerImpl`: modifies the server's pick-item response so the resulting stack keeps block state properties via the `BLOCK_STATE` component.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `copyBlockState` | boolean | `false` | Preserve block state properties when picking a block |
