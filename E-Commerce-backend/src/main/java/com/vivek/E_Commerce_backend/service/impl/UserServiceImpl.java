package com.vivek.E_Commerce_backend.service.impl;

import com.vivek.E_Commerce_backend.config.JwtProvider;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.repository.UserRepository;
import com.vivek.E_Commerce_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtProvider jwtProvider;
    @Override
    public User findUserByJwtToken(String jwt) throws Exception {
        String email = jwtProvider.getEmailFromJwtToken(jwt);
        return findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user==null){
            throw new Exception("user not found with email - "+email);
        }
        return user;
    }
}
