package org.example.dto.response;

import org.example.domain.Registration;
import org.example.domain.RegistrationStatus;

import java.time.LocalDate;

public record RegistrationResponse(Long id, Long studentId, Long courseId, LocalDate registrationDate,
                                   RegistrationStatus status) {

    public static RegistrationResponse from(Registration registration) {
        return new RegistrationResponse(registration.getId(), registration.getStudentId(), registration.getCourseId(),
                registration.getRegistrationDate(), registration.getStatus());
    }
}
