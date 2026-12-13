package com.spartan.Spring_Security.service;

import com.spartan.Spring_Security.entity.CustomUserDetails;
import com.spartan.Spring_Security.entity.User;
import com.spartan.Spring_Security.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailService implements UserDetailsService {


    private UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository){
        this.userRepository=userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


        User user=userRepository.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User Not Found"));

        return new CustomUserDetails(user);
    }
}
