package com.prepc1_labs7.repository;

import com.prepc1_labs7.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    // Búsqueda parcial por número de vuelo
    List<Flight> findByFlightNumberContainingIgnoreCase(String flightNumber);

    // Búsqueda parcial por aerolínea
    List<Flight> findByAirlineContainingIgnoreCase(String airline);

    // Nice to have: búsqueda por rango de fechas de salida
    List<Flight> findByDepartureTimeBetween(LocalDateTime from, LocalDateTime to);
}