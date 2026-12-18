# Lag Detector

A module that detects client lag by monitoring server packets: it records the time of received packets, and when no packet arrives for longer than a threshold (ms), a red "LAG <seconds>" warning is drawn at the top center of the screen. Toggled via config with a configurable threshold.

## Classes

- [LagDetectorConfig.java](../modules/lag-detector/src/main/java/ru/obabok/lagdetector/LagDetectorConfig.java) — module config class: enables the lag detector and sets the packet-timeout threshold in milliseconds.
- [LagDetectorHud.java](../modules/lag-detector/src/main/java/ru/obabok/lagdetector/LagDetectorHud.java) — HUD render listener that draws a red "LAG <seconds>" banner at the top of the screen while lagging.
- [LagDetectorModuleInit.java](../modules/lag-detector/src/main/java/ru/obabok/lagdetector/LagDetectorModuleInit.java) — client-side entry point of the module: registers the `LagDetector` config, hooks the HUD listener and tracks packet timestamps / lag state.
- [ClientPacketListenerMixin.java](../modules/lag-detector/src/main/java/ru/obabok/lagdetector/mixin/ClientPacketListenerMixin.java) — mixin for `ClientPacketListener`: on every received time-update packet it refreshes the "last packet" timestamp used by the detector.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `lagDetectorEnabled` | boolean | `false` | Enable the lag detector HUD warning |
| `threshold` | int | `1500` | Time in milliseconds without packets before "LAG" is shown |
