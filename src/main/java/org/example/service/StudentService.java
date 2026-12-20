package org.example.service;

import org.example.domain.Student;
import org.example.dto.request.StudentRequest;
import org.example.dto.response.StudentResponse;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.RegistrationRepository;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final RegistrationRepository registrationRepository;

    public StudentService(StudentRepository studentRepository, RegistrationRepository registrationRepository) {
        this.studentRepository = studentRepository;
        this.registrationRepository = registrationRepository;
    }

    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(StudentResponse::from).toList();
    }

    public StudentResponse findById(Long id) {
        return studentRepository.findById(id)
                .map(StudentResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    public StudentResponse create(StudentRequest request) {
        ensureEmailAvailable(request.email(), null);
        return StudentResponse.from(studentRepository.save(toEntity(request)));
    }

    public StudentResponse update(Long id, StudentRequest request) {
        ensureExists(id);
        ensureEmailAvailable(request.email(), id);
        return studentRepository.update(id, toEntity(request))
                .map(StudentResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    public void delete(Long id) {
        ensureExists(id);
        registrationRepository.deleteByStudentId(id);
        studentRepository.deleteById(id);
    }

    private Student toEntity(StudentRequest request) {
        return new Student(null, request.name().trim(), request.email().trim(),
                request.phone(), request.department().trim());
    }

    private void ensureExists(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", id);
        }
    }

    private void ensureEmailAvailable(String email, Long currentId) {
        studentRepository.findByEmail(email.trim())
                .filter(existing -> !existing.getId().equals(currentId))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("A student with email " + email + " already exists");
                });
    }
}
