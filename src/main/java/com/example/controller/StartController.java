package com.example.controller;

import com.example.utils.FormatValidator;
import com.example.view.ViewManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

public class StartController {

    @FXML
    private PasswordField wordField;

    @FXML
    private Label messageLabel;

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