package com.example.controller;

import com.example.utils.FormatValidator;
import com.example.view.ViewManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

/**
 * Controller for the start screen.
 * It validates the secret word entered by the user and
 * opens the game view when the input is valid.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class StartController {

    @FXML
    private PasswordField wordField;

    @FXML
    private Label messageLabel;

    /**
     * Validates the entered secret word and starts the game if valid.
     * This method is triggered both by the start button and the Enter key.
     */
    @FXML
    public void onStartClick() {
        String word = wordField.getText();

        if (!FormatValidator.isValidSecretWord(word)) {
            messageLabel.setText("La palabra debe tener entre 6 y 12 letras, sin espacios y usando solo letras del alfabeto espanol.");
            return;
        }

        try {
            ViewManager.loadGameView(word.toLowerCase());
        } catch (Exception e) {
            messageLabel.setText("No se pudo iniciar el juego.");
            e.printStackTrace();
        }
    }

    /**
     * Opens the instructions modal window.
     */
    @FXML
    public void onInstructionsClick() {
        try {
            ViewManager.showInstructionsModal();
        } catch (Exception e) {
            messageLabel.setText("No se pudieron abrir las instrucciones.");
            e.printStackTrace();
        }
    }
}