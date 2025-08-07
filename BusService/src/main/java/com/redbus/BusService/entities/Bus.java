package com.redbus.BusService.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "redbus_busservice")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq")
    @SequenceGenerator(name = "seq",sequenceName = "seq",allocationSize = 1)
    private int id;
    private String busId;
    private String busName;
    private String busType;

    private String source;
    private String destination;

    private int totalSeats;
    private double fare;

    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

}
