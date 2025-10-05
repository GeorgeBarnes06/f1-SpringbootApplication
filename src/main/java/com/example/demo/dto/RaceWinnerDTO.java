package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaceWinnerDTO {
    private String raceName;
    private Integer year;
    private Integer round;
    private LocalDate raceDate;
    private String driverName;
    private String driverCode;
    private String constructorName;
    private String nationality;
    private Double points;
    private String time;
}