package com.edutrack.service;

import com.edutrack.dto.GradeRequest;
import com.edutrack.model.Assignment;
import com.edutrack.model.Course;
import com.edutrack.model.Submission;
import com.edutrack.model.User;
import com.edutrack.repository.AssignmentRepository;
import com.edutrack.repository.CourseRepository;
import com.edutrack.repository.SubmissionRepository;
import com.edutrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Assignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + id));
    }

    public Assignment createAssignment(Long courseId, String title, String description, LocalDate dueDate) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Assignment assignment = Assignment.builder()
                .title(title)
                .description(description)
                .course(course)
                .dueDate(dueDate)
                .status(Assignment.Status.PENDING)
                .build();

        return assignmentRepository.save(assignment);
    }

    public Assignment updateAssignment(Long id, String title, String description, LocalDate dueDate) {
        Assignment assignment = getAssignmentById(id);
        if (title != null) assignment.setTitle(title);
        if (description != null) assignment.setDescription(description);
        if (dueDate != null) assignment.setDueDate(dueDate);
        return assignmentRepository.save(assignment);
    }

    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }

    public Submission submitAssignment(Long assignmentId, Long studentId, String content) {
        Assignment assignment = getAssignmentById(assignmentId);
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Submission submission = Submission.builder()
                .assignment(assignment)
                .student(student)
                .content(content)
                .status(Submission.Status.SUBMITTED)
                .build();

        assignment.setStatus(Assignment.Status.SUBMITTED);
        assignmentRepository.save(assignment);

        return submissionRepository.save(submission);
    }

    public Submission gradeSubmission(Long submissionId, GradeRequest request) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        submission.setScore(request.getScore());
        submission.setFeedback(request.getFeedback());
        submission.setStatus(Submission.Status.GRADED);

        Assignment assignment = submission.getAssignment();
        assignment.setStatus(Assignment.Status.GRADED);
        assignmentRepository.save(assignment);

        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByAssignment(Long assignmentId) {
        Assignment assignment = getAssignmentById(assignmentId);
        return submissionRepository.findByAssignment(assignment);
    }

    public List<Assignment> getAssignmentsByStatus(Assignment.Status status) {
        return assignmentRepository.findByStatus(status);
    }
}
