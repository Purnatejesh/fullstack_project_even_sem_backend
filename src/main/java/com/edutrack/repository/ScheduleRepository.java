package com.edutrack.repository;

import com.edutrack.model.Schedule;
import com.edutrack.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByCourse(Course course);
    List<Schedule> findByClassDateTimeBetween(LocalDateTime start, LocalDateTime end);
}
