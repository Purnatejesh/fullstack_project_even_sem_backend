package com.edutrack.service;

import com.edutrack.dto.CourseRequest;
import com.edutrack.model.Course;
import com.edutrack.model.User;
import com.edutrack.repository.CourseRepository;
import com.edutrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getCoursesByTeacher() {
        return courseRepository.findByTeacher(getCurrentUser());
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public Course createCourse(CourseRequest request) {
        Course course = Course.builder()
                .title(request.getTitle())
                .subject(request.getSubject())
                .description(request.getDescription())
                .lessonCount(request.getLessonCount() != null ? request.getLessonCount() : 0)
                .status(request.getStatus() != null ? request.getStatus() : Course.Status.DRAFT)
                .teacher(getCurrentUser())
                .build();
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseRequest request) {
        Course course = getCourseById(id);
        if (request.getTitle() != null) course.setTitle(request.getTitle());
        if (request.getSubject() != null) course.setSubject(request.getSubject());
        if (request.getDescription() != null) course.setDescription(request.getDescription());
        if (request.getLessonCount() != null) course.setLessonCount(request.getLessonCount());
        if (request.getStatus() != null) course.setStatus(request.getStatus());
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public List<Course> getCoursesByStatus(Course.Status status) {
        return courseRepository.findByStatus(status);
    }
}
