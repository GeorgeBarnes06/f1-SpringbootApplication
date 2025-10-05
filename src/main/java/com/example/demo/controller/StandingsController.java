package com.example.demo.controller;

import com.example.demo.dto.DriverStandingsDTO;
import com.example.demo.service.StandingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/standings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class StandingsController {
    private final StandingsService standingsService;

    @GetMapping("/drivers/{year}")
    public ResponseEntity<List<DriverStandingsDTO>> getDriverStandings(@PathVariable Integer year) {
        return ResponseEntity.ok(standingsService.getDriverStandings(year));
    }
}