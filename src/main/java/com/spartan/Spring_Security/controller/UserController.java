package com.spartan.Spring_Security.controller;


import com.spartan.Spring_Security.dto.UserRegisterRequestDto;
import com.spartan.Spring_Security.dto.UserRegisterResponseDto;
import com.spartan.Spring_Security.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import static java.util.function.Predicate.isEqual;

@RestController
@RequestMapping("/api/user")
public class UserController {

//    @Autowired
//    private PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    private AuthService authService;

    public UserController(AuthService authService){


        this.authService=authService;
    }


    @GetMapping("/login")
    public String Login(Authentication authentication){

        return "Login Successfull for user : "+ authentication.getName() + " ";
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto){

            UserRegisterResponseDto userRegisterResponseDto=authService.register(userRegisterRequestDto);
            return ResponseEntity.ok(userRegisterResponseDto);





    }







}
