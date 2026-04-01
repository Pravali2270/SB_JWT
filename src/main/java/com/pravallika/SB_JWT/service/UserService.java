package com.pravallika.SB_JWT.service;

import com.pravallika.SB_JWT.config.JwtUtils;
import com.pravallika.SB_JWT.dto.AuthRequest;
import com.pravallika.SB_JWT.dto.AuthResponse;
import com.pravallika.SB_JWT.dto.RefreshTokenRequest;
import com.pravallika.SB_JWT.entity.User;
import com.pravallika.SB_JWT.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public String register(AuthRequest req) {

        if (repo.findByUsername(req.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = User.builder()
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .build();
        repo.save(user);
        return "User Registered Successfully";
    }

    public AuthResponse login(AuthRequest req) {
        User user = repo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        String accessToken = jwtUtils.generateToken(user.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(user.getUsername());
        return new AuthResponse(accessToken, refreshToken);
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {

        String username = jwtUtils.extractUsername(request.getRefreshToken());

        String newAccess = jwtUtils.generateToken(username);
        String newRefresh = jwtUtils.generateRefreshToken(username);
        return new AuthResponse(newAccess, newRefresh);
    }
}
