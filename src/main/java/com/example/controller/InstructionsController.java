package com.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * Controller for the instructions modal window.
 * It only handles the closing action of the dialog.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class InstructionsController {

    @FXML
    private Button closeButton;

    /**
     * Closes the instructions modal window.
     */
    @FXML
    public void onCloseClick() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}