package com.example.demo.service;

import com.example.demo.dto.RaceResultDTO;
import com.example.demo.dto.RaceWinnerDTO;
import com.example.demo.entity.Result;
import com.example.demo.repository.ResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResultService {
    private final ResultRepository resultRepository;

    public List<RaceResultDTO> getRaceResults(Long raceId) {
        List<Result> results = resultRepository.findByRaceIdWithDetails(raceId);
        return results.stream()
                .map(r -> new RaceResultDTO(
                        r.getPosition(),
                        r.getDriver().getForename() + " " + r.getDriver().getSurname(),
                        r.getDriver().getCode(),
                        r.getConstructor().getName(),
                        r.getGrid(),
                        r.getPoints(),
                        r.getPositionText(),
                        r.getTime(),
                        r.getFastestLapTime()
                ))
                .collect(Collectors.toList());
    }

    public List<RaceWinnerDTO> getWinnersByYear(Integer year) {
        List<Result> winners = resultRepository.findWinnersByYear(year);
        return winners.stream()
                .map(w -> new RaceWinnerDTO(
                        w.getRace().getName(),
                        w.getRace().getYear(),
                        w.getRace().getRound(),
                        w.getRace().getDate(),
                        w.getDriver().getForename() + " " + w.getDriver().getSurname(),
                        w.getDriver().getCode(),
                        w.getConstructor().getName(),
                        w.getDriver().getNationality(),
                        w.getPoints(),
                        w.getTime()
                ))
                .collect(Collectors.toList());
    }

    public RaceWinnerDTO getWinnerByYearAndRace(Integer year, String raceName) {
        Result winner = resultRepository.findWinnerByYearAndRace(year, raceName);
        if (winner == null) return null;

        return new RaceWinnerDTO(
                winner.getRace().getName(),
                winner.getRace().getYear(),
                winner.getRace().getRound(),
                winner.getRace().getDate(),
                winner.getDriver().getForename() + " " + winner.getDriver().getSurname(),
                winner.getDriver().getCode(),
                winner.getConstructor().getName(),
                winner.getDriver().getNationality(),
                winner.getPoints(),
                winner.getTime()
        );
    }
}