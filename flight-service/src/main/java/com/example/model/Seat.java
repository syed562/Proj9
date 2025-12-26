package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Builder;
import lombok.Data;
import lombok.*;

@Entity
@Table(
  name = "seats",
  uniqueConstraints = {
    @UniqueConstraint(columnNames = {"flight_id", "seat_no"})
  }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "flight_id", nullable = false)
    private Integer flightId;

    @Column(name = "seat_no", nullable = false)
    private String seatNo;

    @Column(name = "booked", nullable = false)
    private boolean booked;
}
