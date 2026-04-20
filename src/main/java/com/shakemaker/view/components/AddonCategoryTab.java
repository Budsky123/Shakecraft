package com.shakemaker.view.components;

import com.shakemaker.model.AddonCategory;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;

public class AddonCategoryTab extends ToggleButton {
    private final AddonCategory category;
    private final Label badgeLabel = new Label();
    private final StackPane badge = new StackPane();

    public AddonCategoryTab(AddonCategory category, String label, String emoji) {
        this.category = category;
        getStyleClass().add("category-tab");

        EmojiLabel emojiLabel = new EmojiLabel(emoji, 14);
        Label textLabel = new Label(label);
        HBox content = new HBox(6, emojiLabel, textLabel);
        content.setAlignment(Pos.CENTER_LEFT);

        Circle badgeCircle = new Circle(9);
        badge.getChildren().addAll(badgeCircle, badgeLabel);
        badge.getStyleClass().add("category-badge");
        badge.setVisible(false);
        badge.setManaged(false);

        HBox graphic = new HBox(8, content, badge);
        graphic.setAlignment(Pos.CENTER_LEFT);
        setGraphic(graphic);
    }

    public AddonCategory getCategory() {
        return category;
    }

    public void setBadgeCount(int count) {
        if (count > 0) {
            badgeLabel.setText(String.valueOf(count));
            badge.setVisible(true);
            badge.setManaged(true);
        } else {
            badge.setVisible(false);
            badge.setManaged(false);
        }
    }
}
