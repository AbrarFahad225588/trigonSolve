package com.example.trigonsolver;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        InputView inputView = new InputView();
        inputView.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
