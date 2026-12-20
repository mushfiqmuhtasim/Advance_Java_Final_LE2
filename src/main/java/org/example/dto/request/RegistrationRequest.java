package org.example.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record RegistrationRequest(
        @NotNull(message = "Student id is required")
        @Min(value = 1, message = "Student id must be a positive number")
        Long studentId,

        @NotNull(message = "Course id is required")
        @Min(value = 1, message = "Course id must be a positive number")
        Long courseId,

        @NotNull(message = "Registration date is required")
        @PastOrPresent(message = "Registration date cannot be in the future")
        LocalDate registrationDate,

        @NotBlank(message = "Status is required")
        @Pattern(regexp = "^(REGISTERED|DROPPED|COMPLETED)$", message = "Status must be REGISTERED, DROPPED or COMPLETED")
        String status
) {
}
