package com.renegarmatter.client.service;

import com.renegarmatter.client.model.LoginRequest;
import com.renegarmatter.client.model.RegisterRequest;
import jakarta.inject.Inject;

import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class AuthenticationService {
    private final ApiClient apiClient;

    @Inject
    public AuthenticationService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public CompletableFuture<HttpResponse<String>> sendLoginRequest(String username, String password){
        LoginRequest body = new LoginRequest(username, password);
        return apiClient.post("/login", body);
    }

    public CompletableFuture<HttpResponse<String>> sendRegisterRequest(String username, String password) {
        RegisterRequest body = new RegisterRequest(username, password);
        return apiClient.post("/register", body);
    }
}
