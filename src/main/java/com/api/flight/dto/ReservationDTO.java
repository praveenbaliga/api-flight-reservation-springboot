package com.api.flight.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationDTO {

    @Schema(description = "Reservation ID", example = "101")
    private Long id;

    @Schema(description = "Flight number", example = "AI101")
    private String flightNumber;

    @Schema(description = "Passenger ID", example = "123")
    private Long passengerId;

    @Schema(description = "Seats booked", example = "2")
    private int seatsBooked;

    @Schema(description = "Booking time", example = "2025-09-13 13:00:00")
    private LocalDateTime bookingTime;

    @Schema(description = "Reservation status", example = "CONFIRMED")
    private String status;
}
