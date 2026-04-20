package com.shakemaker.view;

import com.shakemaker.controller.MainController;
import com.shakemaker.controller.MainController.Step;
import com.shakemaker.model.AddonSelection;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.model.NutrientInfo;
import com.shakemaker.service.NutritionCalculator;
import com.shakemaker.view.components.NutritionPanel;
import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class ResultView implements ViewNode {
    private final VBox root = new VBox(20);
    private final ShakeGlassRenderer renderer = new ShakeGlassRenderer();
    private final NutritionPanel nutritionPanel = new NutritionPanel();
    private final GridPane ingredientGrid = new GridPane();
    private final Label tipLabel = new Label();
    private final VBox badgeBox = new VBox(6);
    private final Button restartButton = new Button("Make Another");

    private final MainController controller;

    public ResultView(MainController controller) {
        this.controller = controller;
        root.setPadding(new Insets(24));

        VBox header = new VBox(4);
        Label title = new Label("Your Tropical Shake");
        title.getStyleClass().add("view-title");
        Label subtitle = new Label("Nutrition and ingredients summary");
        subtitle.getStyleClass().add("view-subtitle");
        header.getChildren().addAll(title, subtitle);

        VBox left = new VBox(12, renderer);
        left.setAlignment(Pos.TOP_CENTER);
        VBox.setMargin(renderer, new Insets(88, 0, 0, 0));

        ingredientGrid.setHgap(16);
        ingredientGrid.setVgap(6);
        VBox right = new VBox(12, nutritionPanel, ingredientGrid, badgeBox, tipLabel);
        tipLabel.getStyleClass().add("health-tip-box");

        HBox main = new HBox(24, left, right);
        HBox.setHgrow(right, Priority.ALWAYS);

        HBox controls = new HBox(restartButton);
        controls.setAlignment(Pos.CENTER);
        restartButton.getStyleClass().add("btn-primary");
        restartButton.setOnAction(event -> controller.restart());

        root.getChildren().addAll(header, main, controls);

        controller.currentStepProperty().addListener((obs, oldStep, newStep) -> {
            if (newStep == Step.RESULT) {
                update();
            }
        });
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    private void update() {
        renderer.setRecipe(controller.getRecipe());
        nutritionPanel.update(controller.getRecipe());
        updateIngredients();
        updateTips();
        updateBadges();
    }

    private void updateIngredients() {
        ingredientGrid.getChildren().clear();
        List<String> lines = new ArrayList<>();
        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            lines.add(selection.getFruit().getName() + " x" + selection.getQuantity());
        }
        if (controller.getRecipe().getMilk() != null) {
            lines.add(controller.getRecipe().getMilk().getName() + " "
                + controller.getRecipe().getMilkAmountMl() + "ml");
        }
        for (AddonSelection selection : controller.getRecipe().getAddons()) {
            lines.add(selection.getAddon().getName() + " "
                + formatAmount(selection.getAmount()) + " "
                + selection.getAddon().getUnit());
        }

        int row = 0;
        int col = 0;
        for (String line : lines) {
            Label label = new Label(line);
            label.getStyleClass().add("ingredient-line");
            ingredientGrid.add(label, col, row);
            row++;
            if (row >= 5) {
                row = 0;
                col++;
            }
        }
    }

    private void updateTips() {
        NutrientInfo info = NutritionCalculator.calculate(controller.getRecipe());
        double calories = info.getCalories();
        if (calories < 200) {
            tipLabel.setText("Light & Refreshing! A guilt-free tropical treat.");
        } else if (calories < 400) {
            tipLabel.setText("Balanced & Nutritious! A perfect meal replacement shake.");
        } else {
            tipLabel.setText("Rich & Indulgent! A decadent tropical delight.");
        }
    }

    private void updateBadges() {
        badgeBox.getChildren().clear();
        NutrientInfo info = NutritionCalculator.calculate(controller.getRecipe());
        if (info.getVitaminC() > 100) {
            badgeBox.getChildren().add(new Label("Vitamin C Powerhouse!"));
        }
        if (info.getProtein() > 15) {
            badgeBox.getChildren().add(new Label("High Protein!"));
        }
        if (info.getFiber() > 10) {
            badgeBox.getChildren().add(new Label("Fiber Rich!"));
        }
    }

    private String formatAmount(double amount) {
        if (Math.abs(amount - Math.round(amount)) < 0.0001) {
            return String.valueOf((int) Math.round(amount));
        }
        return String.format("%.1f", amount);
    }
}
