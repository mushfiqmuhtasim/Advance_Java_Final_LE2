package org.example.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CourseRequest(
        @NotBlank(message = "Course code is required")
        @Pattern(regexp = "^[A-Z]{2,4}[0-9]{3,4}$", message = "Course code must be 2-4 uppercase letters followed by 3-4 digits, e.g. CSE101")
        String courseCode,

        @NotBlank(message = "Course name is required")
        String courseName,

        @NotNull(message = "Credit is required")
        @Min(value = 1, message = "Credit must be at least 1")
        @Max(value = 6, message = "Credit must be at most 6")
        Integer credit,

        @NotBlank(message = "Semester is required")
        @Pattern(regexp = "^(Spring|Summer|Fall) [0-9]{4}$", message = "Semester must look like 'Spring 2026', 'Summer 2026' or 'Fall 2026'")
        String semester
) {
}
