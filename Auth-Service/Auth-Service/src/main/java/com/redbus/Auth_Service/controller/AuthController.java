package com.redbus.Auth_Service.controller;

import com.redbus.Auth_Service.dtos.AuthRequest;
import com.redbus.Auth_Service.dtos.AuthResponse;
import com.redbus.Auth_Service.dtos.RegisterRequest;
import com.redbus.Auth_Service.entities.User;
import com.redbus.Auth_Service.entities.UserImpl;
import com.redbus.Auth_Service.jwt.JwtUtils;
import com.redbus.Auth_Service.repository.UserRepo;
import com.redbus.Auth_Service.service.AuthDetailsService;
import com.redbus.Auth_Service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepo userRepo;

    @Autowired
    AuthDetailsService authDetailsService;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request){
        AuthResponse authResponse = authService.registerUser(request);
        return new  ResponseEntity<>(authResponse,HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
        UserDetails userDetails = authDetailsService.loadUserByUsername(authRequest.getUsername());
        String token = jwtUtils.generateToken((UserImpl) userDetails);
        return new ResponseEntity<>(new AuthResponse(token),HttpStatus.OK);
    }
}
