# Sakura assets

`Sakura` is registered as the built-in `Blue` theme in `Theme.java` to preserve the Telegram theme key expected by existing settings. The vector wallpaper source `sakura-wallpaper.svg` is rendered by the Android CI workflow at 1080x2400 and embedded into `sakura.attheme` as a JPEG wallpaper payload. The palette uses cherry-red accents and pale translucent rose surfaces.

The light built-in Blue theme uses the wallpaper behind fragment screens; ChatActivity continues to render its own chat wallpaper. The main white surfaces, top panels, message bubbles, and composer use pale translucent rose values, while the default Blue accent is switched to sakura red.
