package com.renegarmatter.client.controller;

import com.renegarmatter.client.component.password.PasswordFieldWithToggle;
import com.renegarmatter.client.model.RegisterResponse;
import com.renegarmatter.client.service.AuthenticationService;
import jakarta.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import tools.jackson.databind.ObjectMapper;

import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.util.Objects;
import java.util.concurrent.CompletionException;

public class RegisterController {
    @FXML private Button registerButton;
    @FXML private TextField username;
    @FXML private Label feedback;
    private final ObjectMapper mapper = new ObjectMapper();

    @FXML private PasswordFieldWithToggle passwordConfirmation;
    @FXML private PasswordFieldWithToggle passwordFieldWithToggle;

    private final AuthenticationService authenticationService;

    @Inject
    public RegisterController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @FXML
    protected void onRegisterButtonClick() {

        if(!Objects.equals(passwordFieldWithToggle.getText(), passwordConfirmation.getText())){
            feedback.setText("A senha de confirmação deve ser igual a senha digitada");
            return;
        }

        registerButton.setDisable(true);
        authenticationService.sendRegisterRequest(username.getText(), passwordFieldWithToggle.getText())
                .whenComplete(this::handleRegisterResponse);

    }

    private void handleRegisterResponse(HttpResponse<String> response, Throwable error){
        registerButton.setDisable(false);

        if (error != null) {
            Throwable cause = error instanceof CompletionException ? error.getCause() : error;
            feedback.setText(cause instanceof HttpTimeoutException
                    ? "O servidor demorou demais para responder"
                    : "Não foi possível conectar ao servidor");
            return;
        }

        try {
            RegisterResponse result = mapper.readValue(response.body(), RegisterResponse.class);
            String prefix = response.statusCode() == 200 ? "Sua conta: " : "";
            feedback.setText(prefix + result.message());
        } catch (Exception e) {
            feedback.setText("Resposta inválida do servidor");
        }
    }


}
