package com.solid.productapi.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record SecurityProperties(
        Credentials operator,
        Credentials client,
        String jwtSecret) {

    public record Credentials(String username, String password) {
    }
}
