# Bot Manager

A module that provides a GUI screen for managing bots: it lists all online players belonging to a configured team, lets you spawn new ones ("player <name> spawn") and kill them ("player <name> kill"), with the list refreshed after each action. The screen is opened via a configurable keybind.

## Classes

- [BotManagerConfig.java](../modules/bot-manager/src/main/java/ru/obabok/botmanager/BotManagerConfig.java) — module config class: sets the team name whose players are shown as bots in the manager.
- [BotManagerModuleInit.java](../modules/bot-manager/src/main/java/ru/obabok/botmanager/BotManagerModuleInit.java) — client-side entry point of the module: registers the `BotManager` config, a keybind to open the screen and hooks it into the tick listener system.
- [BotManagerScreen.java](../modules/bot-manager/src/main/java/ru/obabok/botmanager/BotManagerScreen.java) — GUI screen "Bots manager": lists team players with kill buttons, plus a text box and Spawn button that send spawn/kill commands to the server.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `botTeam` | String | `""` (empty) | Team name whose online players are treated as bots |
