package com.example.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ClientService {
    private final RestClient restClient;

    public ClientService(RestClient restClient) {
        this.restClient = restClient;
    }

    public void callServer() {
        String response = restClient.get()
                .uri("/api/hello")
                .retrieve()
                .body(String.class);
        System.out.println("Server Response: " + response);
    }
}