package org.example.dto.response;

import org.example.domain.Student;

public record StudentResponse(Long id, String name, String email, String phone, String department) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(),
                student.getPhone(), student.getDepartment());
    }
}
