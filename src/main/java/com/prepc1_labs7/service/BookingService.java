package com.prepc1_labs7.service;

import com.prepc1_labs7.event.BookingCreatedEvent;
import com.prepc1_labs7.model.Booking;
import com.prepc1_labs7.model.Flight;
import com.prepc1_labs7.model.User;
import com.prepc1_labs7.repository.BookingRepository;
import com.prepc1_labs7.repository.FlightRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BookingService(BookingRepository bookingRepository,FlightRepository flightRepository,
                          ApplicationEventPublisher eventPublisher) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Booking createBooking(Long flightId, User user) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el vuelo"));

        if (flight.getAvailableSeats() <= 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay asientos disponibles");
        }

        flight.setAvailableSeats(flight.getAvailableSeats()-1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setUser(user);
        booking.setCustomerFullName(user.getFirstName() + " " + user.getLastName());
        booking.setBookingDate(LocalDateTime.now());

        Booking saved = bookingRepository.save(booking);

        eventPublisher.publishEvent(new BookingCreatedEvent(this, saved));
        return saved;
    }
    @Transactional(readOnly = true)
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva no encontrada"));
    }
}