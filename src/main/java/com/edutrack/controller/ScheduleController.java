package com.edutrack.controller;

import com.edutrack.model.Schedule;
import com.edutrack.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    // GET /api/schedules
    @GetMapping
    public ResponseEntity<List<Schedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.getAllSchedules());
    }

    // GET /api/schedules/week?start=...&end=...
    @GetMapping("/week")
    public ResponseEntity<List<Schedule>> getWeekSchedules(
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(scheduleService.getSchedulesForWeek(
                LocalDateTime.parse(start),
                LocalDateTime.parse(end)
        ));
    }

    // POST /api/schedules
    @PostMapping
    public ResponseEntity<?> createSchedule(@RequestBody Map<String, Object> body) {
        try {
            Long courseId = Long.valueOf(body.get("courseId").toString());
            LocalDateTime classDateTime = LocalDateTime.parse(body.get("classDateTime").toString());
            Integer duration = body.get("durationMinutes") != null
                    ? Integer.valueOf(body.get("durationMinutes").toString()) : 60;
            String meetingLink = body.get("meetingLink") != null ? body.get("meetingLink").toString() : "";

            return ResponseEntity.ok(scheduleService.createSchedule(courseId, classDateTime, duration, meetingLink));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // DELETE /api/schedules/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSchedule(@PathVariable Long id) {
        try {
            scheduleService.deleteSchedule(id);
            return ResponseEntity.ok(Map.of("message", "Schedule deleted!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
