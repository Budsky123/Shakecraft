package com.shakemaker.animation;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public final class StageTransition {
    private StageTransition() {
    }

    public static void transition(StackPane container, Node outgoing, Node incoming, boolean forward) {
        double direction = forward ? 1 : -1;
        incoming.setTranslateX(30 * direction);
        incoming.setOpacity(0);
        container.getChildren().add(incoming);

        TranslateTransition outSlide = new TranslateTransition(Duration.millis(250), outgoing);
        outSlide.setToX(-30 * direction);
        FadeTransition outFade = new FadeTransition(Duration.millis(250), outgoing);
        outFade.setToValue(0);
        ParallelTransition outAnim = new ParallelTransition(outSlide, outFade);

        TranslateTransition inSlide = new TranslateTransition(Duration.millis(250), incoming);
        inSlide.setToX(0);
        FadeTransition inFade = new FadeTransition(Duration.millis(250), incoming);
        inFade.setToValue(1);
        ParallelTransition inAnim = new ParallelTransition(inSlide, inFade);

        outAnim.setOnFinished(e -> container.getChildren().remove(outgoing));
        new SequentialTransition(outAnim, inAnim).play();
    }
}
