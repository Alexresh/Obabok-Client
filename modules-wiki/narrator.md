# Narrator

A module that suppresses the vanilla narrator warning on Linux: when enabled, `Narrator.getNarrator()` returns an empty narrator instead of attempting to create a real one (which fails without espeak and prints a throwable). Toggled via config.

## Classes

- [NarratorConfig.java](../modules/narrator/src/main/java/ru/obabok/narrator/NarratorConfig.java) — module config class with the `suppressNarratorWarning` flag for suppressing the narrator creation warning.
- [NarratorModuleInit.java](../modules/narrator/src/main/java/ru/obabok/narrator/NarratorModuleInit.java) — entry point of the module: registers the `Narrator` config in the configuration system.
- [NarratorLinuxMixin.java](../modules/narrator/src/main/java/ru/obabok/narrator/mixin/NarratorLinuxMixin.java) — mixin for `Narrator`: when suppression is enabled, cancels narrator creation and returns `Narrator.EMPTY`.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `suppressNarratorWarning` | boolean | `false` | Suppress the vanilla narrator warning (use empty narrator) |
