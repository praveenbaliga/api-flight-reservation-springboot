package com.api.flight.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PassengerDTO {

    @Schema(description = "Passenger ID", example = "123")
    private Long id;

    @Schema(description = "Passenger name", example = "John Doe")
    private String name;

    @Schema(description = "Passenger email", example = "john@example.com")
    private String email;

    @Schema(description = "Passenger phone number", example = "9876543210")
    private String phone;

    @Schema(description = "Date and time passenger was created", example = "2025-09-13 12:30:00")
    private LocalDateTime createdAt;
}
