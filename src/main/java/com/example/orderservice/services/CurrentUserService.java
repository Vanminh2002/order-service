package com.example.orderservice.services;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CurrentUserService {

    public Long getUserId() {
        Jwt jwt = (Jwt) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
        Object idObj = jwt.getClaim("userId");
        if (idObj == null) {
            throw new RuntimeException("Token không chứa userId");
        }
        return Long.valueOf(idObj.toString());
    }

    public String getUsername() {
        Jwt jwt = (Jwt) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
        return jwt.getSubject(); // Đúng chuẩn
    }
}