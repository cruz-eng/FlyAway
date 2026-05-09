package com.prepc1_labs7.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 6)
    @NotBlank
    @Pattern(regexp = "^[A-Z0-9]{1,6}$", message = "Número de vuelo: solo A-Z y 0-9, máximo 6 caracteres")
    private String flightNumber;

    @Column(nullable = false)
    @NotBlank
    private String airline;

    @Column(nullable = false)
    @NotBlank
    private String origin;

    @Column(nullable = false)
    @NotBlank
    private String destination;

    @Column(nullable = false)
    @NotNull
    private LocalDateTime departureTime;

    @Column(nullable = false)
    @NotNull
    private LocalDateTime arrivalTime;

    @Column(nullable = false)
    @NotNull
    @Min(value = 1, message = "Asientos disponibles debe ser mayor a 0")
    private Integer availableSeats;
}