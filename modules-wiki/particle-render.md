# Particle Render

A module for inspecting particles in the world: it can draw bounding boxes of every particle via `LevelRender` and render each particle's class name (with a "Module" suffix stripped) as a nametag above it. Both visualizations are toggled separately via config.

## Classes

- [ParticleLevelRenderListener.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/ParticleLevelRenderListener.java) — level render listener that, when enabled, adds the bounding box of every particle from the particle engine to `LevelRender`.
- [ParticleRenderConfig.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/ParticleRenderConfig.java) — module config class: flags for drawing particle bounding boxes and showing particle names.
- [ParticleRenderModuleInit.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/ParticleRenderModuleInit.java) — entry point of the module: registers the `ParticleRender` config and hooks both render listeners into `LevelRender` and `SubmitsRender`.
- [ParticleSubmitsListener.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/ParticleSubmitsListener.java) — submits listener that renders each particle's class name as a nametag above its bounding box.
- [ParticleEngineAccessor.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/mixin/ParticleEngineAccessor.java) — mixin accessor exposing the private `particles` map (render type → particle group) of `ParticleEngine`.
- [ParticleGroupAccessor.java](../modules/particle-render/src/main/java/ru/obabok/particlerender/mixin/ParticleGroupAccessor.java) — mixin accessor exposing the queue of particles inside a `ParticleGroup`.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `boundingBox` | boolean | `false` | Draw bounding boxes of particles in the world |
| `particleName` | boolean | `false` | Show particle class names as nametags above them |
