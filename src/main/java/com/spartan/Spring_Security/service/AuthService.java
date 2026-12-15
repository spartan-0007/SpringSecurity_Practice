package com.spartan.Spring_Security.service;

import com.spartan.Spring_Security.dto.UserRegisterRequestDto;
import com.spartan.Spring_Security.dto.UserRegisterResponseDto;
import com.spartan.Spring_Security.entity.Role;
import com.spartan.Spring_Security.entity.User;
import com.spartan.Spring_Security.repository.RoleRepository;
import com.spartan.Spring_Security.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,RoleRepository roleRepository,PasswordEncoder passwordEncoder){
        this.roleRepository=roleRepository;
        this.passwordEncoder=passwordEncoder;
        this.userRepository=userRepository;
//this.passwordEncoder=passwordEncoder;
    }



public UserRegisterResponseDto register(UserRegisterRequestDto registerRequestDto){


    User user=new User();
    user.setUsername(registerRequestDto.getUsername());
    user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
    user.setEnabled(true);

    Role role=roleRepository.findByName("USER").get();
    user.getRoles().add(role);

    userRepository.save(user);

    UserRegisterResponseDto responseDto=new UserRegisterResponseDto();
    responseDto.setUsername(user.getUsername());
    responseDto.setMessage("User Registerd Successfully");

    return responseDto;








}



















}
