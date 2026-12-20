package org.example.dto.report;

import org.example.domain.RegistrationStatus;
import org.example.dto.response.CourseResponse;
import org.example.dto.response.StudentResponse;

import java.time.LocalDate;

public record CourseRegistrationReport(Long registrationId, LocalDate registrationDate, RegistrationStatus status,
                                       StudentResponse student, CourseResponse course) {
}
