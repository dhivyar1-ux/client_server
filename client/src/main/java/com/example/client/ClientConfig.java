package com.example.client;

import org.springframework.boot.ssl.SslBundles;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import javax.net.ssl.SSLContext;
import java.net.http.HttpClient;

@Configuration
public class ClientConfig {

    @Bean
    public RestClient mtlsClient(RestClient.Builder builder, SslBundles sslBundles) {
        // Get the SSLContext directly from the bundle named in your properties
        SSLContext sslContext = sslBundles.getBundle("client-bundle").createSslContext();

        // Create a standard Java HttpClient with that context
        HttpClient httpClient = HttpClient.newBuilder()
                .sslContext(sslContext)
                .build();

        return builder
                .baseUrl("https://localhost:8443")
                .requestFactory(new JdkClientHttpRequestFactory(httpClient))
                .build();
    }
}