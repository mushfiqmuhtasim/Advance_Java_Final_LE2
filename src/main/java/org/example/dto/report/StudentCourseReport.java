package org.example.dto.report;

import org.example.dto.response.StudentResponse;

import java.util.List;

public record StudentCourseReport(StudentResponse student, int totalRegistrations, int activeRegistrations,
                                  int activeCredits, List<RegisteredCourse> courses) {
}
