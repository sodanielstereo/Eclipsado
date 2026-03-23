package com.example;

import com.example.view.ViewManager;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        ViewManager.setStage(stage);
        ViewManager.loadStartView();
        stage.setTitle("Sol Eclipsado");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}