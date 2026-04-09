package com.edutrack.controller;

import com.edutrack.dto.GradeRequest;
import com.edutrack.model.Assignment;
import com.edutrack.model.Submission;
import com.edutrack.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // GET /api/assignments
    @GetMapping
    public ResponseEntity<List<Assignment>> getAllAssignments() {
        return ResponseEntity.ok(assignmentService.getAllAssignments());
    }

    // GET /api/assignments/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getAssignmentById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(assignmentService.getAssignmentById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/assignments
    @PostMapping
    public ResponseEntity<?> createAssignment(@RequestBody Map<String, Object> body) {
        try {
            Long courseId = Long.valueOf(body.get("courseId").toString());
            String title = body.get("title").toString();
            String description = body.get("description") != null ? body.get("description").toString() : "";
            LocalDate dueDate = body.get("dueDate") != null
                    ? LocalDate.parse(body.get("dueDate").toString())
                    : null;
            return ResponseEntity.ok(assignmentService.createAssignment(courseId, title, description, dueDate));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // PUT /api/assignments/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        try {
            String title = body.get("title") != null ? body.get("title").toString() : null;
            String description = body.get("description") != null ? body.get("description").toString() : null;
            LocalDate dueDate = body.get("dueDate") != null
                    ? LocalDate.parse(body.get("dueDate").toString())
                    : null;
            return ResponseEntity.ok(assignmentService.updateAssignment(id, title, description, dueDate));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // DELETE /api/assignments/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable Long id) {
        try {
            assignmentService.deleteAssignment(id);
            return ResponseEntity.ok(Map.of("message", "Assignment deleted!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/assignments/{id}/submit
    @PostMapping("/{id}/submit")
    public ResponseEntity<?> submitAssignment(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        try {
            Long studentId = Long.valueOf(body.get("studentId").toString());
            String content = body.get("content").toString();
            return ResponseEntity.ok(assignmentService.submitAssignment(id, studentId, content));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // PUT /api/assignments/submissions/{id}/grade
    @PutMapping("/submissions/{id}/grade")
    public ResponseEntity<?> gradeSubmission(@PathVariable Long id, @RequestBody GradeRequest request) {
        try {
            return ResponseEntity.ok(assignmentService.gradeSubmission(id, request));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET /api/assignments/{id}/submissions
    @GetMapping("/{id}/submissions")
    public ResponseEntity<List<Submission>> getSubmissions(@PathVariable Long id) {
        return ResponseEntity.ok(assignmentService.getSubmissionsByAssignment(id));
    }

    // GET /api/assignments/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Assignment>> getByStatus(@PathVariable Assignment.Status status) {
        return ResponseEntity.ok(assignmentService.getAssignmentsByStatus(status));
    }
}
