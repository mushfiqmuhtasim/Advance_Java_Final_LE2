package org.example.controller;

import jakarta.validation.constraints.Positive;
import org.example.dto.report.CourseRegistrationReport;
import org.example.dto.report.StudentCourseReport;
import org.example.service.ReportService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/course-registrations")
    public List<CourseRegistrationReport> courseRegistrationReport() {
        return reportService.courseRegistrationReport();
    }

    @GetMapping("/students/{studentId}/courses")
    public StudentCourseReport studentCourseReport(
            @PathVariable @Positive(message = "studentId must be a positive number") Long studentId) {
        return reportService.studentCourseReport(studentId);
    }
}
