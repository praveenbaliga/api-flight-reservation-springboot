package com.api.flight.controller;

import com.api.flight.dto.PassengerDTO;
import com.api.flight.model.Passenger;
import com.api.flight.service.PassengerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/passengers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PassengerController {

    private final PassengerService passengerService;

    @GetMapping
    @Operation(summary = "Get all passengers")
    public ResponseEntity<List<PassengerDTO>> getAllPassengers() {
        List<PassengerDTO> passengers = passengerService.getAllPassengers()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(passengers);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get passenger by ID")
    public ResponseEntity<PassengerDTO> getPassengerById(@PathVariable Long id) {
        Passenger passenger = passengerService.getPassengerById(id);
        return ResponseEntity.ok(convertToDTO(passenger));
    }

    @PostMapping
    @Operation(summary = "Create a new passenger")
    public ResponseEntity<PassengerDTO> createPassenger(@Valid @RequestBody Passenger passenger) {
        Passenger createdPassenger = passengerService.createPassenger(passenger);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(createdPassenger));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get passenger by email")
    public ResponseEntity<PassengerDTO> getPassengerByEmail(@PathVariable String email) {
        Passenger passenger = passengerService.getPassengerByEmail(email);
        return ResponseEntity.ok(convertToDTO(passenger));
    }

    private PassengerDTO convertToDTO(Passenger passenger) {
        PassengerDTO dto = new PassengerDTO();
        dto.setId(passenger.getId());
        dto.setName(passenger.getName());
        dto.setEmail(passenger.getEmail());
        dto.setPhone(passenger.getPhone());
        dto.setCreatedAt(passenger.getCreatedAt());
        return dto;
    }
}
