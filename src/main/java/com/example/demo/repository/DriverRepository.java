package com.example.demo.repository;

import com.example.demo.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByDriverRef(String driverRef);
    List<Driver> findByNationality(String nationality);
    List<Driver> findBySurnameContainingIgnoreCase(String surname);
}