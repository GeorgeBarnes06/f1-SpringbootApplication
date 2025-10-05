package com.example.demo.controller;

import com.example.demo.entity.Race;
import com.example.demo.service.RaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/races")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class RaceController {
    private final RaceService raceService;

    @GetMapping
    public ResponseEntity<List<Race>> getAllRaces() {
        return ResponseEntity.ok(raceService.getAllRaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Race> getRaceById(@PathVariable Long id) {
        return raceService.getRaceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/year/{year}")
    public ResponseEntity<List<Race>> getRacesByYear(@PathVariable Integer year) {
        return ResponseEntity.ok(raceService.getRacesByYear(year));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Race>> searchRaces(@RequestParam String name) {
        return ResponseEntity.ok(raceService.searchRacesByName(name));
    }
}