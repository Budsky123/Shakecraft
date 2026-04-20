package com.shakemaker.view.components;

import com.shakemaker.model.Addon;
import java.util.function.BiConsumer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AddonRow extends HBox {
    private final Addon addon;
    private final Label amountLabel = new Label();
    private double amount;

    public AddonRow(Addon addon, BiConsumer<Addon, Double> onAmountChange) {
        this.addon = addon;
        getStyleClass().add("addon-row");
        setPadding(new Insets(12));
        setSpacing(12);
        setAlignment(Pos.CENTER_LEFT);

        EmojiLabel emoji = new EmojiLabel(addon.getEmoji(), 28);

        Label name = new Label(addon.getName());
        name.getStyleClass().add("addon-name");
        Label meta = new Label(String.format("%.0f kcal / %s", addon.getCaloriesPerUnit(), addon.getUnit()));
        meta.getStyleClass().add("addon-meta");

        VBox info = new VBox(4, name, meta);
        HBox.setHgrow(info, Priority.ALWAYS);

        Button minus = new Button("-");
        Button plus = new Button("+");
        minus.getStyleClass().add("btn-muted");
        plus.getStyleClass().add("btn-primary");

        HBox controls = new HBox(6, minus, amountLabel, plus);
        controls.setAlignment(Pos.CENTER_RIGHT);

        minus.setOnAction(event -> {
            double next = getAmount() - addon.getStep();
            onAmountChange.accept(addon, next);
        });
        plus.setOnAction(event -> {
            double next = getAmount() + addon.getStep();
            onAmountChange.accept(addon, next);
        });

        amountLabel.getStyleClass().add("addon-amount");
        setAmount(0);

        getChildren().addAll(emoji, info, controls);
    }

    public Addon getAddon() {
        return addon;
    }

    public void setAmount(double amount) {
        this.amount = amount;
        if (amount <= 0) {
            amountLabel.setText("0");
            getStyleClass().remove("active");
        } else {
            amountLabel.setText(formatAmount(amount));
            if (!getStyleClass().contains("active")) {
                getStyleClass().add("active");
            }
        }
    }

    public double getAmount() {
        return amount;
    }

    private String formatAmount(double amount) {
        if (Math.abs(amount - Math.round(amount)) < 0.0001) {
            return String.valueOf((int) Math.round(amount));
        }
        return String.format("%.1f", amount);
    }
}
