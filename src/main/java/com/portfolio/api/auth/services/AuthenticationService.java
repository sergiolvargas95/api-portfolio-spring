package com.portfolio.api.auth.services;

import com.portfolio.api.auth.DTOs.AuthenticationRequestDTO;
import com.portfolio.api.auth.DTOs.AuthenticationResponseDTO;
import com.portfolio.api.auth.DTOs.RegisterRequestDTO;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;

    @Autowired
    public AuthenticationService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            CustomUserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Registra un nuevo usuario administrador
     */
    public AuthenticationResponseDTO register(RegisterRequestDTO request) {
        // Verificar si el usuario ya existe
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new AuthenticationException("El nombre de usuario ya está en uso");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AuthenticationException("El email ya está en uso");
        }

        // Crear el nuevo usuario
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Guardar el usuario
        User savedUser = userRepository.save(user);

        // Generar tokens
        UserDetails userDetails = userDetailsService.loadUserByUsername(savedUser.getUsername());
        String jwtToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return AuthenticationResponseDTO.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .userId(savedUser.getId())
                .username(savedUser.getUsername())
                .build();
    }

    /**
     * Autentica un usuario existente
     */
    public AuthenticationResponseDTO authenticate(AuthenticationRequestDTO request) {
        try {
            // Autenticar con Spring Security
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            // Si la autenticación es exitosa, obtener los detalles del usuario
            UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

            // Obtener el usuario de la base de datos para el ID
            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new AuthenticationException("Usuario no encontrado"));

            // Generar tokens
            String jwtToken = jwtService.generateToken(userDetails);
            String refreshToken = jwtService.generateRefreshToken(userDetails);

            return AuthenticationResponseDTO.builder()
                    .accessToken(jwtToken)
                    .refreshToken(refreshToken)
                    .userId(user.getId())
                    .username(user.getUsername())
                    .build();

        } catch (Exception e) {
            throw new AuthenticationException("Credenciales inválidas");
        }
    }

    /**
     * Refresca un token de acceso usando un refresh token
     */
    public AuthenticationResponseDTO refreshToken(String refreshToken) {
        try {
            // Extraer el username del refresh token
            String username = jwtService.extractUsername(refreshToken);

            // Verificar si el token es válido
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            if (!jwtService.isTokenValid(refreshToken, userDetails)) {
                throw new AuthenticationException("Refresh token inválido");
            }

            // Obtener el usuario de la base de datos para el ID
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new AuthenticationException("Usuario no encontrado"));

            // Generar nuevos tokens
            String newJwtToken = jwtService.generateToken(userDetails);
            String newRefreshToken = jwtService.generateRefreshToken(userDetails);

            return AuthenticationResponseDTO.builder()
                    .accessToken(newJwtToken)
                    .refreshToken(newRefreshToken)
                    .userId(user.getId())
                    .username(user.getUsername())
                    .build();

        } catch (Exception e) {
            throw new AuthenticationException("Error al refrescar el token: " + e.getMessage());
        }
    }
}
