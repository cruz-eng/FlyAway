package com.prepc1_labs7.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequestDTO {

    @NotBlank(message="Tiene que ingresar un email")
    @Email
    private String email;

    @NotBlank(message="La contraseña es obligatoria")
    private String password;
}
