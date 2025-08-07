package com.redbus.Auth_Service.service;

import com.redbus.Auth_Service.dtos.AuthRequest;
import com.redbus.Auth_Service.dtos.AuthResponse;
import com.redbus.Auth_Service.dtos.RegisterRequest;
import com.redbus.Auth_Service.entities.User;
import com.redbus.Auth_Service.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    PasswordEncoder passwordEncoder;


    public AuthResponse registerUser(RegisterRequest request) {
        if(userRepo.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("User already present");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(request.getRoles());
        userRepo.save(user);
        return new AuthResponse("User added Successfully");
    }

}
