package com.edutrack.repository;

import com.edutrack.model.Course;
import com.edutrack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(User teacher);
    List<Course> findByStatus(Course.Status status);
    List<Course> findByTeacherAndStatus(User teacher, Course.Status status);
}
