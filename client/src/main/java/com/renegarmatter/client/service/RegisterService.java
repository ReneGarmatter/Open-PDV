package com.renegarmatter.client.service;

import com.renegarmatter.client.controller.RegisterController;
import com.renegarmatter.client.model.ApiClient;
import com.renegarmatter.client.model.RegisterRequest;

import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class RegisterService {

    public CompletableFuture<HttpResponse<String>> sendRegisterRequest(String username, String password) {
        RegisterRequest body = new RegisterRequest(username, password);
        return ApiClient.post("/register", body);
    }
}
