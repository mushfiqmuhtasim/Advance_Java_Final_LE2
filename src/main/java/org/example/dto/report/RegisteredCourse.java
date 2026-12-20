package org.example.dto.report;

import org.example.domain.RegistrationStatus;
import org.example.dto.response.CourseResponse;

import java.time.LocalDate;

public record RegisteredCourse(Long registrationId, LocalDate registrationDate, RegistrationStatus status,
                               CourseResponse course) {
}
