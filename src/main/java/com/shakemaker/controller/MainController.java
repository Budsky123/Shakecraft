package com.shakemaker.controller;

import com.shakemaker.model.Addon;
import com.shakemaker.model.AddonSelection;
import com.shakemaker.model.Fruit;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.model.MilkOption;
import com.shakemaker.model.ShakeRecipe;
import java.util.Optional;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class MainController {
    public enum Step {
        FRUITS,
        MILK,
        ADDONS,
        BLENDING,
        RESULT
    }

    private static final int MAX_FRUIT_QTY = 5;

    private final ObjectProperty<Step> currentStep =
        new SimpleObjectProperty<>(Step.FRUITS);
    private final ShakeRecipe recipe = new ShakeRecipe();

    public MainController() {
        recipe.reset();
    }

    public void goToFruits() {
        currentStep.set(Step.FRUITS);
    }

    public void goToMilk() {
        currentStep.set(Step.MILK);
    }

    public void goToAddons() {
        currentStep.set(Step.ADDONS);
    }

    public void startBlending() {
        currentStep.set(Step.BLENDING);
    }

    public void showResult() {
        currentStep.set(Step.RESULT);
    }

    public void restart() {
        recipe.reset();
        currentStep.set(Step.FRUITS);
    }

    public void addFruit(Fruit fruit) {
        if (fruit == null) {
            throw new IllegalArgumentException("fruit is required");
        }

        Optional<FruitSelection> existing = recipe.getFruits().stream()
            .filter(fs -> fs.getFruit().getId().equals(fruit.getId()))
            .findFirst();
        if (existing.isPresent()) {
            FruitSelection fs = existing.get();
            if (fs.getQuantity() < MAX_FRUIT_QTY) {
                fs.setQuantity(fs.getQuantity() + 1);
            }
        } else {
            recipe.getFruits().add(new FruitSelection(fruit, 1));
        }
    }

    public void removeFruit(Fruit fruit) {
        if (fruit == null) {
            throw new IllegalArgumentException("fruit is required");
        }

        Optional<FruitSelection> existing = recipe.getFruits().stream()
            .filter(fs -> fs.getFruit().getId().equals(fruit.getId()))
            .findFirst();
        if (existing.isPresent()) {
            FruitSelection fs = existing.get();
            if (fs.getQuantity() <= 1) {
                recipe.getFruits().remove(fs);
            } else {
                fs.setQuantity(fs.getQuantity() - 1);
            }
        }
    }

    public void setAddonAmount(Addon addon, double amount) {
        if (addon == null) {
            throw new IllegalArgumentException("addon is required");
        }

        double clamped = Math.max(0, Math.min(addon.getMaxAmount(), amount));
        Optional<AddonSelection> existing = recipe.getAddons().stream()
            .filter(as -> as.getAddon().getId().equals(addon.getId()))
            .findFirst();
        if (clamped == 0) {
            existing.ifPresent(as -> recipe.getAddons().remove(as));
        } else if (existing.isPresent()) {
            existing.get().setAmount(clamped);
        } else {
            recipe.getAddons().add(new AddonSelection(addon, clamped));
        }
    }

    public void setMilk(MilkOption milk) {
        if (milk == null) {
            throw new IllegalArgumentException("milk is required");
        }
        recipe.setMilk(milk);
    }

    public void setMilkAmountMl(int amountMl) {
        if (amountMl <= 0) {
            throw new IllegalArgumentException("amount must be > 0");
        }
        recipe.setMilkAmountMl(amountMl);
    }

    public ObjectProperty<Step> currentStepProperty() {
        return currentStep;
    }

    public Step getCurrentStep() {
        return currentStep.get();
    }

    public ShakeRecipe getRecipe() {
        return recipe;
    }
}
