package com.api.flight.controller;

import com.api.flight.dto.ReservationDTO;
import com.api.flight.dto.ReservationRequest;
import com.api.flight.model.Reservation;
import com.api.flight.service.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    @Operation(summary = "Get all reservations")
    public ResponseEntity<List<ReservationDTO>> getAllReservations() {
        List<ReservationDTO> reservations = reservationService.getAllReservations()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get reservation by ID")
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable Long id) {
        Reservation reservation = reservationService.getReservationById(id);
        return ResponseEntity.ok(convertToDTO(reservation));
    }

    @PostMapping
    @Operation(summary = "Create a new reservation")
    public ResponseEntity<ReservationDTO> createReservation(@Valid @RequestBody ReservationRequest request) {
        Reservation reservation = reservationService.createReservation(request);
        return new ResponseEntity<>(convertToDTO(reservation), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancel reservation by ID")
    public ResponseEntity<String> cancelReservation(@PathVariable Long id) {
        boolean cancelled = reservationService.cancelReservation(id);
        if (!cancelled) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Reservation already cancelled or not found");
        }
        return ResponseEntity.ok("Reservation cancelled successfully");
    }

    private ReservationDTO convertToDTO(Reservation r) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(r.getId());
        dto.setFlightNumber(r.getFlight().getFlightNumber());
        dto.setPassengerId(r.getPassenger().getId());
        dto.setSeatsBooked(r.getSeatsBooked());
        dto.setBookingTime(r.getBookingTime());
        dto.setStatus(r.getStatus());
        return dto;
    }
}
