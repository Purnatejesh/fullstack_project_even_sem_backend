package com.edutrack.service;

import com.edutrack.model.User;
import com.edutrack.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalStudents = userRepository.findByRole(User.Role.STUDENT).size();
        long totalCourses = courseRepository.count();
        long pendingAssignments = assignmentRepository
                .findByStatus(com.edutrack.model.Assignment.Status.PENDING).size();
        long totalEnrollments = enrollmentRepository.count();

        stats.put("totalStudents", totalStudents);
        stats.put("activeCourses", totalCourses);
        stats.put("assignmentsDue", pendingAssignments);
        stats.put("totalEnrollments", totalEnrollments);

        // Completion rate (graded / total submissions * 100)
        long totalSubmissions = submissionRepository.count();
        long gradedSubmissions = submissionRepository
                .findAll()
                .stream()
                .filter(s -> s.getStatus() == com.edutrack.model.Submission.Status.GRADED)
                .count();

        double completionRate = totalSubmissions > 0
                ? (double) gradedSubmissions / totalSubmissions * 100
                : 0;

        stats.put("completionRate", Math.round(completionRate));

        return stats;
    }
}
