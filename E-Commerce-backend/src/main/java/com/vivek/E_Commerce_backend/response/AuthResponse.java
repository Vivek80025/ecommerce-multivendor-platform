package com.vivek.E_Commerce_backend.response;

import com.vivek.E_Commerce_backend.domain.USER_ROLE;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;

    private String message;

    private USER_ROLE role;
}
