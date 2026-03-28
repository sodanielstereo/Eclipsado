package com.example;

import com.example.view.ViewManager;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * Main entry point of the "Sol Eclipsado" application.
 * This class starts the JavaFX runtime, configures the main stage,
 * loads the application icon and opens the initial view.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class App extends Application {

    /**
     * Starts the JavaFX application and loads the initial scene.
     *
     * @param stage primary application stage
     * @throws Exception if the initial view cannot be loaded
     */
    @Override
    public void start(Stage stage) throws Exception {
        ViewManager.setStage(stage);

        Image appIcon = new Image(App.class.getResourceAsStream("/com/example/eclipsado/sol-icon.png"));
        stage.getIcons().add(appIcon);

        ViewManager.loadStartView();
        stage.setTitle("Sol Eclipsado");
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch();
    }
}