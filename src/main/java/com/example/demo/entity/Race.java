package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "races")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Race {
    @Id
    @Column(name = "race_id")
    private Integer raceId;

    private Integer year;
    private Integer round;

    @Column(name = "circuit_id")
    private Integer circuitId;

    private String name;
    private LocalDate date;
    private LocalTime time;
    private String url;

}