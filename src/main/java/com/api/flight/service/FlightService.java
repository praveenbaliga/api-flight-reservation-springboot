package com.api.flight.service;

import com.api.flight.dto.FlightSearchRequest;
import com.api.flight.exception.ResourceNotFoundException;
import com.api.flight.model.Flight;
import com.api.flight.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + id));
    }

    public Flight getFlightByNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with number: " + flightNumber));
    }

    @Transactional
    public void updateAvailableSeats(Long flightId, int seatsChange) {
        Flight flight = getFlightById(flightId);
        int newAvailable = flight.getAvailableSeats() + seatsChange;
        if (newAvailable < 0) {
            throw new IllegalStateException("Not enough seats available");
        }
        flight.setAvailableSeats(newAvailable);
        flightRepository.save(flight);
    }

    // NEW: Get all flights
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    // NEW: Create a flight
    public Flight createFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    // NEW: Search flights
    public List<Flight> searchFlights(FlightSearchRequest searchRequest) {
        // For demo: filtering in memory. For large datasets, use a custom query in FlightRepository.
        return flightRepository.findAll().stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(searchRequest.getOrigin()))
                .filter(f -> f.getDestination().equalsIgnoreCase(searchRequest.getDestination()))
                .filter(f -> f.getDepartureTime().toLocalDate().equals(searchRequest.getTravelDate()))
                .collect(Collectors.toList());
    }
}