package com.shakemaker.view;

import com.shakemaker.controller.MainController;
import com.shakemaker.data.AddonData;
import com.shakemaker.model.Addon;
import com.shakemaker.model.AddonCategory;
import com.shakemaker.model.AddonSelection;
import com.shakemaker.view.components.AddonCategoryTab;
import com.shakemaker.view.components.AddonRow;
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

public class AddonSelectionView implements ViewNode {
    private final VBox root = new VBox(16);
    private final FlowPane categoryTabs = new FlowPane(8, 8);
    private final GridPane addonGrid = new GridPane();
    private final FlowPane summaryChips = new FlowPane(8, 8);
    private final ToggleGroup categoryGroup = new ToggleGroup();
    private final Button backButton = new Button("Back");
    private final Button blendButton = new Button("Blend It!");

    private final Map<String, AddonRow> rowById = new HashMap<>();
    private final Map<AddonCategory, AddonCategoryTab> tabByCategory =
        new EnumMap<>(AddonCategory.class);
    private final Map<AddonSelection, ChangeListener<Number>> amountListeners = new HashMap<>();
    private AddonCategory activeCategory = AddonCategory.SWEETENER;

    private final MainController controller;

    public AddonSelectionView(MainController controller) {
        this.controller = controller;
        root.setPadding(new Insets(24));

        VBox header = new VBox(4);
        Label title = new Label("Add Extras");
        title.getStyleClass().add("view-title");
        Label subtitle = new Label("Sweeteners, ice, toppings, and boosters.");
        subtitle.getStyleClass().add("view-subtitle");
        header.getChildren().addAll(title, subtitle);

        buildCategoryTabs();
        addonGrid.setHgap(16);
        addonGrid.setVgap(16);

        HBox controls = new HBox(12, backButton, blendButton);
        controls.setAlignment(Pos.CENTER_RIGHT);

        backButton.getStyleClass().add("btn-muted");
        blendButton.getStyleClass().add("btn-gradient");
        backButton.setOnAction(event -> controller.goToMilk());
        blendButton.setOnAction(event -> controller.startBlending());

        HBox.setHgrow(summaryChips, Priority.ALWAYS);

        root.getChildren().addAll(header, categoryTabs, addonGrid, summaryChips, controls);

        controller.getRecipe().getAddons().addListener(
            (ListChangeListener<AddonSelection>) change -> {
                syncAmountListeners();
                refreshState();
            }
        );

        rebuildGrid();
        syncAmountListeners();
        refreshState();
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    private void buildCategoryTabs() {
        categoryTabs.getStyleClass().add("category-tabs");
        for (AddonCategory category : AddonCategory.values()) {
            AddonCategoryTab tab = new AddonCategoryTab(category, category.getLabel(), category.getEmoji());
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

        AddonCategoryTab defaultTab = tabByCategory.get(activeCategory);
        if (defaultTab != null) {
            defaultTab.setSelected(true);
        }
    }

    private void rebuildGrid() {
        addonGrid.getChildren().clear();
        rowById.clear();

        List<Addon> addons = AddonData.getByCategory(activeCategory);
        int col = 0;
        int row = 0;
        for (Addon addon : addons) {
            String addonId = addon.getId();
            AddonRow addonRow = new AddonRow(addon, (selected, amount) -> {
                controller.setAddonAmount(selected, amount);
                AddonRow updated = rowById.get(addonId);
                if (updated != null) {
                    updated.setAmount(getAddonAmount(addonId));
                }
                refreshState();
            });
            rowById.put(addonId, addonRow);
            addonGrid.add(addonRow, col, row);
            col++;
            if (col >= 2) {
                col = 0;
                row++;
            }
        }

        updateRowAmounts();
    }

    private void refreshState() {
        syncAmountListeners();
        updateCategoryBadges();
        updateChips();
        updateRowAmounts();
    }

    private void updateCategoryBadges() {
        for (AddonCategory category : AddonCategory.values()) {
            int count = 0;
            for (AddonSelection selection : controller.getRecipe().getAddons()) {
                if (selection.getAddon().getCategory() == category) {
                    count++;
                }
            }
            AddonCategoryTab tab = tabByCategory.get(category);
            if (tab != null) {
                tab.setBadgeCount(count);
            }
        }
    }

    private void updateChips() {
        summaryChips.getChildren().clear();
        for (AddonSelection selection : controller.getRecipe().getAddons()) {
            Addon addon = selection.getAddon();
            String text = addon.getName() + " " + formatAmount(selection.getAmount()) + " " + addon.getUnit();
            Label chip = new Label(text);
            chip.getStyleClass().add("chip");
            summaryChips.getChildren().add(chip);
        }
    }

    private void updateRowAmounts() {
        for (AddonSelection selection : controller.getRecipe().getAddons()) {
            AddonRow row = rowById.get(selection.getAddon().getId());
            if (row != null) {
                row.setAmount(selection.getAmount());
            }
        }

        for (AddonRow row : rowById.values()) {
            if (!hasSelection(row.getAddon().getId())) {
                row.setAmount(0);
            }
        }
    }

    private boolean hasSelection(String id) {
        for (AddonSelection selection : controller.getRecipe().getAddons()) {
            if (selection.getAddon().getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private double getAddonAmount(String id) {
        for (AddonSelection selection : controller.getRecipe().getAddons()) {
            if (selection.getAddon().getId().equals(id)) {
                return selection.getAmount();
            }
        }
        return 0;
    }

    private String formatAmount(double amount) {
        if (Math.abs(amount - Math.round(amount)) < 0.0001) {
            return String.valueOf((int) Math.round(amount));
        }
        return String.format("%.1f", amount);
    }

    private void syncAmountListeners() {
        Set<AddonSelection> current = new HashSet<>(controller.getRecipe().getAddons());
        for (var entry : new HashMap<>(amountListeners).entrySet()) {
            if (!current.contains(entry.getKey())) {
                entry.getKey().amountProperty().removeListener(entry.getValue());
                amountListeners.remove(entry.getKey());
            }
        }

        for (AddonSelection selection : current) {
            if (!amountListeners.containsKey(selection)) {
                ChangeListener<Number> listener = (obs, oldVal, newVal) -> refreshState();
                selection.amountProperty().addListener(listener);
                amountListeners.put(selection, listener);
            }
        }
    }
}
