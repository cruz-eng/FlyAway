package com.prepc1_labs7.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RequestBookingDTO {

    @NotNull(message="Se requiere el ID del vuelo")
    private Long flightId;
}
