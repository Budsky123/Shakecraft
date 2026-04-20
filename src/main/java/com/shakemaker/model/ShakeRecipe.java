package com.shakemaker.model;

import com.shakemaker.data.MilkData;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ShakeRecipe {
    private final ObservableList<FruitSelection> fruits =
        FXCollections.observableArrayList();
    private final ObjectProperty<MilkOption> milk = new SimpleObjectProperty<>();
    private final IntegerProperty milkAmountMl = new SimpleIntegerProperty(200);
    private final ObservableList<AddonSelection> addons =
        FXCollections.observableArrayList();

    public void reset() {
        fruits.clear();
        milk.set(MilkData.getDefault());
        milkAmountMl.set(200);
        addons.clear();
    }

    public ObservableList<FruitSelection> getFruits() {
        return fruits;
    }

    public ObjectProperty<MilkOption> milkProperty() {
        return milk;
    }

    public MilkOption getMilk() {
        return milk.get();
    }

    public void setMilk(MilkOption milk) {
        this.milk.set(milk);
    }

    public IntegerProperty milkAmountMlProperty() {
        return milkAmountMl;
    }

    public int getMilkAmountMl() {
        return milkAmountMl.get();
    }

    public void setMilkAmountMl(int amount) {
        this.milkAmountMl.set(amount);
    }

    public ObservableList<AddonSelection> getAddons() {
        return addons;
    }
}
