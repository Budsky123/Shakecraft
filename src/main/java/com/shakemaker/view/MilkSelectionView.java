package com.shakemaker.view;

import com.shakemaker.controller.MainController;
import com.shakemaker.data.MilkData;
import com.shakemaker.model.MilkOption;
import com.shakemaker.view.components.MilkCard;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class MilkSelectionView implements ViewNode {
    private final VBox root = new VBox(16);
    private final GridPane milkGrid = new GridPane();
    private final ToggleGroup amountGroup = new ToggleGroup();
    private final Map<String, MilkCard> cardById = new HashMap<>();
    private final Map<Integer, ToggleButton> amountButtons = new HashMap<>();

    private final Button backButton = new Button("Back");
    private final Button nextButton = new Button("Next: Add-ons");

    private final MainController controller;

    public MilkSelectionView(MainController controller) {
        this.controller = controller;
        root.setPadding(new Insets(24));

        VBox header = new VBox(4);
        Label title = new Label("Choose Your Milk");
        title.getStyleClass().add("view-title");
        Label subtitle = new Label("Pick a base and the amount.");
        subtitle.getStyleClass().add("view-subtitle");
        header.getChildren().addAll(title, subtitle);

        milkGrid.setHgap(16);
        milkGrid.setVgap(16);

        buildMilkCards();

        HBox amountRow = buildAmountRow();

        HBox controls = new HBox(12, backButton, nextButton);
        controls.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(controls, Priority.ALWAYS);

        backButton.getStyleClass().add("btn-muted");
        nextButton.getStyleClass().add("btn-primary");
        backButton.setOnAction(event -> controller.goToFruits());
        nextButton.setOnAction(event -> controller.goToAddons());

        root.getChildren().addAll(header, milkGrid, amountRow, controls);

        controller.getRecipe().milkProperty().addListener((obs, oldValue, newValue) -> {
            updateMilkSelection(newValue);
            updateNextButton();
        });
        controller.getRecipe().milkAmountMlProperty().addListener((obs, oldValue, newValue) ->
            updateAmountSelection(newValue.intValue())
        );

        updateMilkSelection(controller.getRecipe().getMilk());
        updateAmountSelection(controller.getRecipe().getMilkAmountMl());
        updateNextButton();
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    private void buildMilkCards() {
        List<MilkOption> milks = MilkData.getAll();
        int col = 0;
        int row = 0;
        for (MilkOption milk : milks) {
            MilkCard card = new MilkCard(milk, controller::setMilk);
            cardById.put(milk.getId(), card);
            milkGrid.add(card, col, row);
            col++;
            if (col >= 3) {
                col = 0;
                row++;
            }
        }
    }

    private HBox buildAmountRow() {
        HBox amountRow = new HBox(10);
        amountRow.setAlignment(Pos.CENTER);
        amountRow.getStyleClass().add("amount-row");

        int[] amounts = {100, 150, 200, 250, 300};
        for (int amount : amounts) {
            ToggleButton btn = new ToggleButton(amount + "ml");
            btn.getStyleClass().add("amount-button");
            btn.setToggleGroup(amountGroup);
            btn.setOnAction(event -> controller.setMilkAmountMl(amount));
            amountRow.getChildren().add(btn);
            amountButtons.put(amount, btn);
        }

        return amountRow;
    }

    private void updateMilkSelection(MilkOption selected) {
        for (MilkCard card : cardById.values()) {
            card.setSelected(selected != null && card.getMilk().getId().equals(selected.getId()));
        }
    }

    private void updateAmountSelection(int amount) {
        ToggleButton btn = amountButtons.get(amount);
        if (btn != null) {
            btn.setSelected(true);
        }
    }

    private void updateNextButton() {
        nextButton.setDisable(controller.getRecipe().getMilk() == null);
    }
}
