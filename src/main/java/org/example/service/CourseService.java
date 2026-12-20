package org.example.service;

import org.example.domain.Course;
import org.example.dto.request.CourseRequest;
import org.example.dto.response.CourseResponse;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.CourseRepository;
import org.example.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final RegistrationRepository registrationRepository;

    public CourseService(CourseRepository courseRepository, RegistrationRepository registrationRepository) {
        this.courseRepository = courseRepository;
        this.registrationRepository = registrationRepository;
    }

    public List<CourseResponse> findAll() {
        return courseRepository.findAll().stream().map(CourseResponse::from).toList();
    }

    public CourseResponse findById(Long id) {
        return courseRepository.findById(id)
                .map(CourseResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }

    public boolean existsById(Long id) {
        return courseRepository.existsById(id);
    }

    public CourseResponse create(CourseRequest request) {
        ensureCourseCodeAvailable(request.courseCode(), null);
        return CourseResponse.from(courseRepository.save(toEntity(request)));
    }

    public CourseResponse update(Long id, CourseRequest request) {
        ensureExists(id);
        ensureCourseCodeAvailable(request.courseCode(), id);
        return courseRepository.update(id, toEntity(request))
                .map(CourseResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }

    public void delete(Long id) {
        ensureExists(id);
        registrationRepository.deleteByCourseId(id);
        courseRepository.deleteById(id);
    }

    private Course toEntity(CourseRequest request) {
        return new Course(null, request.courseCode(), request.courseName().trim(),
                request.credit(), request.semester());
    }

    private void ensureExists(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course", id);
        }
    }

    private void ensureCourseCodeAvailable(String courseCode, Long currentId) {
        courseRepository.findByCourseCode(courseCode)
                .filter(existing -> !existing.getId().equals(currentId))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("A course with code " + courseCode + " already exists");
                });
    }
}
