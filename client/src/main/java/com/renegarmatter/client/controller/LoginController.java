package com.renegarmatter.client.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.util.Objects;

public class LoginController {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private Label feedback;

    @FXML
    protected void onLoginButtonClick() {
        feedback.setText(username.getText() + password.getText());
    }
}
