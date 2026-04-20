package com.shakemaker.model;

public class MilkOption extends Ingredient implements NutrientProfile {
    private final double caloriesPer100ml;
    private final double fatPer100ml;
    private final double proteinPer100ml;
    private final double carbsPer100ml;
    private final double sugarPer100ml;

    public MilkOption(String id, String name, String emoji,
                      double caloriesPer100ml, double fatPer100ml,
                      double proteinPer100ml, double carbsPer100ml,
                      double sugarPer100ml) {
        super(id, name, emoji);
        this.caloriesPer100ml = caloriesPer100ml;
        this.fatPer100ml = fatPer100ml;
        this.proteinPer100ml = proteinPer100ml;
        this.carbsPer100ml = carbsPer100ml;
        this.sugarPer100ml = sugarPer100ml;
    }

    public double getCaloriesPer100ml() {
        return caloriesPer100ml;
    }

    public double getFatPer100ml() {
        return fatPer100ml;
    }

    public double getProteinPer100ml() {
        return proteinPer100ml;
    }

    public double getCarbsPer100ml() {
        return carbsPer100ml;
    }

    public double getSugarPer100ml() {
        return sugarPer100ml;
    }

    @Override
    public NutrientInfo getNutrients() {
        return new NutrientInfo(
            caloriesPer100ml,
            proteinPer100ml,
            carbsPer100ml,
            0,
            sugarPer100ml,
            0,
            0,
            fatPer100ml
        );
    }
}
