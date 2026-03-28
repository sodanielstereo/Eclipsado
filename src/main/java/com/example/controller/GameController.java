package com.example.controller;

import com.example.model.GameModel;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * Controller for the main game screen.
 * It connects the user interface with the model,
 * processes letter input, updates the eclipse view,
 * manages help usage and handles win/lose states.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class GameController {

    private static final double SUN_CENTER_X = 90.0;
    private static final double SUN_CENTER_Y = 90.0;
    private static final double SUN_RADIUS = 80.0;

    private GameModel model;
    private TextField[] letterFields;
    private final FieldNavigator fieldNavigator = new FieldNavigator();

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
    private Pane sunPane;

    @FXML
    private Circle sunCircle;

    @FXML
    private Circle eclipseShadow;

    /**
     * Initializes the game screen with the given secret word.
     *
     * @param secretWord secret word used in the current match
     */
    public void initGame(String secretWord) {
        model = new GameModel(secretWord);
        letterFields = new TextField[model.getWordLength()];

        configureSunEclipse();
        createLetterFields();
        updateView();

        Platform.runLater(fieldNavigator::focusFirstAvailableField);
    }

    /**
     * Configures the eclipse geometry and clipping area of the sun.
     */
    private void configureSunEclipse() {
        Circle clip = new Circle(SUN_CENTER_X, SUN_CENTER_Y, SUN_RADIUS);
        sunPane.setClip(clip);

        sunCircle.setCenterX(SUN_CENTER_X);
        sunCircle.setCenterY(SUN_CENTER_Y);
        sunCircle.setRadius(SUN_RADIUS);

        eclipseShadow.setCenterY(SUN_CENTER_Y);
        eclipseShadow.setRadius(SUN_RADIUS);
        eclipseShadow.setCenterX(getShadowCenterX(0));
    }

    /**
     * Dynamically creates one text field per letter in the secret word.
     * Each field is restricted to a single valid Spanish letter.
     */
    private void createLetterFields() {
        lettersBox.getChildren().clear();

        // Creates one field for each letter of the secret word.
        for (int i = 0; i < model.getWordLength(); i++) {
            TextField field = new TextField();
            field.getStyleClass().add("letter-field");
            field.setPrefWidth(50);
            field.setPrefHeight(55);
            field.setTextFormatter(createSingleLetterFormatter());

            final int index = i;

            field.focusedProperty().addListener((obs, oldValue, focused) -> {
                if (focused) {
                    addStyleClass(field, "active-letter-field");
                } else {
                    removeStyleClass(field, "active-letter-field");
                }
            });

            field.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.BACK_SPACE && field.getText().isEmpty()) {
                    fieldNavigator.focusPreviousEditableField(index);
                }
            });

            field.textProperty().addListener((obs, oldValue, newValue) -> {
                if (newValue == null || newValue.isEmpty()) {
                    return;
                }

                handleLetterInput(index, field);
            });

            letterFields[i] = field;
            lettersBox.getChildren().add(field);
        }
    }

    /**
     * Restricts each field to a single valid Spanish letter.
     *
     * @return configured text formatter
     */
    private TextFormatter<String> createSingleLetterFormatter() {
        return new TextFormatter<>(change -> {
            String newText = change.getControlNewText();

            if (newText.length() > 1) {
                return null;
            }

            if (!newText.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]?")) {
                return null;
            }

            return change;
        });
    }

    /**
     * Processes the letter entered in a specific field.
     * Correct letters disable the field and move focus forward.
     * Incorrect letters clear the field and briefly highlight it in red.
     *
     * @param index target position in the word
     * @param field field associated with that position
     */
    private void handleLetterInput(int index, TextField field) {
        if (model.isGameOver() || model.isRevealed(index)) {
            return;
        }

        boolean correct = model.tryLetter(index, field.getText());

        if (correct) {
            field.setText(String.valueOf(model.getLetterAt(index)));
            field.setDisable(true);
            removeStateClasses(field);
            addStyleClass(field, "correct-letter-field");
            statusLabel.setText("Letra correcta.");
            updateView();
            updateGameState();

            if (!model.isGameOver()) {
                Platform.runLater(() -> fieldNavigator.focusNextEditableField(index));
            }
        } else {
            field.clear();
            removeStateClasses(field);
            addStyleClass(field, "wrong-letter-field");
            statusLabel.setText("Letra incorrecta.");
            updateView();
            updateGameState();

            PauseTransition pause = new PauseTransition(Duration.millis(320));
            pause.setOnFinished(e -> {
                removeStyleClass(field, "wrong-letter-field");
                if (!model.isGameOver()) {
                    field.requestFocus();
                }
            });
            pause.play();
        }
    }

    /**
     * Handles help button usage.
     * A remaining unrevealed letter is automatically shown.
     */
    @FXML
    public void onHelpClick() {
        int revealedIndex = model.useHelp();

        if (revealedIndex == -1) {
            statusLabel.setText("No puedes usar mas ayudas.");
            updateView();
            return;
        }

        TextField field = letterFields[revealedIndex];
        field.setText(String.valueOf(model.getLetterAt(revealedIndex)));
        field.setDisable(true);
        removeStateClasses(field);
        addStyleClass(field, "correct-letter-field");

        statusLabel.setText("Se revelo una letra.");
        updateView();
        updateGameState();

        if (!model.isGameOver()) {
            Platform.runLater(() -> fieldNavigator.focusNextEditableField(revealedIndex));
        }
    }

    /**
     * Updates the visual information shown in the game screen.
     */
    private void updateView() {
        helpLabel.setText("Ayudas restantes: " + model.getRemainingHelps());
        errorLabel.setText("Errores: " + model.getErrors() + " / " + GameModel.MAX_ERRORS);
        eclipseShadow.setCenterX(getShadowCenterX(model.getErrors()));
        helpButton.setDisable(model.getRemainingHelps() == 0 || model.isGameOver());
    }

    /**
     * Updates the interface when the player wins or loses.
     */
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

    /**
     * Disables all letter fields.
     */
    private void disableAllFields() {
        for (TextField field : letterFields) {
            field.setDisable(true);
        }
    }

    /**
     * Reveals the full secret word on screen.
     */
    private void revealAllFields() {
        // Reveals every letter after the player loses.
        for (int i = 0; i < letterFields.length; i++) {
            letterFields[i].setText(String.valueOf(model.getLetterAt(i)));
            removeStateClasses(letterFields[i]);
            addStyleClass(letterFields[i], "correct-letter-field");
        }
    }

    /**
     * Removes temporary visual state classes from a field.
     *
     * @param field target field
     */
    private void removeStateClasses(TextField field) {
        removeStyleClass(field, "correct-letter-field");
        removeStyleClass(field, "wrong-letter-field");
    }

    /**
     * Adds a CSS style class if it is not already present.
     *
     * @param field target field
     * @param styleClass style class to add
     */
    private void addStyleClass(TextField field, String styleClass) {
        if (!field.getStyleClass().contains(styleClass)) {
            field.getStyleClass().add(styleClass);
        }
    }

    /**
     * Removes a CSS style class from a field.
     *
     * @param field target field
     * @param styleClass style class to remove
     */
    private void removeStyleClass(TextField field, String styleClass) {
        field.getStyleClass().remove(styleClass);
    }

    /**
     * Computes the horizontal position of the eclipse shadow
     * so that each error covers approximately 20 percent of the sun.
     *
     * @param errors number of accumulated errors
     * @return horizontal center of the eclipse shadow
     */
    private double getShadowCenterX(int errors) {
        if (errors <= 0) {
            return SUN_CENTER_X + (2 * SUN_RADIUS) + 10;
        }

        if (errors >= GameModel.MAX_ERRORS) {
            return SUN_CENTER_X;
        }

        double fractionCovered = (double) errors / GameModel.MAX_ERRORS;
        double centerDistance = findDistanceForCoveredFraction(fractionCovered);

        return SUN_CENTER_X + centerDistance;
    }

    /**
     * Uses binary search to approximate the center distance between circles
     * that produces the desired covered area fraction.
     *
     * @param fractionCovered desired eclipse fraction
     * @return distance between circle centers
     */
    private double findDistanceForCoveredFraction(double fractionCovered) {
        double low = 0.0;
        double high = 2 * SUN_RADIUS;

        // Binary search progressively refines the center distance.
        for (int i = 0; i < 80; i++) {
            double mid = (low + high) / 2.0;
            double currentFraction = getCoveredFraction(mid);

            if (currentFraction > fractionCovered) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return (low + high) / 2.0;
    }

    /**
     * Computes the covered fraction of the sun area.
     *
     * @param distance distance between circle centers
     * @return covered fraction of the sun area
     */
    private double getCoveredFraction(double distance) {
        double overlapArea = getOverlapArea(distance);
        double totalArea = Math.PI * SUN_RADIUS * SUN_RADIUS;
        return overlapArea / totalArea;
    }

    /**
     * Computes the overlap area between two equal circles.
     *
     * @param distance distance between circle centers
     * @return overlap area
     */
    private double getOverlapArea(double distance) {
        if (distance <= 0) {
            return Math.PI * SUN_RADIUS * SUN_RADIUS;
        }

        if (distance >= 2 * SUN_RADIUS) {
            return 0.0;
        }

        double r = SUN_RADIUS;

        return 2 * r * r * Math.acos(distance / (2 * r))
                - 0.5 * distance * Math.sqrt(4 * r * r - distance * distance);
    }

    /**
     * Inner helper class responsible for navigating
     * through editable letter fields.
     */
    private class FieldNavigator {

        /**
         * Focuses the first editable field.
         */
        void focusFirstAvailableField() {
            for (int i = 0; i < letterFields.length; i++) {
                if (!letterFields[i].isDisabled()) {
                    letterFields[i].requestFocus();
                    return;
                }
            }
        }

        /**
         * Focuses the next editable field.
         *
         * @param currentIndex current field index
         */
        void focusNextEditableField(int currentIndex) {
            // Looks forward first to keep natural writing flow.
            for (int i = currentIndex + 1; i < letterFields.length; i++) {
                if (!letterFields[i].isDisabled()) {
                    letterFields[i].requestFocus();
                    return;
                }
            }

            // If none is found ahead, wraps around to the beginning.
            for (int i = 0; i < currentIndex; i++) {
                if (!letterFields[i].isDisabled()) {
                    letterFields[i].requestFocus();
                    return;
                }
            }
        }

        /**
         * Focuses the previous editable field.
         *
         * @param currentIndex current field index
         */
        void focusPreviousEditableField(int currentIndex) {
            for (int i = currentIndex - 1; i >= 0; i--) {
                if (!letterFields[i].isDisabled()) {
                    letterFields[i].requestFocus();
                    return;
                }
            }
        }
    }
}