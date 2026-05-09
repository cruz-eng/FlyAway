package com.prepc1_labs7.DTO;


import jakarta.validation.constraints.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;


@Getter
@Setter
public class RequestFlightDTO {
    @NotNull
    @NotEmpty
    private String airLineName;

    @NotNull
    @NotEmpty// NotEmpty solo para Strings y colecciones
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Solo A-Z y 0-9, máximo 6 caracteres")
    private String flightNumber;

    @NotBlank(message = "El origen es requerido")
    private String origin;

    @NotBlank(message = "El destino es requerido")
    private String destination;

    @NotNull(message = "La hora de salida es requerida")
    private LocalDateTime departureTime;

    @NotNull(message = "La hora de llegada es requerida")
    private LocalDateTime arrivalTime;

    @NotNull(message = "Los asientos disponibles son requeridos")
    @Min(value = 1, message = "Asientos disponibles debe ser mayor a 0")
    private Integer availableSeats;
}
