package com.shakemaker.view;

import com.shakemaker.controller.MainController;
import com.shakemaker.data.FruitData;
import com.shakemaker.model.Fruit;
import com.shakemaker.model.FruitCategory;
import com.shakemaker.model.FruitSelection;
import com.shakemaker.view.components.CategoryTab;
import com.shakemaker.view.components.FruitCard;
import com.shakemaker.view.components.NutrientInfoPanel;
import java.util.HashSet;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javafx.collections.ListChangeListener;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class FruitSelectionView implements ViewNode {
    private final VBox root = new VBox(16);
    private final FlowPane categoryTabs = new FlowPane(8, 8);
    private final GridPane fruitGrid = new GridPane();
    private final NutrientInfoPanel nutrientPanel = new NutrientInfoPanel();
    private final FlowPane chipPane = new FlowPane(8, 8);
    private final Button nextButton = new Button("Next: Choose Milk");
    private final ToggleGroup categoryGroup = new ToggleGroup();

    private final Map<FruitCategory, CategoryTab> tabByCategory =
        new EnumMap<>(FruitCategory.class);
    private final Map<String, FruitCard> cardById = new HashMap<>();
    private final Map<FruitSelection, ChangeListener<Number>> quantityListeners = new HashMap<>();

    private FruitCategory activeCategory = FruitCategory.TROPICAL;
    private final MainController controller;

    public FruitSelectionView(MainController controller) {
        this.controller = controller;

        root.setPadding(new Insets(24));
        root.getStyleClass().add("fruit-selection");

        VBox header = new VBox(4);
        Label title = new Label("Pick Your Fruits");
        title.getStyleClass().add("view-title");
        Label subtitle = new Label("Choose up to 5 of each fruit.");
        subtitle.getStyleClass().add("view-subtitle");
        header.getChildren().addAll(title, subtitle);

        buildCategoryTabs();

        fruitGrid.setHgap(16);
        fruitGrid.setVgap(16);

        HBox mainContent = new HBox(24, fruitGrid, nutrientPanel);
        HBox.setHgrow(fruitGrid, Priority.ALWAYS);
        nutrientPanel.setPrefWidth(272);

        HBox bottomBar = new HBox(16, chipPane, nextButton);
        bottomBar.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(chipPane, Priority.ALWAYS);
        bottomBar.getStyleClass().add("bottom-bar");

        nextButton.getStyleClass().add("btn-primary");
        nextButton.setOnAction(event -> controller.goToMilk());

        root.getChildren().addAll(header, categoryTabs, mainContent, bottomBar);

        controller.getRecipe().getFruits().addListener(
            (ListChangeListener<FruitSelection>) change -> {
                syncQuantityListeners();
                refreshState();
            }
        );

        rebuildGrid();
        syncQuantityListeners();
        refreshState();
        nutrientPanel.showEmpty();
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    private void buildCategoryTabs() {
        categoryTabs.getStyleClass().add("category-tabs");
        for (FruitCategory category : FruitCategory.values()) {
            CategoryTab tab = new CategoryTab(category, category.getLabel(), category.getEmoji());
            tab.setToggleGroup(categoryGroup);
            tab.setOnAction(event -> {
                if (tab.isSelected()) {
                    activeCategory = category;
                    rebuildGrid();
                }
            });
            categoryTabs.getChildren().add(tab);
            tabByCategory.put(category, tab);
        }

        CategoryTab defaultTab = tabByCategory.get(activeCategory);
        if (defaultTab != null) {
            defaultTab.setSelected(true);
        }
    }

    private void rebuildGrid() {
        fruitGrid.getChildren().clear();
        cardById.clear();

        List<Fruit> fruits = FruitData.getByCategory(activeCategory);
        int col = 0;
        int row = 0;
        for (Fruit fruit : fruits) {
            String fruitId = fruit.getId();
            FruitCard card = new FruitCard(
                fruit,
                selected -> {
                    controller.addFruit(selected);
                    refreshState();
                    FruitCard updated = cardById.get(fruitId);
                    if (updated != null) {
                        updated.setQuantity(getFruitQuantity(fruitId));
                    }
                },
                selected -> {
                    controller.removeFruit(selected);
                    refreshState();
                    FruitCard updated = cardById.get(fruitId);
                    if (updated != null) {
                        updated.setQuantity(getFruitQuantity(fruitId));
                    }
                },
                nutrientPanel::showFruit,
                nutrientPanel::showEmpty
            );
            cardById.put(fruit.getId(), card);
            fruitGrid.add(card, col, row);
            col++;
            if (col >= 5) {
                col = 0;
                row++;
            }
        }

        updateCardQuantities();
    }

    private void refreshState() {
        syncQuantityListeners();
        updateCategoryBadges();
        updateChips();
        updateNextButton();
        updateCardQuantities();
    }

    private void updateCategoryBadges() {
        for (FruitCategory category : FruitCategory.values()) {
            int count = 0;
            for (FruitSelection selection : controller.getRecipe().getFruits()) {
                if (selection.getFruit().getCategory() == category) {
                    count += selection.getQuantity();
                }
            }
            CategoryTab tab = tabByCategory.get(category);
            if (tab != null) {
                tab.setBadgeCount(count);
            }
        }
    }

    private void updateChips() {
        chipPane.getChildren().clear();
        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            Label chip = new Label(selection.getFruit().getName() + " x" + selection.getQuantity());
            chip.getStyleClass().add("chip");
            chipPane.getChildren().add(chip);
        }
    }

    private void updateNextButton() {
        nextButton.setDisable(controller.getRecipe().getFruits().isEmpty());
    }

    private void updateCardQuantities() {
        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            FruitCard card = cardById.get(selection.getFruit().getId());
            if (card != null) {
                card.setQuantity(selection.getQuantity());
            }
        }

        for (FruitCard card : cardById.values()) {
            if (!hasSelection(card.getFruit().getId())) {
                card.setQuantity(0);
            }
        }
    }

    private boolean hasSelection(String fruitId) {
        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            if (selection.getFruit().getId().equals(fruitId)) {
                return true;
            }
        }
        return false;
    }

    private int getFruitQuantity(String fruitId) {
        for (FruitSelection selection : controller.getRecipe().getFruits()) {
            if (selection.getFruit().getId().equals(fruitId)) {
                return selection.getQuantity();
            }
        }
        return 0;
    }

    private void syncQuantityListeners() {
        Set<FruitSelection> current = new HashSet<>(controller.getRecipe().getFruits());
        for (var entry : new HashMap<>(quantityListeners).entrySet()) {
            if (!current.contains(entry.getKey())) {
                entry.getKey().quantityProperty().removeListener(entry.getValue());
                quantityListeners.remove(entry.getKey());
            }
        }

        for (FruitSelection selection : current) {
            if (!quantityListeners.containsKey(selection)) {
                ChangeListener<Number> listener = (obs, oldVal, newVal) -> refreshState();
                selection.quantityProperty().addListener(listener);
                quantityListeners.put(selection, listener);
            }
        }
    }
}
