package com.api.flight.service;

import com.api.flight.dto.ReservationRequest;
import com.api.flight.exception.NoSeatsAvailableException;
import com.api.flight.exception.ResourceNotFoundException;
import com.api.flight.model.Flight;
import com.api.flight.model.Passenger;
import com.api.flight.model.Reservation;
import com.api.flight.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final FlightService flightService;
    private final PassengerService passengerService;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
    }

    @Transactional
    public Reservation createReservation(ReservationRequest request) {
        Flight flight = flightService.getFlightById(request.getFlightId());
        Passenger passenger = passengerService.getPassengerById(request.getPassengerId());

        if (flight.getAvailableSeats() < request.getSeatsBooked()) {
            throw new NoSeatsAvailableException("Not enough seats available for flight: " + flight.getFlightNumber());
        }

        Reservation reservation = new Reservation();
        reservation.setFlight(flight);
        reservation.setPassenger(passenger);
        reservation.setSeatsBooked(request.getSeatsBooked());
        reservation.setStatus("CONFIRMED");

        Reservation saved = reservationRepository.save(reservation);

        flightService.updateAvailableSeats(flight.getId(), -request.getSeatsBooked());

        return saved;
    }

    @Transactional
    public boolean cancelReservation(Long id) {
        Reservation reservation = getReservationById(id);
        if ("CANCELLED".equals(reservation.getStatus())) {
            return false;
        }
        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);

        flightService.updateAvailableSeats(reservation.getFlight().getId(), reservation.getSeatsBooked());
        return true;
    }

    public List<Reservation> getReservationsByPassenger(Long passengerId) {
        return reservationRepository.findByPassengerId(passengerId);
    }

    public List<Reservation> getReservationsByFlight(String flightNumber) {
        return reservationRepository.findByFlight_FlightNumber(flightNumber);
    }
}
