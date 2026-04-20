package com.shakemaker.view.components;

import com.shakemaker.model.NutrientInfo;
import com.shakemaker.model.ShakeRecipe;
import com.shakemaker.service.NutritionCalculator;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class NutritionPanel extends VBox {
    private static final double MAX_CALORIES = 600;
    private static final double MAX_PROTEIN = 50;
    private static final double MAX_CARBS = 80;
    private static final double MAX_FIBER = 30;
    private static final double MAX_SUGAR = 60;
    private static final double MAX_FAT = 40;
    private static final double MAX_VITC = 400;
    private static final double MAX_POTASSIUM = 2000;

    private final Label caloriesValue = new Label();
    private final Label proteinValue = new Label();
    private final Label carbsValue = new Label();
    private final Label fiberValue = new Label();
    private final Label sugarValue = new Label();
    private final Label fatValue = new Label();
    private final Label vitaminCValue = new Label();
    private final Label potassiumValue = new Label();

    private final BarRow caloriesRow = new BarRow("Calories", caloriesValue, "#FF6B6B");
    private final BarRow proteinRow = new BarRow("Protein", proteinValue, "#4ECDC4");
    private final BarRow carbsRow = new BarRow("Carbs", carbsValue, "#FFB347");
    private final BarRow fiberRow = new BarRow("Fiber", fiberValue, "#95E1D3");
    private final BarRow sugarRow = new BarRow("Sugar", sugarValue, "#F38181");
    private final BarRow fatRow = new BarRow("Fat", fatValue, "#AA96DA");
    private final BarRow vitaminCRow = new BarRow("Vitamin C", vitaminCValue, "#FCE38A");
    private final BarRow potassiumRow = new BarRow("Potassium", potassiumValue, "#EAFFD0");

    public NutritionPanel() {
        getStyleClass().add("nutrition-panel");
        setPadding(new Insets(16));
        setSpacing(10);

        Label title = new Label("Nutrition Facts");
        title.getStyleClass().add("panel-title");

        getChildren().addAll(
            title,
            caloriesRow,
            proteinRow,
            carbsRow,
            fiberRow,
            sugarRow,
            fatRow,
            vitaminCRow,
            potassiumRow
        );
    }

    public void update(ShakeRecipe recipe) {
        NutrientInfo info = NutritionCalculator.calculate(recipe);

        caloriesValue.setText(String.format("%.0f kcal", info.getCalories()));
        proteinValue.setText(String.format("%.1f g", info.getProtein()));
        carbsValue.setText(String.format("%.1f g", info.getCarbs()));
        fiberValue.setText(String.format("%.1f g", info.getFiber()));
        sugarValue.setText(String.format("%.1f g", info.getSugar()));
        fatValue.setText(String.format("%.1f g", info.getFat()));
        vitaminCValue.setText(String.format("%.0f mg", info.getVitaminC()));
        potassiumValue.setText(String.format("%.0f mg", info.getPotassium()));

        caloriesRow.setPercent(info.getCalories() / MAX_CALORIES);
        proteinRow.setPercent(info.getProtein() / MAX_PROTEIN);
        carbsRow.setPercent(info.getCarbs() / MAX_CARBS);
        fiberRow.setPercent(info.getFiber() / MAX_FIBER);
        sugarRow.setPercent(info.getSugar() / MAX_SUGAR);
        fatRow.setPercent(info.getFat() / MAX_FAT);
        vitaminCRow.setPercent(info.getVitaminC() / MAX_VITC);
        potassiumRow.setPercent(info.getPotassium() / MAX_POTASSIUM);
    }

    private static final class BarRow extends VBox {
        private final Label label;
        private final Label value;
        private final StackPane track = new StackPane();
        private final Region fill = new Region();

        private BarRow(String name, Label value, String color) {
            this.label = new Label(name);
            this.value = value;

            HBox header = new HBox(8, this.label, this.value);
            header.setAlignment(Pos.CENTER_LEFT);
            HBox.setHgrow(this.value, Priority.ALWAYS);
            this.value.setAlignment(Pos.CENTER_RIGHT);

            track.getStyleClass().add("nutrient-bar-track");
            fill.getStyleClass().add("nutrient-bar-fill");
            fill.setStyle("-fx-background-color: " + color + ";");
            track.getChildren().add(fill);
            track.setPrefHeight(10);

            getChildren().addAll(header, track);
            setSpacing(4);
        }

        private void setPercent(double percent) {
            double clamped = Math.max(0, Math.min(1, percent));
            fill.prefWidthProperty().unbind();
            fill.prefWidthProperty().bind(track.widthProperty().multiply(clamped));
        }
    }
}
