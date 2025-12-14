package com.tcs.tendermanagementapplication.controller;


import com.tcs.tendermanagementapplication.dto.LoginDTO;
import com.tcs.tendermanagementapplication.exception.CustomException;
import com.tcs.tendermanagementapplication.security.JwtUtility;
import com.tcs.tendermanagementapplication.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
 public class LoginController {

    @Autowired
    JwtUtility jwtUtility;

    @Autowired
    AuthenticationProvider authenticationProvider;

    @Autowired
    LoginService loginService;

    @GetMapping("/welcome")
    public ResponseEntity<Object> welcome(){

        return ResponseEntity.ok("welcome to my tender management application");
    }

    @PostMapping("/login")
    public ResponseEntity<Object> loginUser(@RequestBody LoginDTO loginDTO){

        if(loginDTO== null && loginDTO.getPassword()==null && loginDTO.getEmail()==null){

            throw new CustomException("Login details are invalid", HttpStatus.BAD_REQUEST);
        }

        try {
            authenticationProvider.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));
            String token = jwtUtility.generateToken(loginService.loadUserByUsername(loginDTO.getEmail()));

            Map<String, Object> response = new HashMap<>();
            response.put("Status", HttpStatus.CREATED);
            response.put("Jwt", token);

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException | UsernameNotFoundException e) {
            throw new CustomException(e.getMessage(), HttpStatus.BAD_REQUEST);
        }

    }
}
