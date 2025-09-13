package com.api.flight.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "flight_id", nullable = false)
//    @JsonBackReference
//    private Flight flight;
//
//    @ManyToOne
//    @JoinColumn(name = "passenger_id", nullable = false)
//    @JsonBackReference
//    private Passenger passenger;

    @NotNull
    @Min(1)
    private int seatsBooked;

    private LocalDateTime bookingTime;

    private String status = "CONFIRMED";

    @PrePersist
    public void prePersist() {
        if (this.bookingTime == null) {
            this.bookingTime = LocalDateTime.now();
        }
    }

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    @JsonBackReference("passenger-res")
    private Passenger passenger;

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    @JsonBackReference("flight-res")
    private Flight flight;
}