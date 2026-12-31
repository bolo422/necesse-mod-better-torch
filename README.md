A stronger torch for Necesse that can be carried in hand or placed on the ground or on walls.

Check out the [Steam workshop page for the mod.](https://steamcommunity.com/sharedfiles/filedetails/?id=3311404008)

### Local build and testing

Use JDK 17 or later. On Windows, the build looks for Necesse in the default Steam install directory. Set `-PnecesseDir` if the game is installed elsewhere.

```powershell
.\gradlew.bat buildModJar
.\gradlew.bat runClient -PnecesseDataDir=build/local-test
```

The JAR is generated in `build/jar/`. The second command loads the local build as a development mod and keeps the test profile under `build/local-test/`.

New settings files are created at `cfg/bettertorch/settings.cfg` under the game's data directory. If that file is absent, the mod reads an existing `settings/bettertorch/settings.cfg` from the game installation.

For the new lighting in an existing config, set `lightLevel=285`, `lightHue=50.0`, and `lightSat=0.12`. Select the torch in the hotbar to carry it. Held light uses the configured hue and saturation and two-thirds of the placed light level, up to 150 within the game's moving-light range.

For multiplayer, install the same mod version on the server and on every client, and use the same `recipeDifficulty` on all of them.

### Torch artwork

The wall variant uses `objects/wallbettertorch.png` with the game's built-in placement, rendering, and wiring. The atlas uses 32 × 32 cells with four rows for directions and two columns for the lit and unlit states.

Fences and other holders that hide the ground shadow use `objects/bettertorch_decor.png` and `objects/bettertorch_decor_off.png`.

The in-hand animation uses the game's `player/holditems/torch.png` texture.

### I'm not an artist, so if you want to submit a better texture for my mod I may accept it :)
Here's the current textures and how to submit a new one:
- [Torch object textures, ON and OFF versions](https://github.com/bolo422/necesse-mod-better-torch/tree/main/src/main/resources/objects)
- [Torch item texture (current the same as object)](https://github.com/bolo422/necesse-mod-better-torch/blob/main/src/main/resources/items/bettertorch.png)
- [Mod cover (Steam workshop icon)](https://github.com/bolo422/necesse-mod-better-torch/blob/main/src/main/resources/preview.png)
- My discord for your submission: `bolo422` (you can also make a pull request on github if you know how to do it)
