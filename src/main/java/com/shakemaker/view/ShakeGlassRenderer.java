package com.shakemaker.view;

import com.shakemaker.model.AddonSelection;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.model.ShakeRecipe;
import com.shakemaker.service.SeededRandom;
import com.shakemaker.service.ShakeColorCalculator;
import com.shakemaker.view.components.EmojiLabel;
import java.util.List;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class ShakeGlassRenderer extends Pane {
    private static final double GLASS_W = 224;
    private static final double GLASS_H = 340;
    private static final double FILL_H = GLASS_H * 0.82;

    private ShakeRecipe recipe;
    private Timeline fillTimeline;

    public ShakeGlassRenderer() {
        setPrefSize(GLASS_W, GLASS_H);
    }

    public void setRecipe(ShakeRecipe recipe) {
        this.recipe = recipe;
        render();
    }

    private void render() {
        getChildren().clear();
        if (recipe == null) {
            return;
        }

        Rectangle fill = new Rectangle(GLASS_W, 0);
        fill.setFill(ShakeColorCalculator.buildShakeGradient(recipe));
        fill.setClip(createGlassClip());

        Rectangle milkTint = new Rectangle(GLASS_W, FILL_H);
        milkTint.setFill(ShakeColorCalculator.getMilkTint(recipe.getMilk()));
        milkTint.setClip(createGlassClip());

        Rectangle depth = new Rectangle(GLASS_W, FILL_H);
        depth.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.color(0, 0, 0, 0.0)),
            new Stop(1, Color.color(0, 0, 0, 0.12))));
        depth.setClip(createGlassClip());

        getChildren().addAll(fill, milkTint, depth);

        addBubbles();
        addFloatingEmojis();
        addIce();
        addChia();

        Rectangle border = new Rectangle(GLASS_W, FILL_H);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.rgb(255, 255, 255, 0.8));
        border.setStrokeWidth(2);
        border.setClip(createGlassClip());
        getChildren().add(border);

        Ellipse rim = new Ellipse(GLASS_W / 2, 0, GLASS_W * 0.45, 10);
        rim.setFill(Color.rgb(255, 255, 255, 0.9));
        getChildren().add(rim);

        animateFill(fill);
    }

    private void animateFill(Rectangle fill) {
        if (fillTimeline != null) {
            fillTimeline.stop();
        }
        fillTimeline = new Timeline(
            new KeyFrame(Duration.ZERO, new KeyValue(fill.heightProperty(), 0)),
            new KeyFrame(Duration.millis(1200), new KeyValue(fill.heightProperty(), FILL_H * 0.94))
        );
        fillTimeline.play();
    }

    private Polygon createGlassClip() {
        return new Polygon(
            GLASS_W * 0.06, 0,
            GLASS_W * 0.94, 0,
            GLASS_W, GLASS_H * 0.82,
            0, GLASS_H * 0.82
        );
    }

    private void addBubbles() {
        SeededRandom rng = new SeededRandom(32);
        for (int i = 0; i < 10; i++) {
            Circle bubble = new Circle(3 + rng.next() * 6);
            bubble.setFill(Color.rgb(255, 255, 255, 0.5));
            bubble.setCenterX(GLASS_W * (0.15 + rng.next() * 0.7));
            bubble.setCenterY(GLASS_H * (0.15 + rng.next() * 0.55));
            getChildren().add(bubble);
        }
    }

    private void addFloatingEmojis() {
        List<FruitSelection> fruits = recipe.getFruits();
        int count = Math.min(4, fruits.size());
        for (int i = 0; i < count; i++) {
            EmojiLabel emoji = new EmojiLabel(fruits.get(i).getFruit().getEmoji(), 18);
            emoji.setLayoutX(30 + i * 40);
            emoji.setLayoutY(80 + i * 25);
            getChildren().add(emoji);
        }
    }

    private void addIce() {
        double iceAmount = getAddonAmount("crushed_ice") + getAddonAmount("ice_cubes");
        if (iceAmount <= 0) {
            return;
        }
        SeededRandom rng = new SeededRandom(42);
        int iceCount = Math.min((int) (iceAmount * 1.5), 8);
        for (int i = 0; i < iceCount; i++) {
            Rectangle ice = new Rectangle(10 + rng.next() * 16, 8 + rng.next() * 12);
            ice.setFill(Color.rgb(220, 240, 255, 0.6));
            ice.setArcWidth(6);
            ice.setArcHeight(6);
            ice.setRotate(-20 + rng.next() * 40);
            ice.setLayoutX(GLASS_W * (0.1 + rng.next() * 0.8));
            ice.setLayoutY(GLASS_H * (0.2 + rng.next() * 0.5));
            getChildren().add(ice);
        }
    }

    private void addChia() {
        double chia = getAddonAmount("chia_seeds");
        if (chia <= 0) {
            return;
        }
        SeededRandom rng = new SeededRandom(73);
        int dots = Math.min(40, (int) (chia * 8));
        for (int i = 0; i < dots; i++) {
            Circle dot = new Circle(1.5);
            dot.setFill(Color.rgb(50, 50, 50, 0.5));
            dot.setCenterX(GLASS_W * (0.1 + rng.next() * 0.8));
            dot.setCenterY(GLASS_H * (0.2 + rng.next() * 0.55));
            getChildren().add(dot);
        }
    }

    private double getAddonAmount(String id) {
        for (AddonSelection selection : recipe.getAddons()) {
            if (selection.getAddon().getId().equals(id)) {
                return selection.getAmount();
            }
        }
        return 0;
    }
}
