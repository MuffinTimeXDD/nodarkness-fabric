<img src="src/main/resources/assets/nodarkness/icon.png" width="128" alt="No Darkness logo">

# No Darkness

A small Fabric mod for Minecraft 26.4 that removes the **Darkness** effect.

The Warden and sculk shriekers normally cover your screen in pulsing darkness. With this mod you never get the effect, so you can see clearly in the Deep Dark. The Warden itself is unchanged: it still hears you, chases you and hits just as hard.

## What it blocks

- The Warden's darkness pulse
- Sculk shriekers
- Darkness from `/effect` and from any other source

Other effects (Speed, Blindness, Night Vision and so on) still work normally.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) 0.20 or newer for Minecraft 26.4.
2. Download the jar from the [Releases](https://github.com/MuffinTimeXDD/nodarkness-fabric/releases) page.
3. Put it in your `mods` folder.

Fabric API is **not** needed.

## Where to install it

| Setup | Works? |
|---|---|
| Single player | Yes |
| Server with the mod | Yes, for every player on it |
| Only your client, on a server without the mod | Yes, just for you |

## Building from source

Requires Java 25.

```
./gradlew build
```

The jar ends up in `build/libs/`.

## License

MIT: free to use, change, share and include in modpacks, as long as the [LICENSE](LICENSE) file with the copyright notice stays with it.

Made by MuffinTime.
