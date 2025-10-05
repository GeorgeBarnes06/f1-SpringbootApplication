package com.example.demo.service;

import com.example.demo.entity.Race;
import com.example.demo.repository.RaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RaceService {
    private final RaceRepository raceRepository;

    public List<Race> getAllRaces() {
        return raceRepository.findAll();
    }

    public Optional<Race> getRaceById(Long id) {
        return raceRepository.findById(id);
    }

    public List<Race> getRacesByYear(Integer year) {
        return raceRepository.findByYearOrderByRoundAsc(year);
    }

    public List<Race> searchRacesByName(String name) {
        return raceRepository.findByNameContainingIgnoreCase(name);
    }
}