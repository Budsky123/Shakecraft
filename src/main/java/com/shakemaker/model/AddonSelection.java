package com.shakemaker.model;

import java.util.Objects;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class AddonSelection {
    private final Addon addon;
    private final DoubleProperty amount = new SimpleDoubleProperty();

    public AddonSelection(Addon addon, double amount) {
        this.addon = Objects.requireNonNull(addon, "addon");
        this.amount.set(amount);
    }

    public Addon getAddon() {
        return addon;
    }

    public double getAmount() {
        return amount.get();
    }

    public void setAmount(double amount) {
        this.amount.set(amount);
    }

    public DoubleProperty amountProperty() {
        return amount;
    }
}
