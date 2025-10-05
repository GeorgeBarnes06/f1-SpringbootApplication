package com.example.demo.repository;

import com.example.demo.entity.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RaceRepository extends JpaRepository<Race, Long> {
    List<Race> findByYearOrderByRoundAsc(Integer year);
    List<Race> findByNameContainingIgnoreCase(String name);
}