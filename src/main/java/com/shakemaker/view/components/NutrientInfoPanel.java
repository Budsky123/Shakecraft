package com.shakemaker.view.components;

import com.shakemaker.model.Fruit;
import com.shakemaker.model.NutrientInfo;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class NutrientInfoPanel extends VBox {
    private final VBox emptyState = new VBox(8);
    private final VBox detailState = new VBox(8);
    private final EmojiLabel heroEmoji = new EmojiLabel("", 64);
    private final Label nameLabel = new Label();
    private final Label descLabel = new Label();
    private final Label weightLabel = new Label();

    private final Label caloriesValue = new Label();
    private final Label proteinValue = new Label();
    private final Label carbsValue = new Label();
    private final Label fiberValue = new Label();
    private final Label sugarValue = new Label();
    private final Label vitaminCValue = new Label();
    private final Label potassiumValue = new Label();
    private final Label fatValue = new Label();

    public NutrientInfoPanel() {
        getStyleClass().add("nutrition-panel");
        setPadding(new Insets(16));
        setSpacing(12);

        emptyState.setAlignment(Pos.CENTER);
        emptyState.getChildren().addAll(
            new EmojiLabel("\uD83D\uDC40", 40),
            new Label("Hover a fruit to see details")
        );

        StackPane hero = new StackPane(heroEmoji);
        hero.getStyleClass().add("hero-emoji");

        detailState.getChildren().addAll(
            hero,
            nameLabel,
            descLabel,
            weightLabel,
            createRow("Calories", caloriesValue),
            createRow("Protein", proteinValue),
            createRow("Carbs", carbsValue),
            createRow("Fiber", fiberValue),
            createRow("Sugar", sugarValue),
            createRow("Vitamin C", vitaminCValue),
            createRow("Potassium", potassiumValue),
            createRow("Fat", fatValue)
        );

        getChildren().addAll(emptyState, detailState);
        showEmpty();
    }

    public void showEmpty() {
        emptyState.setVisible(true);
        emptyState.setManaged(true);
        detailState.setVisible(false);
        detailState.setManaged(false);
    }

    public void showFruit(Fruit fruit) {
        NutrientInfo n = fruit.getNutrients();
        heroEmoji.setText(fruit.getEmoji());
        nameLabel.setText(fruit.getName());
        descLabel.setText(fruit.getDescription());
        weightLabel.setText("Avg weight: " + fruit.getAvgWeightG() + "g");

        caloriesValue.setText(formatNumber(n.getCalories(), "kcal"));
        proteinValue.setText(formatNumber(n.getProtein(), "g"));
        carbsValue.setText(formatNumber(n.getCarbs(), "g"));
        fiberValue.setText(formatNumber(n.getFiber(), "g"));
        sugarValue.setText(formatNumber(n.getSugar(), "g"));
        vitaminCValue.setText(formatNumber(n.getVitaminC(), "mg"));
        potassiumValue.setText(formatNumber(n.getPotassium(), "mg"));
        fatValue.setText(formatNumber(n.getFat(), "g"));

        emptyState.setVisible(false);
        emptyState.setManaged(false);
        detailState.setVisible(true);
        detailState.setManaged(true);
    }

    private HBox createRow(String label, Label value) {
        Label name = new Label(label);
        HBox row = new HBox(8, name, value);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getStyleClass().add("nutrient-row");
        return row;
    }

    private String formatNumber(double value, String unit) {
        return String.format("%.1f %s", value, unit);
    }
}
