
package com.codealpha.fitnesstracker.repository;

import com.codealpha.fitnesstracker.FitnessActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

public interface FitnessActivityRepository extends JpaRepository<FitnessActivity, Long> {

    Optional<FitnessActivity> findByActivityDate(LocalDate activityDate);

    List<FitnessActivity> findAllByOrderByActivityDateDesc();

    List<FitnessActivity> findByActivityDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );
}
