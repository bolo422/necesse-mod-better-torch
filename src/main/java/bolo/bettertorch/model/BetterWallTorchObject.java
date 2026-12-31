package bolo.bettertorch.model;

import necesse.gfx.gameTexture.GameTexture;
import necesse.level.gameObject.WallTorchObject;
import necesse.level.maps.Level;

public class BetterWallTorchObject extends WallTorchObject {

    public BetterWallTorchObject(float lightHue, float lightSat, int lightLevel) {
        this.lightHue = lightHue;
        this.lightSat = lightSat;
        this.lightLevel = lightLevel;
    }

    @Override
    public void loadTextures() {
        texture = GameTexture.fromFile("objects/" + getStringID());
    }

    @Override
    public int getLightLevel(Level level, int layer, int tileX, int tileY) {
        // WallTorchObject returns a fixed light level for the standard torch.
        return isActive(level, layer, tileX, tileY) ? lightLevel : 0;
    }
}
