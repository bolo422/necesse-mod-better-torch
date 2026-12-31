package bolo.bettertorch;

import bolo.bettertorch.model.BetterTorchObject;
import bolo.bettertorch.model.BetterWallTorchObject;
import necesse.engine.modLoader.annotations.ModEntry;
import necesse.engine.registries.ObjectRegistry;
import necesse.inventory.recipe.Recipes;

@ModEntry
public class BetterTorchMod {

    private static final String TORCH_ID = "bettertorch";
    private static final String WALL_TORCH_ID = "wallbettertorch";

    private static Config config;

    public void preInit() {
        System.out.println("Pre-Init Better Torch Mod...");
        config = new Config("settings.cfg");
        System.out.println(
                "Better Torch Mod initialization completed! " +
                        "lightHue {" + config.getLightHue() + "}, " +
                        "lightSat {" + config.getLightSat() + "}, " +
                        "lightLevel {" + config.getLightLevel() + "}, " +
                        "recipeDifficulty {" + config.getRecipeDifficulty() + "}");
    }

    public void init() {
        float lightHue = config.getLightHue();
        float lightSat = config.getLightSat();
        int lightLevel = config.getLightLevel();
        ObjectRegistry.registerObject(
                TORCH_ID,
                new BetterTorchObject(lightHue, lightSat, lightLevel)
                        .setWallPlaceObjectStringID(WALL_TORCH_ID),
                config.getRecipeBrokerValue(),
                true);
        ObjectRegistry.registerObject(
                WALL_TORCH_ID,
                new BetterWallTorchObject(lightHue, lightSat, lightLevel)
                        .setItemDroppedStringID(TORCH_ID),
                0F,
                false);
    }

    public void postInit() {
        Recipes.registerModRecipe(config.getCraftingRecipe());
        Recipes.registerModRecipe(config.getUncraftingRecipe());
    }
}
