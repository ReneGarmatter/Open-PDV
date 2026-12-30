package com.renegarmatter.client.component.password;

import javafx.beans.binding.Bindings;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.io.UncheckedIOException;

public class PasswordFieldWithToggle extends StackPane {

    @FXML
    private PasswordField passwordField;
    @FXML private TextField visiblePasswordField;
    @FXML private ToggleButton showPasswordButton;

    public PasswordFieldWithToggle() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PasswordFieldWithToggleComponent.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        try {
            loader.load();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @FXML
    private void initialize() {
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
        visiblePasswordField.promptTextProperty().bind(passwordField.promptTextProperty());
        visiblePasswordField.visibleProperty().bind(showPasswordButton.selectedProperty());

        passwordField.visibleProperty().bind(showPasswordButton.selectedProperty().not());
        showPasswordButton.textProperty().bind(
                Bindings.when(showPasswordButton.selectedProperty())
                        .then("Hide").otherwise("Show"));
    }

    public StringProperty textProperty() { return passwordField.textProperty(); }
    public String getText() { return passwordField.getText(); }
    public void setText(String text) { passwordField.setText(text); }

    public StringProperty promptTextProperty() { return passwordField.promptTextProperty(); }
    public String getPromptText() { return passwordField.getPromptText(); }
    public void setPromptText(String text) { passwordField.setPromptText(text); }

}
