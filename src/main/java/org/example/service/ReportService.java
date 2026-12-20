package org.example.service;

import org.example.domain.RegistrationStatus;
import org.example.dto.report.CourseRegistrationReport;
import org.example.dto.report.RegisteredCourse;
import org.example.dto.report.StudentCourseReport;
import org.example.dto.response.RegistrationResponse;
import org.example.dto.response.StudentResponse;

import java.util.List;

public class ReportService {

    private final RegistrationService registrationService;
    private final StudentService studentService;
    private final CourseService courseService;

    public ReportService(RegistrationService registrationService, StudentService studentService,
                         CourseService courseService) {
        this.registrationService = registrationService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<CourseRegistrationReport> courseRegistrationReport() {
        return registrationService.findAll().stream()
                .map(registration -> new CourseRegistrationReport(
                        registration.id(),
                        registration.registrationDate(),
                        registration.status(),
                        studentService.findById(registration.studentId()),
                        courseService.findById(registration.courseId())))
                .toList();
    }

    public StudentCourseReport studentCourseReport(Long studentId) {
        StudentResponse student = studentService.findById(studentId);
        List<RegistrationResponse> registrations = registrationService.findAll().stream()
                .filter(registration -> registration.studentId().equals(studentId))
                .toList();
        List<RegisteredCourse> courses = registrations.stream()
                .map(registration -> new RegisteredCourse(
                        registration.id(),
                        registration.registrationDate(),
                        registration.status(),
                        courseService.findById(registration.courseId())))
                .toList();
        List<RegisteredCourse> active = courses.stream()
                .filter(course -> course.status() == RegistrationStatus.REGISTERED)
                .toList();
        int activeCredits = active.stream().mapToInt(course -> course.course().credit()).sum();
        return new StudentCourseReport(student, courses.size(), active.size(), activeCredits, courses);
    }
}
