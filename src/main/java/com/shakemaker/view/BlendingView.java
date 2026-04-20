package com.shakemaker.view;

import com.shakemaker.controller.MainController;
import com.shakemaker.controller.MainController.Step;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.service.ShakeColorCalculator;
import com.shakemaker.view.components.EmojiLabel;
import java.util.ArrayList;
import java.util.List;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class BlendingView implements ViewNode {
    private final VBox root = new VBox(20);
    private final EmojiLabel blenderEmoji = new EmojiLabel("\uD83E\uDDC3", 80);
    private final HBox ingredientRow = new HBox(12);
    private final Rectangle progressFill = new Rectangle(0, 10);
    private final Label percentLabel = new Label("0%");

    private final List<Animation> runningAnimations = new ArrayList<>();
    private Timeline progressTimeline;

    private final MainController controller;

    public BlendingView(MainController controller) {
        this.controller = controller;
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));

        ingredientRow.setAlignment(Pos.CENTER);

        StackPane progressBar = new StackPane();
        Rectangle track = new Rectangle(288, 10);
        track.getStyleClass().add("progress-bar-track");
        progressFill.setFill(ShakeColorCalculator.buildShakeGradient(controller.getRecipe()));
        progressBar.getChildren().addAll(track, progressFill);

        root.getChildren().addAll(blenderEmoji, ingredientRow, progressBar, percentLabel);

        controller.currentStepProperty().addListener((obs, oldStep, newStep) -> {
            if (newStep == Step.BLENDING) {
                start();
            } else {
                stop();
            }
        });
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    private void start() {
        stop();
        buildIngredients();
        progressFill.setFill(ShakeColorCalculator.buildShakeGradient(controller.getRecipe()));

        RotateTransition spin = new RotateTransition(Duration.millis(500), blenderEmoji);
        spin.setByAngle(360);
        spin.setCycleCount(Animation.INDEFINITE);
        spin.play();
        runningAnimations.add(spin);

        int i = 0;
        for (var node : ingredientRow.getChildren()) {
            TranslateTransition bounce = new TranslateTransition(Duration.millis(800), node);
            bounce.setToY(-25);
            bounce.setCycleCount(Animation.INDEFINITE);
            bounce.setAutoReverse(true);
            bounce.setDelay(Duration.millis(i * 120));
            bounce.play();
            runningAnimations.add(bounce);
            i++;
        }

        progressFill.setWidth(0);
        percentLabel.setText("0%");
        progressTimeline = new Timeline();
        for (int step = 0; step <= 50; step++) {
            int pct = step * 2;
            progressTimeline.getKeyFrames().add(
                new KeyFrame(Duration.millis(step * 60), event -> {
                    progressFill.setWidth(288.0 * pct / 100.0);
                    percentLabel.setText(pct + "%");
                })
            );
        }
        progressTimeline.setOnFinished(event -> {
            Timeline pause = new Timeline(new KeyFrame(Duration.millis(400)));
            pause.setOnFinished(e -> controller.showResult());
            pause.play();
        });
        progressTimeline.play();
    }

    private void stop() {
        for (Animation animation : runningAnimations) {
            animation.stop();
        }
        runningAnimations.clear();
        if (progressTimeline != null) {
            progressTimeline.stop();
        }
    }

    private void buildIngredients() {
        ingredientRow.getChildren().clear();

        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            StackPane tile = buildTile(selection.getFruit().getEmoji(), selection.getFruit().getColor());
            ingredientRow.getChildren().add(tile);
        }

        if (controller.getRecipe().getMilk() != null) {
            StackPane milkTile = buildTile(controller.getRecipe().getMilk().getEmoji(), Color.web("#F8FAFC"));
            ingredientRow.getChildren().add(milkTile);
        }
    }

    private StackPane buildTile(String emoji, Color color) {
        EmojiLabel label = new EmojiLabel(emoji, 28);
        Rectangle bg = new Rectangle(54, 54);
        bg.setArcWidth(16);
        bg.setArcHeight(16);
        bg.setFill(color.deriveColor(0, 1, 1.1, 0.7));
        StackPane tile = new StackPane(bg, label);
        return tile;
    }
}
