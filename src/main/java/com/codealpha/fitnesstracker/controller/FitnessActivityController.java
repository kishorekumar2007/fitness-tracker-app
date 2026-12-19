
package com.codealpha.fitnesstracker.controller;

import com.codealpha.fitnesstracker.FitnessActivity;
import com.codealpha.fitnesstracker.repository.FitnessActivityRepository;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.nio.charset.StandardCharsets;

@Controller
public class FitnessActivityController {

    private final FitnessActivityRepository repository;

    public FitnessActivityController(FitnessActivityRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/api/activity")
    @ResponseBody
    public FitnessActivity saveActivity(@RequestBody FitnessActivity activity) {

        LocalDate today = LocalDate.now();

        FitnessActivity dailyActivity = repository.findByActivityDate(today)
                .orElseGet(FitnessActivity::new);

        dailyActivity.setActivityDate(today);
        dailyActivity.setSteps(activity.getSteps());
        dailyActivity.setCalories(activity.getCalories());
        dailyActivity.setWorkoutMinutes(activity.getWorkoutMinutes());

        return repository.save(dailyActivity);
    }

    @GetMapping("/api/activity/today")
    @ResponseBody
    public FitnessActivity getTodayActivity() {

        LocalDate today = LocalDate.now();

        return repository.findByActivityDate(today)
                .orElseGet(() -> {
                    FitnessActivity activity = new FitnessActivity();
                    activity.setActivityDate(today);
                    return activity;
                });
    }

    @GetMapping("/api/activity/history")
    @ResponseBody
    public List<FitnessActivity> getActivityHistory() {
        return repository.findAllByOrderByActivityDateDesc();
    }

    @GetMapping("/api/activity/monthly")
    @ResponseBody
    public List<FitnessActivity> getMonthlyActivity(
            @RequestParam int year,
            @RequestParam int month) {

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(
                startDate.lengthOfMonth()
        );

        return repository.findByActivityDateBetween(startDate, endDate);
    }

    // Export all fitness history to CSV
    @GetMapping("/api/activity/export")
    public ResponseEntity<byte[]> exportAllActivities() {

        List<FitnessActivity> activities =
                repository.findAllByOrderByActivityDateDesc();

        StringBuilder csv = new StringBuilder();

        csv.append("Date,Steps,Calories,Workout Minutes\n");

        for (FitnessActivity activity : activities) {
            csv.append(activity.getActivityDate()).append(",")
               .append(activity.getSteps()).append(",")
               .append(activity.getCalories()).append(",")
               .append(activity.getWorkoutMinutes()).append("\n");
        }

        return createCsvResponse(csv.toString(), "fitness-history.csv");
    }

    // Export selected month's fitness report to CSV
    @GetMapping("/api/activity/export/monthly")
    public ResponseEntity<byte[]> exportMonthlyActivities(
            @RequestParam int year,
            @RequestParam int month) {

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(
                startDate.lengthOfMonth()
        );

        List<FitnessActivity> activities =
                repository.findByActivityDateBetween(startDate, endDate);

        StringBuilder csv = new StringBuilder();

        csv.append("Date,Steps,Calories,Workout Minutes\n");

        for (FitnessActivity activity : activities) {
            csv.append(activity.getActivityDate()).append(",")
               .append(activity.getSteps()).append(",")
               .append(activity.getCalories()).append(",")
               .append(activity.getWorkoutMinutes()).append("\n");
        }

        String filename = "fitness-report-" + year + "-"
                + String.format("%02d", month) + ".csv";

        return createCsvResponse(csv.toString(), filename);
    }

    private ResponseEntity<byte[]> createCsvResponse(
            String csvContent, String filename) {

        byte[] data = ("\uFEFF" + csvContent)
                .getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(data);
    }

    @DeleteMapping("/api/activity/{id}")
    @ResponseBody
    public String deleteActivity(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return "Activity not found";
        }

        repository.deleteById(id);

        return "Activity deleted successfully";
    }
}
