package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.LoginRequest;
import uz.pdp.dto.request.RefreshTokenRequest;
import uz.pdp.dto.request.RegisterRequest;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.response.AuthResponse;
import uz.pdp.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Ro'yxatdan o'tish, kirish, token yangilash")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "O'quvchi sifatida ro'yxatdan o'tish (rol: STUDENT)")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.success("Registered", authService.register(request));
    }

    @Operation(summary = "Login: access va refresh token qaytaradi")
    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(authService.login(request));
    }

    @Operation(summary = "Refresh token orqali yangi token juftligini olish")
    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        return ApiResponse.success(authService.refreshToken(request.getRefreshToken()));
    }

    @Operation(summary = "Logout: refresh tokenni bekor qilish")
    @PostMapping("/logout")
    public ApiResponse<Void> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request.getRefreshToken());
        return ApiResponse.success("Logged out", null);
    }
}
