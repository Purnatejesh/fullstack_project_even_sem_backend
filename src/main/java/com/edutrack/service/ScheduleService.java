package com.edutrack.service;

import com.edutrack.model.Course;
import com.edutrack.model.Schedule;
import com.edutrack.repository.CourseRepository;
import com.edutrack.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public List<Schedule> getSchedulesForWeek(LocalDateTime weekStart, LocalDateTime weekEnd) {
        return scheduleRepository.findByClassDateTimeBetween(weekStart, weekEnd);
    }

    public Schedule createSchedule(Long courseId, LocalDateTime classDateTime,
                                   Integer durationMinutes, String meetingLink) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Schedule schedule = Schedule.builder()
                .course(course)
                .classDateTime(classDateTime)
                .durationMinutes(durationMinutes != null ? durationMinutes : 60)
                .meetingLink(meetingLink)
                .build();

        return scheduleRepository.save(schedule);
    }

    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }
}
