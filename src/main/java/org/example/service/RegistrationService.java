package org.example.service;

import org.example.domain.Registration;
import org.example.domain.RegistrationStatus;
import org.example.dto.request.RegistrationRequest;
import org.example.dto.response.RegistrationResponse;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public RegistrationService(RegistrationRepository registrationRepository, StudentService studentService,
                               CourseService courseService) {
        this.registrationRepository = registrationRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<RegistrationResponse> findAll() {
        return toResponses(registrationRepository.findAll());
    }

    public List<RegistrationResponse> findAll(Long studentId, Long courseId) {
        return registrationRepository.findAll().stream()
                .filter(registration -> studentId == null || registration.getStudentId().equals(studentId))
                .filter(registration -> courseId == null || registration.getCourseId().equals(courseId))
                .map(RegistrationResponse::from)
                .toList();
    }

    public RegistrationResponse findById(Long id) {
        return registrationRepository.findById(id)
                .map(RegistrationResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Registration", id));
    }

    public RegistrationResponse create(RegistrationRequest request) {
        ensureStudentAndCourseExist(request.studentId(), request.courseId());
        ensureNotAlreadyEnrolled(request.studentId(), request.courseId(), null);
        return RegistrationResponse.from(registrationRepository.save(toEntity(request)));
    }

    public RegistrationResponse update(Long id, RegistrationRequest request) {
        ensureExists(id);
        ensureStudentAndCourseExist(request.studentId(), request.courseId());
        ensureNotAlreadyEnrolled(request.studentId(), request.courseId(), id);
        return registrationRepository.update(id, toEntity(request))
                .map(RegistrationResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Registration", id));
    }

    public void delete(Long id) {
        if (!registrationRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Registration", id);
        }
    }

    private Registration toEntity(RegistrationRequest request) {
        return new Registration(null, request.studentId(), request.courseId(),
                request.registrationDate(), RegistrationStatus.valueOf(request.status()));
    }

    private List<RegistrationResponse> toResponses(List<Registration> registrations) {
        return registrations.stream().map(RegistrationResponse::from).toList();
    }

    private void ensureExists(Long id) {
        if (registrationRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Registration", id);
        }
    }

    private void ensureStudentAndCourseExist(Long studentId, Long courseId) {
        if (!studentService.existsById(studentId)) {
            throw new ResourceNotFoundException("Student", studentId);
        }
        if (!courseService.existsById(courseId)) {
            throw new ResourceNotFoundException("Course", courseId);
        }
    }

    private void ensureNotAlreadyEnrolled(Long studentId, Long courseId, Long currentId) {
        registrationRepository.findByStudentIdAndCourseId(studentId, courseId)
                .filter(existing -> !existing.getId().equals(currentId))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("Student " + studentId
                            + " is already enrolled in course " + courseId
                            + " (registration " + existing.getId() + ")");
                });
    }
}
