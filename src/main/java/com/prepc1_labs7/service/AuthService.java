package com.prepc1_labs7.service;

import com.prepc1_labs7.DTO.LoginRequestDTO;
import com.prepc1_labs7.DTO.LoginResponseDTO;
import com.prepc1_labs7.model.User;
import com.prepc1_labs7.repository.UserRepository;
import com.prepc1_labs7.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        // Buscar usuario por email
        UserDetails user;
        try {
            user = userService.loadUserByUsername(dto.getEmail());}
            catch (Exception e){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado");
        }
        // Validar contrasenha
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Contraseña incorrecta");
        }

        // Generar token
        String token = jwtService.generateToken(user);

        LoginResponseDTO response = new LoginResponseDTO();
        response.setToken(token);
        return response;
    }
}