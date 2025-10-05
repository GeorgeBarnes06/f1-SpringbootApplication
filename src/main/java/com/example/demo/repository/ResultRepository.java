package com.example.demo.repository;

import com.example.demo.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.race " +
            "JOIN FETCH r.driver " +
            "JOIN FETCH r.constructor " +
            "WHERE r.race.raceId = :raceId " +
            "ORDER BY r.position ASC")
    List<Result> findByRaceIdWithDetails(@Param("raceId") Long raceId);

    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.race " +
            "JOIN FETCH r.driver " +
            "JOIN FETCH r.constructor " +
            "WHERE r.race.year = :year AND r.position = 1 " +
            "ORDER BY r.race.round ASC")
    List<Result> findWinnersByYear(@Param("year") Integer year);

    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.race " +
            "JOIN FETCH r.driver " +
            "JOIN FETCH r.constructor " +
            "WHERE r.race.year = :year AND r.race.name LIKE %:raceName% AND r.position = 1")
    Result findWinnerByYearAndRace(@Param("year") Integer year, @Param("raceName") String raceName);

    @Query("SELECT r FROM Result r " +
            "JOIN FETCH r.driver " +
            "WHERE r.race.year = :year " +
            "ORDER BY r.points DESC")
    List<Result> findResultsByYear(@Param("year") Integer year);
}