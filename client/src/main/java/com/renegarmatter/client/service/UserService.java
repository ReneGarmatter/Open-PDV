package com.renegarmatter.client.service;

import jakarta.inject.Inject;

import java.net.http.HttpResponse;

public class UserService {

    private final ApiClient apiClient;

    @Inject
    public UserService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    //public HttpResponse<String> adminExists()
}
