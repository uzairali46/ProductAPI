package com.RoleBasedProductAPI.SpringBoot.service;

import com.RoleBasedProductAPI.SpringBoot.entity.User;
import com.RoleBasedProductAPI.SpringBoot.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service

public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User NOT FOUND"));

        String role = user.getRole().startsWith("ROLE_")? user.getRole() : "ROLE_" + user.getRole();

        GrantedAuthority userRole = new SimpleGrantedAuthority(role);

        return new org.springframework.security.core.userdetails.User(
                user.getUserName(),
                user.getPassword(),
                Collections.singleton(userRole)
        );
    }
}
