# Tool Breaking

A module that prevents near-broken tools from being used: when the main-hand item's durability drops below a configurable reserve (max damage minus N), attacking, using the item and interacting with entities are blocked. Toggled via config.

## Classes

- [ToolBreakingConfig.java](../modules/tool-breaking/src/main/java/ru/obabok/toolbreaking/ToolBreakingConfig.java) — module config class: enables tool breaking protection and sets the minimum durability reserve before the tool counts as broken.
- [ToolBreakingModuleInit.java](../modules/tool-breaking/src/main/java/ru/obabok/toolbreaking/ToolBreakingModuleInit.java) — client-side entry point of the module: registers the `ToolBreaking` config and blocks attack/use/interact events when the held tool is about to break.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `disableToolBreaking` | boolean | `false` | Block using a nearly broken tool in main hand |
| `disableToolBreakingMinDurability` | int | `30` | Durability reserve: block the tool when remaining durability is below this value |
