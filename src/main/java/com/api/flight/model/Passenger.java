package com.api.flight.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "passengers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

//    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
//    @JsonManagedReference
//    private List<Reservation> reservations;

    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
    @JsonManagedReference("passenger-res")
    private List<Reservation> reservations;
}