package com.prepc1_labs7.controller;

import com.prepc1_labs7.DTO.RequestBookingDTO;
import com.prepc1_labs7.DTO.RequestFlightDTO;
import com.prepc1_labs7.model.Booking;
import com.prepc1_labs7.model.Flight;
import com.prepc1_labs7.model.User;
import com.prepc1_labs7.service.BookingService;
import com.prepc1_labs7.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class FlightController {

    private final FlightService flightService;
    private final BookingService bookingService;

    public FlightController(FlightService flightService, BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    // POST /flights/create (sin protección)
    @PostMapping("/flights/create")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Flight> createFlight(@Valid @RequestBody RequestFlightDTO dto) {
        Flight flight = flightService.createFlight(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(flight);
    }

    // GET /flights/{id} (sin proteccion)
    @GetMapping("/flights/{id}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    // GET /flights/search (protegido)
    @GetMapping("/flights/search")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Flight>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airline,
            @RequestParam(required = false) LocalDateTime from,
            @RequestParam(required = false) LocalDateTime to
    ) {
        if (flightNumber != null) {
            return ResponseEntity.ok(flightService.searchByFlightNumber(flightNumber));
        }
        if (airline != null) {
            return ResponseEntity.ok(flightService.searchByAirline(airline));
        }
        if (from != null && to != null) {
            return ResponseEntity.ok(flightService.searchByDateRange(from, to));
        }
        return ResponseEntity.ok(List.of());
    }

    // POST /flights/book (protegido)
    @PostMapping("/flights/book")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Booking> bookFlight(
            @Valid @RequestBody RequestBookingDTO dto,
            @AuthenticationPrincipal User user // Spring Security inyecta el usuario autenticado
    ) {
        Booking booking = bookingService.createBooking(dto.getFlightId(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    // GET /flight/book/{id} (protegido) — nota: la slide dice /flight/ no /flights/
    @GetMapping("/flight/book/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Booking> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }
}