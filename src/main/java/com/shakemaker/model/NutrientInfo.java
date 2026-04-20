package com.shakemaker.model;

public class NutrientInfo {
    private final double calories;
    private final double protein;
    private final double carbs;
    private final double fiber;
    private final double sugar;
    private final double vitaminC;
    private final double potassium;
    private final double fat;

    public NutrientInfo(double calories, double protein, double carbs, double fiber,
                        double sugar, double vitaminC, double potassium, double fat) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fiber = fiber;
        this.sugar = sugar;
        this.vitaminC = vitaminC;
        this.potassium = potassium;
        this.fat = fat;
    }

    public double getCalories() {
        return calories;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getFiber() {
        return fiber;
    }

    public double getSugar() {
        return sugar;
    }

    public double getVitaminC() {
        return vitaminC;
    }

    public double getPotassium() {
        return potassium;
    }

    public double getFat() {
        return fat;
    }

    public NutrientInfo scale(double factor) {
        return new NutrientInfo(
            calories * factor,
            protein * factor,
            carbs * factor,
            fiber * factor,
            sugar * factor,
            vitaminC * factor,
            potassium * factor,
            fat * factor
        );
    }

    public NutrientInfo add(NutrientInfo other) {
        return new NutrientInfo(
            calories + other.calories,
            protein + other.protein,
            carbs + other.carbs,
            fiber + other.fiber,
            sugar + other.sugar,
            vitaminC + other.vitaminC,
            potassium + other.potassium,
            fat + other.fat
        );
    }
}
