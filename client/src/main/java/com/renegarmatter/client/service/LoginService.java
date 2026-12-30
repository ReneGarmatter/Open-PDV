package com.renegarmatter.client.service;

import com.renegarmatter.client.model.ApiClient;
import com.renegarmatter.client.model.LoginRequest;

import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class LoginService {
    public CompletableFuture<HttpResponse<String>> sendLoginRequest(String username, String password){
        LoginRequest body = new LoginRequest(username, password);
        return ApiClient.post("/login", body);
    }
}
