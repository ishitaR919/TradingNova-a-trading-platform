package com.ishita.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtConstant {

    @Value("${jwt.secret.key}")
    private String secretKey;

    public static final String JWT_HEADER = "Authorization";

    public String getSecretKey() {
        return secretKey;
    }
}