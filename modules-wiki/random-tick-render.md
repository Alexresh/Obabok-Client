# Random Tick Render

A module that visualizes random ticks: blocks and fluids being randomly ticked get colored timed highlights in the world. You can highlight all random-ticked block positions during chunk ticking, block state random ticks, or fluid state random ticks — each with its own color. Highlight lifetime is configurable.

## Classes

- [RandomTickRenderConfig.java](../modules/random-tick-render/src/main/java/ru/obabok/randomtickrender/RandomTickRenderConfig.java) — module config class: flags for highlighting all/block-state/fluid-state random ticks, their colors and the highlight show time in seconds.
- [RandomTickRenderModuleInit.java](../modules/random-tick-render/src/main/java/ru/obabok/randomtickrender/RandomTickRenderModuleInit.java) — entry point of the module: registers the `RandomTickRender` config in the configuration system.
- [BlockBehaviourMixin.java](../modules/random-tick-render/src/main/java/ru/obabok/randomtickrender/mixin/BlockBehaviourMixin.java) — mixin for `BlockStateBase`: highlights the block position when its state is randomly ticked (if enabled).
- [FluidStateMixin.java](../modules/random-tick-render/src/main/java/ru/obabok/randomtickrender/mixin/FluidStateMixin.java) — mixin for `FluidState`: highlights the block position when a fluid state is randomly ticked (if enabled).
- [ServerLevelMixin.java](../modules/random-tick-render/src/main/java/ru/obabok/randomtickrender/mixin/ServerLevelMixin.java) — mixin for `ServerLevel`: during chunk ticking, highlights every random-ticked block position with the "all" color (if enabled).

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `all` | boolean | `false` | Highlight all blocks randomly ticked in chunk ticks |
| `allTickColor` | OColor | `80FFFFFF` | Color of the "all" highlight (ARGB) |
| `blockState` | boolean | `false` | Highlight block state random ticks |
| `blockStateTickColor` | OColor | `8000FF00` | Color of the block-state highlight (ARGB) |
| `fluidState` | boolean | `false` | Highlight fluid state random ticks |
| `fluidStateTickColor` | OColor | `800000FF` | Color of the fluid-state highlight (ARGB) |
| `showTime` | int | `1` | Seconds to show each highlight |
