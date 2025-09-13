package com.api.flight.dto;

import com.api.flight.model.Flight.FlightStatus;
import com.api.flight.model.Reservation;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FlightDTO {

    @Schema(description = "Flight number", example = "AI101")
    private String flightNumber;

    @Schema(description = "Origin city/airport", example = "Bangalore")
    private String origin;

    @Schema(description = "Destination city/airport", example = "Mumbai")
    private String destination;

    @Schema(description = "Departure date and time", example = "2025-09-20 10:30:00")
    private LocalDateTime departureTime;

    @Schema(description = "Arrival date and time", example = "2025-09-20 13:30:00")
    private LocalDateTime arrivalTime;

    @Schema(description = "Available seats", example = "120")
    private int availableSeats;

    @Schema(description = "Total seats", example = "150")
    private int totalSeats;

    @Schema(description = "Flight status", example = "SCHEDULED")
    private String status;

}