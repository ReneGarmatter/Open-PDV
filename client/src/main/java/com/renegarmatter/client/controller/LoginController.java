package com.renegarmatter.client.controller;

import com.renegarmatter.client.component.password.PasswordFieldWithToggle;
import com.renegarmatter.client.model.ApiClient;
import com.renegarmatter.client.model.LoginRequest;
import com.renegarmatter.client.service.LoginService;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.net.http.HttpResponse;
import java.util.Objects;

public class LoginController {
    @FXML private TextField username;
    @FXML private Label feedback;
    @FXML private Button loginButton;

    @FXML private PasswordFieldWithToggle passwordFieldWithToggle;

    private LoginService loginService;

    @FXML
    protected void onLoginButtonClick() {
        loginButton.setDisable(true);

        loginService.sendLoginRequest(username.getText(), passwordFieldWithToggle.getText())
                .whenComplete(this::handleLoginRequest);
    }

    private void handleLoginRequest(HttpResponse<String> response, Throwable error){
        loginButton.setDisable(false);
        if (error != null) {
            feedback.setText("Não foi possível conectar ao servidor");
        } else if (response.statusCode() == 200) {
            feedback.setText("Login realizado!");
        } else if (response.statusCode() == 401) {
            feedback.setText("Usuário ou senha inválidos");
        } else {
            feedback.setText("Erro: " + response.statusCode());
        }
    }
}
