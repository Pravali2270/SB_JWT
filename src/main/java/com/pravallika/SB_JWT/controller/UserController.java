package com.pravallika.SB_JWT.controller;

import com.pravallika.SB_JWT.dto.AuthRequest;
import com.pravallika.SB_JWT.dto.AuthResponse;
import com.pravallika.SB_JWT.dto.RefreshTokenRequest;
import com.pravallika.SB_JWT.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public String me(Authentication auth) {
        return "Logged in as: " + auth.getName();
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest req) {
        return userService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        return userService.login(req);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshTokenRequest req) {
        return userService.refreshToken(req);
    }

}
