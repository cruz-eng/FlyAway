package com.prepc1_labs7.controller;

import com.prepc1_labs7.DTO.RequestUserDTO;
import com.prepc1_labs7.DTO.ResponseUserDTO;
import com.prepc1_labs7.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // POST /users/register (sin proteccion)
    @PostMapping("/users/register")
    @PreAuthorize("permitAll()")
    public ResponseEntity<ResponseUserDTO> registerUser(@Valid @RequestBody RequestUserDTO dto) {
        ResponseUserDTO response = userService.registerUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /users/{id}
    @GetMapping("/users/{id}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}