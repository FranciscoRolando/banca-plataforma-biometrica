package com.banca.biometrics.web;

import com.banca.biometrics.security.JwtTokenProvider;
import com.banca.biometrics.service.DemoUserService;
import com.banca.biometrics.web.dto.AuthRequest;
import com.banca.biometrics.web.dto.AuthResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/v1/auth")
@Tag(name = "Autenticación", description = "Login para obtener el token JWT del sistema")
public class AuthController {

    private final DemoUserService userService;
    private final JwtTokenProvider tokenProvider;

    public AuthController(DemoUserService userService, JwtTokenProvider tokenProvider) {
        this.userService = userService;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/login")
    @Operation(summary = "Inicia sesión y devuelve un token del cliente autorizado")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        if (!userService.matches(request.getUsername(), request.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = tokenProvider.createToken(request.getUsername());
        return ResponseEntity.ok(new AuthResponse(token, request.getUsername(), 3600L));
    }

    @GetMapping("/me")
    @Operation(summary = "Devuelve el usuario autenticado con el token")
    public ResponseEntity<Map<String, String>> me(Principal principal) {
        return ResponseEntity.ok(Map.of("username", principal.getName()));
    }
}