package com.example.demo.controller;

import com.example.demo.dto.RaceResultDTO;
import com.example.demo.dto.RaceWinnerDTO;
import com.example.demo.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ResultController {
    private final ResultService resultService;

    @GetMapping("/race/{raceId}")
    public ResponseEntity<List<RaceResultDTO>> getRaceResults(@PathVariable Long raceId) {
        return ResponseEntity.ok(resultService.getRaceResults(raceId));
    }

    @GetMapping("/winners/year/{year}")
    public ResponseEntity<List<RaceWinnerDTO>> getWinnersByYear(@PathVariable Integer year) {
        return ResponseEntity.ok(resultService.getWinnersByYear(year));
    }

    @GetMapping("/winner")
    public ResponseEntity<RaceWinnerDTO> getWinnerByYearAndRace(
            @RequestParam Integer year,
            @RequestParam String raceName) {
        RaceWinnerDTO winner = resultService.getWinnerByYearAndRace(year, raceName);
        return winner != null ? ResponseEntity.ok(winner) : ResponseEntity.notFound().build();
    }
}