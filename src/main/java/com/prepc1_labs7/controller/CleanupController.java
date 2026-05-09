package com.prepc1_labs7.controller;

import com.prepc1_labs7.repository.BookingRepository;
import com.prepc1_labs7.repository.FlightRepository;
import com.prepc1_labs7.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CleanupController {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public CleanupController(BookingRepository bookingRepository,
                             FlightRepository flightRepository,
                             UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @DeleteMapping("/cleanup")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Void> cleanup() {
        bookingRepository.deleteAll();
        flightRepository.deleteAll();
        userRepository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}