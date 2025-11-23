package com.example.ads;

import controller.AppController;
import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        AppController controller = AppController.getInstance();
        controller.setPrimaryStage(stage);
        controller.mostrarLogin();
    }

    public static void main(String[] args) {
        launch();
    }
}