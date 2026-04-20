package com.shakemaker;

import javafx.application.Application;
import javafx.scene.Scene;
import com.shakemaker.controller.MainController;
import com.shakemaker.view.MainView;
import javafx.stage.Stage;

public class ShakeMakerApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        MainController controller = new MainController();
        MainView mainView = new MainView(controller);
        Scene scene = new Scene(mainView.getRoot(), 1200, 800);
        scene.getStylesheets().add(
            getClass().getResource("/styles/shake-maker.css").toExternalForm()
        );
        primaryStage.setTitle("Tropical Shake Maker");
        primaryStage.setMinWidth(1024);
        primaryStage.setMinHeight(768);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
