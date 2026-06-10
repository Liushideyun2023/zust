package com.medical.controller;

import com.medical.entity.Schedule;
import com.medical.service.ScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public ResponseEntity<List<Schedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getScheduleById(@PathVariable Long id) {
        return scheduleService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Schedule>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(scheduleService.findByDoctor(doctorId));
    }

    @GetMapping("/doctor/{doctorId}/date/{date}")
    public ResponseEntity<List<Schedule>> getByDoctorAndDate(
            @PathVariable Long doctorId, @PathVariable String date) {
        return ResponseEntity.ok(scheduleService.findByDoctorAndDate(doctorId, LocalDate.parse(date)));
    }

    @GetMapping("/doctor/{doctorId}/available/{date}")
    public ResponseEntity<List<Schedule>> getAvailableByDoctorAndDate(
            @PathVariable Long doctorId, @PathVariable String date) {
        return ResponseEntity.ok(scheduleService.findAvailableByDoctorAndDate(doctorId, LocalDate.parse(date)));
    }

    @PostMapping
    public ResponseEntity<Schedule> createSchedule(@RequestBody Schedule schedule) {
        return ResponseEntity.ok(scheduleService.create(schedule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSchedule(@PathVariable Long id, @RequestBody Schedule schedule) {
        return ResponseEntity.ok(scheduleService.update(id, schedule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSchedule(@PathVariable Long id) {
        scheduleService.delete(id);
        return ResponseEntity.ok(Map.of("message", "删除成功"));
    }
}
