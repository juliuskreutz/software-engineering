package de.uni_passau.fim.se2.se.mvc;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    @FXML
    private Spinner<Integer> spinner;

    @FXML
    private Label label;

    private final Model model;

    public Controller() {
        model = new Model();
    }

    @FXML
    void guessClicked() {
        String text = "";

        try {
            switch (model.check(spinner.getValue())) {
                case SMALL -> text = "You guessed lower.";
                case LARGE -> text = "You guessed higher.";
                case CORRECT -> {
                    text = "Correct! You took " + model.getNumberOfTries() + " tries.";
                    model.dice();
                }
            }
        } catch (IllegalArgumentException e) {
            text = "Please input a number from [1, 100]";
        }

        label.setText(text);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
    }
}