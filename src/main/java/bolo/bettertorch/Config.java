package bolo.bettertorch;

import necesse.engine.GlobalData;
import necesse.engine.registries.RecipeTechRegistry;
import necesse.inventory.recipe.Ingredient;
import necesse.inventory.recipe.Recipe;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;

public class Config {

    private static final float DEFAULT_LIGHT_HUE = 50F;
    private static final float DEFAULT_LIGHT_SATURATION = 0.12F;
    private static final int DEFAULT_LIGHT_LEVEL = 285;

    private Float lightHue = DEFAULT_LIGHT_HUE;
    private Float lightSat = DEFAULT_LIGHT_SATURATION;
    private Integer lightLevel = DEFAULT_LIGHT_LEVEL;
    private String recipeDifficulty = "MEDIUM";

    public Config() {
        this(DEFAULT_LIGHT_HUE, DEFAULT_LIGHT_SATURATION, DEFAULT_LIGHT_LEVEL, "MEDIUM");
    }

    public Config(Float lightHue, Float lightSat, Integer lightLevel, String recipeDifficulty) {
        this.lightHue = lightHue;
        this.lightSat = lightSat;
        this.lightLevel = lightLevel;
        this.setRecipeDifficulty(recipeDifficulty);
    }

    public Config(String configFileName) {
        System.out.println("Loading config for Better Torch Mod...");
        Path file = Path.of(GlobalData.cfgPath(), "bettertorch", configFileName);
        Path legacyFile = Path.of(GlobalData.rootPath(), "settings", "bettertorch", configFileName);
        try {
            if (Files.notExists(file)) {
                if (Files.isRegularFile(legacyFile)) {
                    file = legacyFile;
                } else {
                    createNewFile(file);
                }
            }
            try (BufferedReader reader = Files.newBufferedReader(file)) {
                loadConfig(reader);
            }
        } catch (IOException ex) {
            System.err.println("Better Torch could not read " + file + ": " + ex.getMessage());
        }
    }

    private void loadConfig(BufferedReader reader) throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.strip();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] setting = line.split("=", 2);
            if (setting.length != 2) {
                continue;
            }
            String key = setting[0].strip();
            String value = setting[1].strip();
            try {
                switch (key) {
                    case "lightHue" -> lightHue = parseFiniteFloat(value);
                    case "lightSat" -> lightSat = parseFiniteFloat(value);
                    case "lightLevel" -> lightLevel = Integer.parseInt(value);
                    case "recipeDifficulty" -> setRecipeDifficulty(value);
                }
            } catch (NumberFormatException ex) {
                System.err.println("Better Torch ignored invalid " + key + " value: " + value);
            }
        }
    }

    private static float parseFiniteFloat(String value) {
        float number = Float.parseFloat(value);
        if (!Float.isFinite(number)) {
            throw new NumberFormatException("Expected a finite number");
        }
        return number;
    }

    private static void createNewFile(Path file) throws IOException {
        Files.createDirectories(file.getParent());
        try {
            Files.writeString(file, """
                    # The standard torch has light level 150.
                    lightLevel=%s
                    # The default uses the standard torch's warm hue with a softer tint.
                    lightHue=%s
                    lightSat=%s
                    # EASY: 2 torches by hand.
                    # MEDIUM: 4 torches at a workstation.
                    # HARD: 4 torches and 4 of any stone at a workstation. Uncrafting returns only the torches.
                    recipeDifficulty=MEDIUM
                    """.formatted(DEFAULT_LIGHT_LEVEL, DEFAULT_LIGHT_HUE, DEFAULT_LIGHT_SATURATION),
                    StandardOpenOption.CREATE_NEW);
        } catch (FileAlreadyExistsException ignored) {
            // Another instance created the file first.
        }
    }

    public Float getLightHue() {
        return this.lightHue;
    }

    public Float getLightSat() {
        return this.lightSat;
    }

    public Integer getLightLevel() {
        return this.lightLevel;
    }

    public String getRecipeDifficulty() {
        return recipeDifficulty;
    }

    private void setRecipeDifficulty(String recipeDifficulty) {
        String difficulty = recipeDifficulty == null ? "" : recipeDifficulty.strip().toUpperCase(Locale.ROOT);
        this.recipeDifficulty = switch (difficulty) {
            case "EASY", "HARD" -> difficulty;
            default -> "MEDIUM";
        };
    }

    public Recipe getCraftingRecipe() {
        switch (this.recipeDifficulty) {
            case "EASY":
                return new Recipe(
                        "bettertorch",
                        1,
                        RecipeTechRegistry.NONE,
                        new Ingredient[]{
                                new Ingredient("torch", 2)
                        }
                );
            case "HARD":
                return new Recipe(
                        "bettertorch",
                        1,
                        RecipeTechRegistry.WORKSTATION,
                        new Ingredient[]{
                                new Ingredient("torch", 4),
                                new Ingredient("anystone", 4)
                        }
                );
            case "MEDIUM":
            default:
                return new Recipe(
                        "bettertorch",
                        1,
                        RecipeTechRegistry.WORKSTATION,
                        new Ingredient[]{
                                new Ingredient("torch", 4)
                        }
                );
        }
    }

    public Recipe getUncraftingRecipe() {
        switch (this.recipeDifficulty) {
            case "EASY":
                return new Recipe(
                        "torch",
                        2,
                        RecipeTechRegistry.NONE,
                        new Ingredient[]{
                                new Ingredient("bettertorch", 1)
                        }
                );
            case "MEDIUM":
            case "HARD":
            default:
                return new Recipe(
                        "torch",
                        4,
                        RecipeTechRegistry.WORKSTATION,
                        new Ingredient[]{
                                new Ingredient("bettertorch", 1)
                        }
                );
        }
    }

    public float getRecipeBrokerValue() {
        switch (this.recipeDifficulty) {
            case "EASY":
                return 0.2F;
            case "HARD":
                return 0.8F;
            case "MEDIUM":
            default:
                return 0.4F;
        }
    }

}
