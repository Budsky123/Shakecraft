package com.shakemaker.service;

import com.shakemaker.model.FruitSelection;
import com.shakemaker.model.MilkOption;
import com.shakemaker.model.ShakeRecipe;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public final class ShakeColorCalculator {
    private static final Color FALLBACK = Color.web("#F5E6D3");

    private ShakeColorCalculator() {
    }

    public static Color calculate(ShakeRecipe recipe) {
        List<FruitSelection> fruits = recipe.getFruits();
        if (fruits.isEmpty()) {
            return FALLBACK;
        }

        int totalQty = fruits.stream()
            .mapToInt(FruitSelection::getQuantity)
            .sum();
        double r = 0;
        double g = 0;
        double b = 0;

        for (FruitSelection fs : fruits) {
            Color c = fs.getFruit().getColor();
            double weight = (double) fs.getQuantity() / totalQty;
            r += c.getRed() * weight;
            g += c.getGreen() * weight;
            b += c.getBlue() * weight;
        }

        r = Math.min(1.0, r * 0.7 + 70.0 / 255.0);
        g = Math.min(1.0, g * 0.7 + 70.0 / 255.0);
        b = Math.min(1.0, b * 0.7 + 70.0 / 255.0);

        return Color.color(r, g, b);
    }

    public static LinearGradient buildShakeGradient(ShakeRecipe recipe) {
        List<FruitSelection> fruits = recipe.getFruits();
        if (fruits.isEmpty()) {
            Color top = FALLBACK.interpolate(Color.WHITE, 0.35);
            top = new Color(top.getRed(), top.getGreen(), top.getBlue(), 0.7);
            Color bottom = new Color(FALLBACK.getRed(), FALLBACK.getGreen(), FALLBACK.getBlue(), 0.95);
            return new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                List.of(new Stop(0, top), new Stop(1, bottom)));
        }

        int totalQty = fruits.stream()
            .mapToInt(FruitSelection::getQuantity)
            .sum();

        List<Stop> stops = new ArrayList<>();
        Color first = fruits.get(0).getFruit().getColor();
        Color top = first.interpolate(Color.WHITE, 0.35);
        top = new Color(top.getRed(), top.getGreen(), top.getBlue(), 0.7);
        stops.add(new Stop(0, top));

        double pos = 0;
        for (FruitSelection fs : fruits) {
            Color c = fs.getFruit().getColor();
            double weight = (double) fs.getQuantity() / totalQty;
            pos = Math.min(1.0, pos + weight);
            Color stopColor = new Color(c.getRed(), c.getGreen(), c.getBlue(), 0.95);
            stops.add(new Stop(pos, stopColor));
        }

        if (pos < 1.0) {
            Color last = fruits.get(fruits.size() - 1).getFruit().getColor();
            stops.add(new Stop(1.0, new Color(last.getRed(), last.getGreen(), last.getBlue(), 0.95)));
        }

        return new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE, stops);
    }

    public static Color getMilkTint(MilkOption milk) {
        if (milk == null) {
            return Color.rgb(255, 255, 255, 0.15);
        }

        switch (milk.getId()) {
            case "coconut_milk":
                return Color.rgb(255, 253, 245, 0.2);
            case "almond":
                return Color.rgb(245, 235, 210, 0.15);
            case "oat":
                return Color.rgb(240, 230, 200, 0.18);
            case "soy":
                return Color.rgb(250, 245, 220, 0.12);
            default:
                return Color.rgb(255, 255, 255, 0.15);
        }
    }
}
