package com.example.registration;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

/**
 * Controller for the registration form.
 */
public class HelloController {

    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField emailField;
    @FXML private TextField dobField;
    @FXML private TextField zipField;

    @FXML private Label firstNameStatus;
    @FXML private Label lastNameStatus;
    @FXML private Label emailStatus;
    @FXML private Label dobStatus;
    @FXML private Label zipStatus;

    @FXML private Button addButton;

    private boolean validFirst;
    private boolean validLast;
    private boolean validEmail;
    private boolean validDOB;
    private boolean validZip;

    @FXML
    public void initialize() {

        // Checks the first name
        firstNameField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!newV) {
                validateFirstName();
            }
        });

        // Checks the last name
        lastNameField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!newV) {
                validateLastName();
            }
        });

        // Checks the email
        emailField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!newV) {
                validateEmail();
            }
        });

        // Checks the DOB.
        dobField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!newV) {
                validateDOB();
            }
        });

        // Checks the zip code.
        zipField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!newV) {
                validateZip();
            }
        });
    }
    // Validates the registration fields for first name.
    private void validateFirstName() {
        validFirst = firstNameField.getText().matches("^[A-Za-z]{2,25}$");

        if (!validFirst) {
            firstNameStatus.setText("Invalid name (2-25 letters)");
        } else {
            firstNameStatus.setText("");
        }
        updateButtonState();
    }
    // Validates the registration fields for last name.
    private void validateLastName() {
        validLast = lastNameField.getText().matches("^[A-Za-z]{2,25}$");

        if (!validLast) {
            lastNameStatus.setText("Invalid name (2-25 letters)");
        } else {
            lastNameStatus.setText("");
        }

        updateButtonState();
    }
    // Validates the registration fields for email.
    private void validateEmail() {
        validEmail = emailField.getText().matches("^[A-Za-z0-9._%+-]+@farmingdale\\.edu$");

        if (!validEmail) {
            emailStatus.setText("Must be a Farmingdale email");
        } else {
            emailStatus.setText("");
        }
        updateButtonState();
    }
    // Validates the registration fields for date of birth.
    private void validateDOB() {
        validDOB = dobField.getText().matches("^(0[1-9]|1[0-2])/([0-2][0-9]|3[01])/\\d{4}$");
        if (!validDOB) {
            dobStatus.setText("Format: MM/DD/YYYY");
        } else {
            dobStatus.setText("");
        }
        updateButtonState();
    }
    // Validates the registration fields for zip code.
    private void validateZip() {
        validZip = zipField.getText().matches("^\\d{5}$");
        if (!validZip) {
            zipStatus.setText("Must be 5 digits");
        } else {
            zipStatus.setText("");
        }
        updateButtonState();
    }
    // Enables the add button if all fields are valid.
    private void updateButtonState() {
        addButton.setDisable(!(validFirst && validLast && validEmail && validDOB && validZip));
    }

    /**
     * Loads the success screen after all registration fields are validated.
     *
     * @param none
     * @return void
     * @throws RuntimeException if the FXML file cannot be loaded.
     */
    @FXML
    private void handleAdd() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("registered.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) addButton.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
