package com.shakemaker.view.components;

import com.shakemaker.model.MilkOption;
import java.util.function.Consumer;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class MilkCard extends StackPane {
    private final MilkOption milk;
    private final StackPane checkBadge = new StackPane();

    public MilkCard(MilkOption milk, Consumer<MilkOption> onSelect) {
        this.milk = milk;
        getStyleClass().add("milk-card");
        setPadding(new Insets(20));

        EmojiLabel emoji = new EmojiLabel(milk.getEmoji(), 36);
        Label name = new Label(milk.getName());
        name.getStyleClass().add("milk-name");

        Label stats = new Label(String.format(
            "%.0f kcal | %.1fg fat | %.1fg protein | %.1fg sugar",
            milk.getCaloriesPer100ml(),
            milk.getFatPer100ml(),
            milk.getProteinPer100ml(),
            milk.getSugarPer100ml()
        ));
        stats.getStyleClass().add("milk-stats");

        VBox content = new VBox(8, emoji, name, stats);
        content.setAlignment(Pos.CENTER_LEFT);
        getChildren().add(content);

        Circle badgeCircle = new Circle(10);
        Label check = new Label("\u2713");
        check.getStyleClass().add("milk-check");
        checkBadge.getChildren().addAll(badgeCircle, check);
        checkBadge.getStyleClass().add("milk-check-badge");
        checkBadge.setVisible(false);
        checkBadge.setManaged(false);
        StackPane.setAlignment(checkBadge, Pos.TOP_RIGHT);
        StackPane.setMargin(checkBadge, new Insets(4));
        getChildren().add(checkBadge);

        setOnMouseClicked(event -> onSelect.accept(milk));

        setOnMouseEntered(event -> setHoverState(true));
        setOnMouseExited(event -> setHoverState(false));
    }

    public MilkOption getMilk() {
        return milk;
    }

    public void setSelected(boolean selected) {
        if (selected) {
            if (!getStyleClass().contains("selected")) {
                getStyleClass().add("selected");
            }
            showCheck();
        } else {
            getStyleClass().remove("selected");
            hideCheck();
        }
    }

    private void setHoverState(boolean hover) {
        double target = hover ? 1.04 : 1.0;
        double y = hover ? -4 : 0;
        setScaleX(target);
        setScaleY(target);
        setTranslateY(y);
    }

    private void showCheck() {
        checkBadge.setVisible(true);
        checkBadge.setManaged(true);
        checkBadge.setOpacity(0);
        checkBadge.setScaleX(0.7);
        checkBadge.setScaleY(0.7);

        FadeTransition fade = new FadeTransition(Duration.millis(140), checkBadge);
        fade.setToValue(1);
        ScaleTransition scale = new ScaleTransition(Duration.millis(140), checkBadge);
        scale.setToX(1);
        scale.setToY(1);
        fade.play();
        scale.play();
    }

    private void hideCheck() {
        checkBadge.setVisible(false);
        checkBadge.setManaged(false);
    }
}
