package com.portfolio.api.auth.controllers;

import com.portfolio.api.auth.DTOs.AuthenticationRequestDTO;
import com.portfolio.api.auth.DTOs.AuthenticationResponseDTO;
import com.portfolio.api.auth.DTOs.RegisterRequestDTO;
import com.portfolio.api.auth.services.AuthenticationService;
import com.portfolio.api.shared.exceptions.AuthenticationException;
import com.portfolio.api.shared.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    /**
     * Registra un nuevo usuario administrador
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthenticationResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO request) {
        try {
            AuthenticationResponseDTO response = authenticationService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Usuario registrado exitosamente",
                            response
                    ));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al registrar el usuario: " + e.getMessage(),
                            null
                    ));
        }
    }

    /**
     * Autentica un usuario existente
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthenticationResponseDTO>> authenticate(
            @Valid @RequestBody AuthenticationRequestDTO request) {
        try {
            AuthenticationResponseDTO response = authenticationService.authenticate(request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Autenticación exitosa",
                    response
            ));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error en la autenticación: " + e.getMessage(),
                            null
                    ));
        }
    }

    /**
     * Refresca un token de acceso
     */
    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<AuthenticationResponseDTO>> refreshToken(
            @RequestHeader("Authorization") String authHeader) {
        try {
            // Extraer el refresh token del header Authorization
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ApiResponse<>(
                                false,
                                "Header Authorization inválido",
                                null
                        ));
            }

            String refreshToken = authHeader.substring(7);
            AuthenticationResponseDTO response = authenticationService.refreshToken(refreshToken);

            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Token refrescado exitosamente",
                    response
            ));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al refrescar el token: " + e.getMessage(),
                            null
                    ));
        }
    }

    /**
     * Endpoint de prueba para verificar que la autenticación funciona
     */
    @GetMapping("/test")
    public ResponseEntity<ApiResponse<String>> testAuth() {
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Autenticación exitosa - Endpoint protegido accesible",
                "El token JWT es válido"
        ));
    }
}
