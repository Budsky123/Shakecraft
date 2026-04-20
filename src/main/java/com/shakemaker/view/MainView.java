package com.shakemaker.view;

import com.shakemaker.animation.StageTransition;
import com.shakemaker.controller.MainController;
import com.shakemaker.controller.MainController.Step;
import com.shakemaker.view.components.StepProgressBar;
import java.util.EnumMap;
import java.util.Map;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class MainView {
    private final BorderPane root = new BorderPane();
    private final StackPane contentArea = new StackPane();
    private final StepProgressBar progressBar = new StepProgressBar();
    private final Map<Step, ViewNode> views = new EnumMap<>(Step.class);
    private ViewNode activeView;

    public MainView(MainController controller) {
        views.put(Step.FRUITS, new FruitSelectionView(controller));
        views.put(Step.MILK, new MilkSelectionView(controller));
        views.put(Step.ADDONS, new AddonSelectionView(controller));
        views.put(Step.BLENDING, new BlendingView(controller));
        views.put(Step.RESULT, new ResultView(controller));

        HBox progressBarContainer = new HBox(progressBar);
        root.setTop(progressBarContainer);
        root.setCenter(contentArea);

        progressBar.setStep(controller.getCurrentStep());
        showStep(null, controller.getCurrentStep());

        controller.currentStepProperty().addListener((obs, oldStep, newStep) -> {
            progressBar.setStep(newStep);
            showStep(oldStep, newStep);
        });
    }

    public Parent getRoot() {
        return root;
    }

    private void showStep(Step oldStep, Step newStep) {
        ViewNode incomingView = views.get(newStep);
        if (incomingView == null) {
            return;
        }
        if (activeView == incomingView) {
            return;
        }

        boolean forward = oldStep == null || newStep.ordinal() > oldStep.ordinal();
        if (activeView == null) {
            contentArea.getChildren().setAll(incomingView.getRoot());
        } else {
            StageTransition.transition(contentArea, activeView.getRoot(), incomingView.getRoot(), forward);
        }
        activeView = incomingView;
    }
}
