package com.cms.service;

import com.cms.dto.request.AdminDto;

import com.cms.dto.response.TokenDto;

import com.cms.enums.Role;
import com.cms.exception.InvalidCredentialsException;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.UserMapper;
import com.cms.model.User;
import com.cms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void addAdmin(AdminDto adminDto) {
        // Prepare the user
        User user = new User();
        user.setUsername(adminDto.username());
        user.setPassword(passwordEncoder.encode(adminDto.password()));
        user.setRole(Role.ADMIN);

        // save user in DB
        userRepository.save(user);
    }
    public User getUserDetails(String loggedInUsername) {
        return userRepository.loadUserByUsername(loggedInUsername)
                .orElseThrow(()-> new InvalidCredentialsException("Login Denied"));
    }



}