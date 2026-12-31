package bolo.bettertorch.model;

import necesse.gfx.gameTexture.GameTexture;
import necesse.inventory.InventoryItem;
import necesse.inventory.item.placeableItem.objectItem.TorchObjectItem;
import necesse.level.gameObject.GameObject;
import necesse.level.maps.Level;
import necesse.level.maps.light.LightManager;

public class BetterTorchItem extends TorchObjectItem {

    // Vanilla uses 100 for a held torch and 150 for a placed torch.
    private static final float HELD_LIGHT_SCALE = (float) LightManager.twoThirdsLight / LightManager.maxLight;
    // Let the light fade to zero within the area the moving light map updates.
    private static final int MAX_HELD_LIGHT = LightManager.particleLightDistance * LightManager.airMod;

    public BetterTorchItem(BetterTorchObject torch) {
        super(torch, false);
    }

    @Override
    protected void loadHoldTextures() {
        holdTexture = GameTexture.fromFile("player/holditems/torch");
    }

    @Override
    public void refreshLight(Level level, float x, float y, InventoryItem item, boolean held) {
        if (!held) {
            super.refreshLight(level, x, y, item, false);
            return;
        }

        GameObject torch = getObject();
        int lightLevel = Math.min(Math.round(torch.lightLevel * HELD_LIGHT_SCALE), MAX_HELD_LIGHT);
        if (lightLevel > 0) {
            level.lightManager.refreshParticleLightFloat(x, y, torch.lightHue, torch.lightSat, lightLevel);
        }
    }
}
