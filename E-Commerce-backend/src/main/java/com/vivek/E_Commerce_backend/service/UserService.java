package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.User;

public interface UserService {

    User findUserByJwtToken(String jwt) throws Exception;
    User findUserByEmail(String email) throws Exception;
}
