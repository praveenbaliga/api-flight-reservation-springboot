package com.api.flight.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class FlightSearchRequest {

    @NotBlank(message = "Origin is required")
    @Schema(description = "Origin city/airport code", example = "Bangalore")
    private String origin;

    @NotBlank(message = "Destination is required")
    @Schema(description = "Destination city/airport code", example = "Mumbai")
    private String destination;

    @NotNull(message = "Travel date is required")
    @Schema(description = "Date of travel", example = "2025-09-20")
    private LocalDate travelDate;
}
