package com.shakemaker.model;

import javafx.scene.paint.Color;

public class Fruit extends Ingredient implements NutrientProfile {
    private final Color color;
    private final int avgWeightG;
    private final String description;
    private final FruitCategory category;
    private final NutrientInfo nutrients;

    public Fruit(String id, String name, String emoji, Color color, int avgWeightG,
                 String description, FruitCategory category, NutrientInfo nutrients) {
        super(id, name, emoji);
        this.color = java.util.Objects.requireNonNull(color, "color");
        this.avgWeightG = avgWeightG;
        this.description = java.util.Objects.requireNonNull(description, "description");
        this.category = java.util.Objects.requireNonNull(category, "category");
        this.nutrients = java.util.Objects.requireNonNull(nutrients, "nutrients");
    }

    public Color getColor() {
        return color;
    }

    public int getAvgWeightG() {
        return avgWeightG;
    }

    public String getDescription() {
        return description;
    }

    public FruitCategory getCategory() {
        return category;
    }

    public NutrientInfo getNutrients() {
        return nutrients;
    }

    public String getColorHex() {
        int r = (int) Math.round(color.getRed() * 255.0);
        int g = (int) Math.round(color.getGreen() * 255.0);
        int b = (int) Math.round(color.getBlue() * 255.0);
        return String.format("#%02X%02X%02X", r, g, b);
    }
}
