package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.domain.USER_ROLE;
import com.vivek.E_Commerce_backend.request.LoginRequest;
import com.vivek.E_Commerce_backend.request.SignupRequest;
import com.vivek.E_Commerce_backend.response.AuthResponse;

public interface AuthService {
    void sentLoginOtp(String email) throws Exception;
    String createUser(SignupRequest req) throws Exception;
    AuthResponse signing(LoginRequest req);
}
