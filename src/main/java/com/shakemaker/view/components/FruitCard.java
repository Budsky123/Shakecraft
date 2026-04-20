package com.shakemaker.view.components;

import com.shakemaker.model.Fruit;
import java.util.function.Consumer;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.input.MouseButton;
import javafx.util.Duration;

public class FruitCard extends StackPane {
    private final Fruit fruit;
    private final Label quantityLabel = new Label();
    private final HBox buttonContainer = new HBox(6);
    private final VBox content;

    public FruitCard(Fruit fruit,
                     Consumer<Fruit> onAdd,
                     Consumer<Fruit> onRemove,
                     Consumer<Fruit> onHover,
                     Runnable onExit) {
        this.fruit = fruit;
        getStyleClass().add("fruit-card");
        setPadding(new Insets(12));
        setPickOnBounds(true);

        StackPane emojiContainer = new StackPane();
        emojiContainer.getStyleClass().add("emoji-container");
        EmojiLabel emojiLabel = new EmojiLabel(fruit.getEmoji(), 40);
        emojiContainer.getChildren().add(emojiLabel);

        Label nameLabel = new Label(fruit.getName());
        nameLabel.getStyleClass().add("fruit-name");

        content = new VBox(8, emojiContainer, nameLabel, buttonContainer);
        content.setAlignment(Pos.CENTER);
        getChildren().add(content);

        Button minus = new Button("-");
        Button plus = new Button("+");
        minus.getStyleClass().add("btn-muted");
        plus.getStyleClass().add("btn-primary");
        minus.setOnAction(event -> onRemove.accept(fruit));
        plus.setOnAction(event -> onAdd.accept(fruit));
        quantityLabel.getStyleClass().add("fruit-amount");
        quantityLabel.setText("0");
        buttonContainer.getChildren().addAll(minus, quantityLabel, plus);
        buttonContainer.getStyleClass().add("fruit-card-actions");
        buttonContainer.setOpacity(1);
        buttonContainer.setVisible(true);
        buttonContainer.setManaged(true);

        setOnMouseEntered(event -> {
            playHover(true);
            onHover.accept(fruit);
        });
        setOnMouseExited(event -> {
            playHover(false);
            onExit.run();
        });
        setOnMouseClicked(event -> {
            if (isButtonTarget(event.getTarget())) {
                return;
            }
            if (event.getButton() == MouseButton.PRIMARY) {
                onAdd.accept(fruit);
            } else if (event.getButton() == MouseButton.SECONDARY) {
                onRemove.accept(fruit);
            }
        });
    }

    public Fruit getFruit() {
        return fruit;
    }

    public void setQuantity(int quantity) {
        quantityLabel.setText(String.valueOf(Math.max(0, quantity)));
    }

    private boolean isButtonTarget(Object target) {
        if (!(target instanceof Node)) {
            return false;
        }
        Node node = (Node) target;
        while (node != null) {
            if (node instanceof Button) {
                return true;
            }
            node = node.getParent();
        }
        return false;
    }

    private void playHover(boolean entering) {
        double targetY = entering ? -12 : 0;
        double targetScale = entering ? 1.05 : 1.0;
        TranslateTransition lift = new TranslateTransition(Duration.millis(180), content);
        lift.setToY(targetY);
        lift.play();

        ScaleTransition scale = new ScaleTransition(Duration.millis(180), content);
        scale.setToX(targetScale);
        scale.setToY(targetScale);
        scale.play();
    }
}
