package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaceResultDTO {
    private Integer position;
    private String driverName;
    private String driverCode;
    private String constructorName;
    private Integer grid;
    private Double points;
    private String status;
    private String time;
    private String fastestLap;
}