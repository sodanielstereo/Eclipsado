package com.example.controller;

import com.example.model.GameModel;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;

public class GameController {

    private GameModel model;
    private TextField[] letterFields;

    @FXML
    private HBox lettersBox;

    @FXML
    private Label helpLabel;

    @FXML
    private Label errorLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Button helpButton;

    @FXML
    private ProgressBar sunProgressBar;

    @FXML
    private Rectangle eclipseMask;

    public void initGame(String secretWord) {
        model = new GameModel(secretWord);
        letterFields = new TextField[model.getWordLength()];
        createLetterFields();
        updateView();
    }

    private void createLetterFields() {
        lettersBox.getChildren().clear();

        for (int i = 0; i < model.getWordLength(); i++) {
            TextField field = new TextField();
            field.getStyleClass().add("letter-field");
            field.setPrefWidth(50);
            field.setPrefHeight(55);

            final int index = i;

            field.textProperty().addListener((obs, oldValue, newValue) -> {
                if (newValue == null) {
                    return;
                }

                if (newValue.length() > 1) {
                    field.setText(newValue.substring(0, 1));
                    return;
                }

                if (!newValue.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]?")) {
                    field.setText("");
                    return;
                }

                if (!newValue.isEmpty()) {
                    handleLetterInput(index, field);
                }
            });

            letterFields[i] = field;
            lettersBox.getChildren().add(field);
        }
    }

    private void handleLetterInput(int index, TextField field) {
        if (model.isGameOver() || model.isRevealed(index)) {
            return;
        }

        boolean correct = model.tryLetter(index, field.getText());

        if (correct) {
            field.setText(String.valueOf(model.getLetterAt(index)));
            field.setDisable(true);
            statusLabel.setText("Letra correcta.");
        } else {
            field.clear();
            statusLabel.setText("Letra incorrecta.");
        }

        updateView();
        updateGameState();
    }

    @FXML
    public void onHelpClick() {
        int revealedIndex = model.useHelp();

        if (revealedIndex == -1) {
            statusLabel.setText("No puedes usar más ayudas.");
            updateView();
            return;
        }

        letterFields[revealedIndex].setText(String.valueOf(model.getLetterAt(revealedIndex)));
        letterFields[revealedIndex].setDisable(true);

        statusLabel.setText("Se reveló una letra.");
        updateView();
        updateGameState();
    }

    private void updateView() {
        helpLabel.setText("Ayudas restantes: " + model.getRemainingHelps());
        errorLabel.setText("Errores: " + model.getErrors() + " / " + GameModel.MAX_ERRORS);
        sunProgressBar.setProgress(model.getSunProgress());

        double eclipseWidth = 160 * (model.getErrors() / 5.0);
        eclipseMask.setWidth(eclipseWidth);

        helpButton.setDisable(model.getRemainingHelps() == 0 || model.isGameOver());
    }

    private void updateGameState() {
        if (model.isGameWon()) {
            statusLabel.setText("¡Ganaste! Descubriste la palabra.");
            disableAllFields();
            helpButton.setDisable(true);
        } else if (model.isGameLost()) {
            statusLabel.setText("Perdiste. La palabra era: " + model.getSecretWord());
            revealAllFields();
            disableAllFields();
            helpButton.setDisable(true);
        }
    }

    private void disableAllFields() {
        for (TextField field : letterFields) {
            field.setDisable(true);
        }
    }

    private void revealAllFields() {
        for (int i = 0; i < letterFields.length; i++) {
            letterFields[i].setText(String.valueOf(model.getLetterAt(i)));
        }
    }
}