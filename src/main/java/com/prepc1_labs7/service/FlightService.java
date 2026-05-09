package com.prepc1_labs7.service;

import com.prepc1_labs7.DTO.RequestFlightDTO;
import com.prepc1_labs7.model.Flight;
import com.prepc1_labs7.repository.FlightRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.modelmapper.ModelMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final ModelMapper modelMapper;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
        this.modelMapper = new ModelMapper();
    }
    @Transactional
    public Flight createFlight(RequestFlightDTO dto) {
        if (!dto.getDepartureTime().isBefore(dto.getArrivalTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Hora de salida debe ser antes que hora de llegada");
        }

        if (flightRepository.findByFlightNumber(dto.getFlightNumber()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El número de vuelo ya existe");
        }
        Flight flight = modelMapper.map(dto, Flight.class);

        return flightRepository.save(flight);
    }
    @Transactional(readOnly=true)
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vuelo no encontrado"));
    }

    public List<Flight> searchByFlightNumber(String flightNumber) {
        return flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
    }

    public List<Flight> searchByAirline(String airline) {
        return flightRepository.findByAirlineContainingIgnoreCase(airline);
    }

    public List<Flight> searchByDateRange(LocalDateTime from, LocalDateTime to) {
        return flightRepository.findByDepartureTimeBetween(from, to);
    }
}