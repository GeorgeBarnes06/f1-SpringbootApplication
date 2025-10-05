package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverStandingsDTO {
    private Long driverId;
    private String driverName;
    private String driverCode;
    private String nationality;
    private Double totalPoints;
    private Integer wins;
    private Integer podiums;
}