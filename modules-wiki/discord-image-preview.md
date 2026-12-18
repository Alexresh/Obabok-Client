# Discord Image Preview

A module that previews images linked in chat: when hovering over a clickable URL containing "discord", the image is downloaded asynchronously and shown as an in-game tooltip next to the cursor. GIFs are decoded frame by frame and can be animated, otherwise only the first frame is displayed.

## Classes

- [DiscordImagePreviewConfig.java](../modules/discord-image-preview/src/main/java/ru/obabok/discordimagepreview/DiscordImagePreviewConfig.java) — module config class: enables the preview, sets the maximum preview size in pixels and toggles GIF animation.
- [DiscordImagePreviewModuleInit.java](../modules/discord-image-preview/src/main/java/ru/obabok/discordimagepreview/DiscordImagePreviewModuleInit.java) — client-side entry point of the module: registers the `DiscordImagePreview` config in the configuration system.
- [DiscordImages.java](../modules/discord-image-preview/src/main/java/ru/obabok/discordimagepreview/DiscordImages.java) — image loader and cache: downloads images from Discord URLs on a background thread, decodes GIFs into frames via ImageIO, converts them to textures and caches the results.
- [ImagePreviewTooltip.java](../modules/discord-image-preview/src/main/java/ru/obabok/discordimagepreview/ImagePreviewTooltip.java) — tooltip component that renders the preview image (scaled to `maxPreviewSize`) and picks the current GIF frame based on elapsed time, looping the animation.
- [ChatScreenImagePreviewMixin.java](../modules/discord-image-preview/src/main/java/ru/obabok/discordimagepreview/mixin/ChatScreenImagePreviewMixin.java) — mixin for `ChatScreen`: detects hovered clickable URLs pointing to Discord images and shows the preview tooltip near the cursor.

## Config

| Parameter | Type | Default | Description |
|---|---|---|---|
| `enabled` | boolean | `false` | Enable image previews on hovering chat links |
| `maxPreviewSize` | int | `64` | Maximum preview size in pixels (by the longer side of the image) |
| `animateGifs` | boolean | `true` | Play GIF animation (otherwise only the first frame is shown) |
