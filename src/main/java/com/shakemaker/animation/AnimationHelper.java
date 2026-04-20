package com.shakemaker.animation;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.util.Duration;

public final class AnimationHelper {
    private AnimationHelper() {
    }

    public static ParallelTransition wiggle(Node node) {
        RotateTransition rotate = new RotateTransition(Duration.millis(500), node);
        rotate.setByAngle(10);
        rotate.setCycleCount(4);
        rotate.setAutoReverse(true);

        ScaleTransition scale = new ScaleTransition(Duration.millis(250), node);
        scale.setToX(1.15);
        scale.setToY(1.15);
        scale.setCycleCount(2);
        scale.setAutoReverse(true);

        return new ParallelTransition(rotate, scale);
    }

    public static TranslateTransition lift(Node node, double pixels) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(200), node);
        tt.setToY(-pixels);
        return tt;
    }

    public static TranslateTransition drop(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(200), node);
        tt.setToY(0);
        return tt;
    }

    public static FadeTransition fadeIn(Node node, double ms) {
        FadeTransition ft = new FadeTransition(Duration.millis(ms), node);
        ft.setFromValue(0);
        ft.setToValue(1);
        return ft;
    }

    public static FadeTransition fadeOut(Node node, double ms) {
        FadeTransition ft = new FadeTransition(Duration.millis(ms), node);
        ft.setFromValue(1);
        ft.setToValue(0);
        return ft;
    }

    public static ScaleTransition popIn(Node node) {
        ScaleTransition st = new ScaleTransition(Duration.millis(300), node);
        st.setFromX(0);
        st.setFromY(0);
        st.setToX(1);
        st.setToY(1);
        return st;
    }
}
