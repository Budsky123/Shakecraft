package com.shakemaker.model;

public class Addon extends Ingredient implements NutrientProfile {
    private final AddonCategory category;
    private final String unit;
    private final double defaultAmount;
    private final double maxAmount;
    private final double step;
    private final double caloriesPerUnit;
    private final double sugarPerUnit;
    private final double proteinPerUnit;

    public Addon(String id, String name, String emoji, AddonCategory category,
                 String unit, double defaultAmount, double maxAmount, double step,
                 double caloriesPerUnit, double sugarPerUnit, double proteinPerUnit) {
        super(id, name, emoji);
        this.category = java.util.Objects.requireNonNull(category, "category");
        this.unit = java.util.Objects.requireNonNull(unit, "unit");
        this.defaultAmount = defaultAmount;
        this.maxAmount = maxAmount;
        this.step = step;
        this.caloriesPerUnit = caloriesPerUnit;
        this.sugarPerUnit = sugarPerUnit;
        this.proteinPerUnit = proteinPerUnit;
    }

    public AddonCategory getCategory() {
        return category;
    }

    public String getUnit() {
        return unit;
    }

    public double getDefaultAmount() {
        return defaultAmount;
    }

    public double getMaxAmount() {
        return maxAmount;
    }

    public double getStep() {
        return step;
    }

    public double getCaloriesPerUnit() {
        return caloriesPerUnit;
    }

    public double getSugarPerUnit() {
        return sugarPerUnit;
    }

    public double getProteinPerUnit() {
        return proteinPerUnit;
    }

    @Override
    public NutrientInfo getNutrients() {
        return new NutrientInfo(
            caloriesPerUnit,
            proteinPerUnit,
            0,
            0,
            sugarPerUnit,
            0,
            0,
            0
        );
    }
}
