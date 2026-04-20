package com.shakemaker.service;

import com.shakemaker.model.AddonSelection;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.model.MilkOption;
import com.shakemaker.model.NutrientInfo;
import com.shakemaker.model.ShakeRecipe;

public final class NutritionCalculator {
    private NutritionCalculator() {
    }

    public static NutrientInfo calculate(ShakeRecipe recipe) {
        NutrientInfo total = new NutrientInfo(0, 0, 0, 0, 0, 0, 0, 0);

        for (FruitSelection fs : recipe.getFruits()) {
            total = total.add(fs.getFruit().getNutrients().scale(fs.getQuantity()));
        }

        MilkOption milk = recipe.getMilk();
        if (milk != null) {
            double milkFactor = recipe.getMilkAmountMl() / 100.0;
            total = total.add(milk.getNutrients().scale(milkFactor));
        }

        for (AddonSelection as : recipe.getAddons()) {
            total = total.add(as.getAddon().getNutrients().scale(as.getAmount()));
        }

        return total;
    }
}
