package com.cms.controller;

import com.cms.dto.request.AdminDto;
import com.cms.dto.response.TokenDto;
import com.cms.model.User;
import com.cms.repository.UserRepository;
import com.cms.service.UserService;
import com.cms.utility.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import static org.slf4j.LoggerFactory.*;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final JwtUtility jwtUtility;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private Logger logger =  LoggerFactory.getLogger("AuthController.class");

    @PostMapping("/add/admin")
    public void addAdmin(@RequestBody AdminDto adminDto) {
        userService.addAdmin(adminDto);
    }

    // Before the user hits this /login api here in controller, spring would have already checked credentials
    @GetMapping("/login")
    public TokenDto login(Principal principal){

        String loggedInUsername = principal.getName();
        // Generate the token for this username
        logger.info("Logged In Username {}", loggedInUsername );
        System.out.println("Logged In Username {}"+ loggedInUsername);
        // Generate the token for this username
        String token = jwtUtility.generateToken(loggedInUsername);
        logger.info("Token Generated {}", token );
        // fetch user details to pass the role
        User user =  userService.getUserDetails(loggedInUsername);
        logger.info("User Details fetched from DB having role: {}", user.getRole() );
        logger.info("Token Expiry {}", jwtUtility.extractExpiration(token).toString());

        return new TokenDto(
                token,
                jwtUtility.extractExpiration(token).toString(),
                user.getRole().toString()
        );
    }

    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestBody Map<String, String> request
    ) {

        String username = request.get("username");

        String currentPassword = request.get("currentPassword");

        String newPassword = request.get("newPassword");

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        boolean passwordMatches = passwordEncoder.matches(
                currentPassword,
                user.getPassword()
        );

        if (!passwordMatches) {

            return ResponseEntity.badRequest()
                    .body("Current password is incorrect");

        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);

        return ResponseEntity.ok(
                "Password changed successfully"
        );

    }

    // Before the user hits this /login api here in controller, spring would have already checked credentials


}
