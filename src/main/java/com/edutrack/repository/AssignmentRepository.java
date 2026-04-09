package com.edutrack.repository;

import com.edutrack.model.Assignment;
import com.edutrack.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByCourse(Course course);
    List<Assignment> findByStatus(Assignment.Status status);
    List<Assignment> findByCourseAndStatus(Course course, Assignment.Status status);
    long countByCourse(Course course);
}
