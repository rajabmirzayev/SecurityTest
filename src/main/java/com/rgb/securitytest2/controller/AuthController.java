package com.rgb.securitytest2.controller;

import com.rgb.securitytest2.dto.ApiResponse;
import com.rgb.securitytest2.dto.AuthResponse;
import com.rgb.securitytest2.dto.LoginRequest;
import com.rgb.securitytest2.dto.UserRequest;
import com.rgb.securitytest2.entity.RefreshToken;
import com.rgb.securitytest2.entity.User;
import com.rgb.securitytest2.service.AuthService;
import com.rgb.securitytest2.service.CustomUserDetailsService;
import com.rgb.securitytest2.service.JwtService;
import com.rgb.securitytest2.service.RefreshTokenService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @PostMapping("/register")
    public ResponseEntity<@NonNull ApiResponse<User>> register(
            @Valid @RequestBody UserRequest request
    ) {
        var response = authService.register(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/login")
    public ResponseEntity<@NonNull ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        var response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<@NonNull ApiResponse<AuthResponse>> refresh(@RequestParam String refreshToken) {
        RefreshToken verified = refreshTokenService.verifyRefreshToken(refreshToken);

        UserDetails userDetails = userDetailsService.loadUserByUsername(
                verified.getUser().getUsername()
        );

        String newAccessToken = jwtService.generateToken(userDetails);
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(verified.getUser());

        AuthResponse response = AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken.getToken())
                .username(verified.getUser().getUsername())
                .role(verified.getUser().getRole())
                .build();

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/logout")
    public ResponseEntity<@NonNull ApiResponse<String>> logout(@RequestParam String refreshToken) {
        refreshTokenService.revokeRefreshToken(refreshToken);
        return ResponseEntity.ok(ApiResponse.success("Uğurla çıxış edildi!"));
    }
}
