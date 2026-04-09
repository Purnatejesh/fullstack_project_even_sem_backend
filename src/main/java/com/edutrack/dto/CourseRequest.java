package com.edutrack.dto;

import com.edutrack.model.Course;
import lombok.Data;

@Data
public class CourseRequest {
    private String title;
    private String subject;
    private String description;
    private Integer lessonCount;
    private Course.Status status;
}
