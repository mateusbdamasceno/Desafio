package org.example.service;

import org.example.configuration.JwtProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtServiceTest {

    private JwtService service;

    @BeforeEach
    void setup() {
        JwtProperties properties = new JwtProperties();
        properties.setSecret("secret123");
        properties.setExpiration(3600000);

        service = new JwtService(properties);
    }

    @Test
    void shouldGenerateAndExtractToken() {

        String token = service.generateToken("mateus");

        String username = service.extractUsername(token);

        assertEquals("mateus", username);
    }
}
