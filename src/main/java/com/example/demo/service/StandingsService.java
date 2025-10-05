package com.example.demo.service;

import com.example.demo.dto.DriverStandingsDTO;
import com.example.demo.entity.Result;
import com.example.demo.repository.ResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StandingsService {
    private final ResultRepository resultRepository;

    public List<DriverStandingsDTO> getDriverStandings(Integer year) {
        List<Result> results = resultRepository.findResultsByYear(year);

        Map<Long, DriverStandingsDTO> standingsMap = new HashMap<>();

        for (Result r : results) {
            Long driverId = r.getDriver().getDriverId();

            standingsMap.putIfAbsent(driverId, new DriverStandingsDTO(
                    driverId,
                    r.getDriver().getForename() + " " + r.getDriver().getSurname(),
                    r.getDriver().getCode(),
                    r.getDriver().getNationality(),
                    0.0,
                    0,
                    0
            ));

            DriverStandingsDTO standings = standingsMap.get(driverId);
            standings.setTotalPoints(standings.getTotalPoints() + (r.getPoints() != null ? r.getPoints() : 0));

            if (r.getPosition() != null && r.getPosition() == 1) {
                standings.setWins(standings.getWins() + 1);
            }
            if (r.getPosition() != null && r.getPosition() <= 3) {
                standings.setPodiums(standings.getPodiums() + 1);
            }
        }

        return standingsMap.values().stream()
                .sorted(Comparator.comparingDouble(DriverStandingsDTO::getTotalPoints).reversed())
                .collect(Collectors.toList());
    }
}