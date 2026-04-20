package com.shakemaker.model;

import java.util.Objects;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class FruitSelection {
    private final Fruit fruit;
    private final IntegerProperty quantity = new SimpleIntegerProperty();

    public FruitSelection(Fruit fruit, int quantity) {
        this.fruit = Objects.requireNonNull(fruit, "fruit");
        this.quantity.set(quantity);
    }

    public Fruit getFruit() {
        return fruit;
    }

    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }
}
