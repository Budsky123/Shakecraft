package com.shakemaker.view.components;

import com.shakemaker.controller.MainController.Step;
import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class StepProgressBar extends HBox {
    private final List<StepIndicator> indicators = new ArrayList<>();

    public StepProgressBar() {
        setSpacing(12);
        setPadding(new Insets(16, 24, 16, 24));

        addIndicator(Step.FRUITS, "Fruits");
        addIndicator(Step.MILK, "Milk");
        addIndicator(Step.ADDONS, "Add-ons");
    }

    public void setStep(Step step) {
        boolean show = step == Step.FRUITS || step == Step.MILK || step == Step.ADDONS;
        setVisible(show);
        setManaged(show);

        for (StepIndicator indicator : indicators) {
            indicator.setActive(indicator.step == step);
        }
    }

    private void addIndicator(Step step, String label) {
        StepIndicator indicator = new StepIndicator(step, label);
        indicators.add(indicator);
        getChildren().add(indicator);
    }

    private static final class StepIndicator extends HBox {
        private final Step step;
        private final Label label;

        private StepIndicator(Step step, String text) {
            this.step = step;
            this.label = new Label(text);
            getChildren().add(label);
            getStyleClass().add("step-indicator");
        }

        private void setActive(boolean active) {
            if (active) {
                if (!getStyleClass().contains("active")) {
                    getStyleClass().add("active");
                }
            } else {
                getStyleClass().remove("active");
            }
        }
    }
}
