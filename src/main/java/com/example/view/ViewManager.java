package com.example.view;

import com.example.App;
import com.example.controller.GameController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Handles scene navigation for the application.
 * This class centralizes transitions between the start view,
 * the game view and the instructions modal window.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class ViewManager {

    private static Stage primaryStage;

    /**
     * Stores the primary stage used by the application.
     *
     * @param stage main stage
     */
    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    /**
     * Loads the start view of the game.
     *
     * @throws Exception if the FXML file cannot be loaded
     */
    public static void loadStartView() throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/start-view.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    /**
     * Loads the main game view and initializes it with the secret word.
     *
     * @param secretWord secret word entered in the start screen
     * @throws Exception if the FXML file cannot be loaded
     */
    public static void loadGameView(String secretWord) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/game-view.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());

        GameController controller = loader.getController();
        controller.initGame(secretWord);

        primaryStage.setScene(scene);
    }

    /**
     * Opens the instructions window as a modal dialog.
     *
     * @throws Exception if the instructions view cannot be loaded
     */
    public static void showInstructionsModal() throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/instructions-view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 760, 620);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());

        Stage modalStage = new Stage();
        modalStage.initOwner(primaryStage);
        modalStage.initModality(Modality.APPLICATION_MODAL);
        modalStage.setTitle("Instrucciones");
        modalStage.setResizable(false);
        modalStage.getIcons().add(new Image(App.class.getResourceAsStream("/com/example/eclipsado/sol-icon.png")));
        modalStage.setScene(scene);
        modalStage.showAndWait();
    }
}