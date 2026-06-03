package com.example.server;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;
import java.security.cert.X509Certificate;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello(HttpServletRequest request) {
        // Extracting the client certificate from the request
        X509Certificate[] certs = (X509Certificate[]) 
                request.getAttribute("jakarta.servlet.request.X509Certificate");

        if (certs != null && certs.length > 0) {
            String clientDN = certs[0].getSubjectX500Principal().getName();
            return "Hello, Secure Client! Your Identity: " + clientDN;
        }
        
        return "Hello, but I don't know who you are!";
    }
}