package com.prepc1_labs7.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestUserDTO {

    @NotBlank(message = "El nombre es requerido")
    @Pattern(regexp = ".*[A-Z].*", message = "El nombre debe tener al menos una letra mayúscula")
    private String firstName;

    @NotBlank(message = "El apellido es requerido")
    @Pattern(regexp = ".*[A-Z].*", message = "El apellido debe tener al menos una letra mayúscula")
    private String lastName;

    @NotBlank(message = "El email es requerido")
    @Email(message = "Email debe ser válido")
    private String email;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "Debe tener al menos 1 letra y 1 número")
    private String password;
}