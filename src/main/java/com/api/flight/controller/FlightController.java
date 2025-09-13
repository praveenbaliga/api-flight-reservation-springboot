package com.api.flight.controller;

import com.api.flight.dto.FlightDTO;
import com.api.flight.dto.FlightSearchRequest;
import com.api.flight.model.Flight;
import com.api.flight.service.FlightService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/flights")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FlightController {

    private final FlightService flightService;

    @GetMapping
    @Operation(summary = "Get all flights")
    public ResponseEntity<List<FlightDTO>> getAllFlights() {
        List<FlightDTO> flights = flightService.getAllFlights()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/{flightNumber}")
    @Operation(summary = "Get flight by flight number")
    public ResponseEntity<FlightDTO> getFlightByNumber(@PathVariable String flightNumber) {
        Flight flight = flightService.getFlightByNumber(flightNumber);
        return ResponseEntity.ok(convertToDTO(flight));
    }

    @PostMapping
    @Operation(summary = "Create a new flight")
    public ResponseEntity<FlightDTO> createFlight(@Valid @RequestBody Flight flight) {
        Flight createdFlight = flightService.createFlight(flight);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(createdFlight));
    }

    @PostMapping("/search")
    @Operation(summary = "Search flights by origin, destination, and travel date")
    public ResponseEntity<List<FlightDTO>> searchFlights(@Valid @RequestBody FlightSearchRequest searchRequest) {
        List<FlightDTO> flights = flightService.searchFlights(searchRequest)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(flights);
    }

    // --- Helper method to map Entity -> DTO ---
    private FlightDTO convertToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setOrigin(flight.getOrigin());
        dto.setDestination(flight.getDestination());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setArrivalTime(flight.getArrivalTime());
        dto.setAvailableSeats(flight.getAvailableSeats());
        dto.setTotalSeats(flight.getTotalSeats());
        dto.setStatus(flight.getStatus() != null ? flight.getStatus().name() : null);
        return dto;
    }
}