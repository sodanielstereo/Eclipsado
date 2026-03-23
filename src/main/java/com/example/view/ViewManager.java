package com.example.view;

import com.example.App;
import com.example.controller.GameController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ViewManager {

    private static Stage primaryStage;

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    public static void loadStartView() throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/start-view.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    public static void loadGameView(String secretWord) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/game-view.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());

        GameController controller = loader.getController();
        controller.initGame(secretWord);

        primaryStage.setScene(scene);
    }

    public static void showInstructionsModal() throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/example/eclipsado/instructions-view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 560, 430);
        scene.getStylesheets().add(App.class.getResource("/com/example/eclipsado/styles.css").toExternalForm());

        Stage modalStage = new Stage();
        modalStage.initOwner(primaryStage);
        modalStage.initModality(Modality.APPLICATION_MODAL);
        modalStage.setTitle("Instrucciones");
        modalStage.setResizable(false);
        modalStage.setScene(scene);
        modalStage.showAndWait();
    }
}