package com.renegarmatter.client.controller;

import com.renegarmatter.client.component.password.PasswordFieldWithToggle;
import com.renegarmatter.client.service.AuthenticationService;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.http.HttpResponse;

public class LoginController {
    @FXML private TextField username;
    @FXML private Label feedback;
    @FXML private Button loginButton;

    @FXML private PasswordFieldWithToggle passwordFieldWithToggle;

    private final AuthenticationService authenticationService;

    @Inject
    public LoginController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @FXML
    protected void onLoginButtonClick() {
        loginButton.setDisable(true);

        authenticationService.sendLoginRequest(username.getText(), passwordFieldWithToggle.getText())
                .whenComplete(this::handleLoginResponse);
    }

    private void handleLoginResponse(HttpResponse<String> response, Throwable error){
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
