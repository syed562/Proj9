package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByFlightId(Integer flightId);

    Optional<Seat> findByFlightIdAndSeatNo(Integer flightId, String seatNo);
}
