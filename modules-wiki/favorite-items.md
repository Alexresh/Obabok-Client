# Favorite Items

A module that lets you mark items as "favorites" and protects them from accidental drops: favorite slots get a green background in container GUIs, throwing (Q) or quick-moving a favorite item is cancelled, and dropping the main-hand item is disabled. Favorites are stored per game (world/server) in JSON config files; press H while hovering an item to toggle it as favorite.

## Classes

- [FavoriteItemsConfig.java](../modules/favorite-items/src/main/java/ru/obabok/favoriteitems/FavoriteItemsConfig.java) — module config class with an `enabled` flag for the whole favorites feature.
- [FavoriteItemsModuleInit.java](../modules/favorite-items/src/main/java/ru/obabok/favoriteitems/FavoriteItemsModuleInit.java) — client-side entry point of the module: registers the `FavoriteItems` config and initializes storage when joining a game.
- [FavoriteItemsStorage.java](../modules/favorite-items/src/main/java/ru/obabok/favoriteitems/FavoriteItemsStorage.java) — persistence layer: stores favorite items as canonical NBT keys in per-world/per-server JSON files, with add/remove/is-favorite operations.
- [AbstractContainerScreenMixin.java](../modules/favorite-items/src/main/java/ru/obabok/favoriteitems/mixin/AbstractContainerScreenMixin.java) — mixin for `AbstractContainerScreen`: draws a green background on favorite slots and carried items, cancels throwing/quick-moving favorites, and toggles the hovered item's favorite state via the H key.
- [MultiplayerGameModeMixin.java](../modules/favorite-items/src/main/java/ru/obabok/favoriteitems/mixin/MultiplayerGameModeMixin.java) — mixin for `MultiPlayerGameMode`: cancels dropping of a favorite item held in the main hand.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Enable favorite items feature |
