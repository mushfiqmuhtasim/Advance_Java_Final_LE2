package org.example.repository;

import org.example.domain.Registration;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class RegistrationRepository {

    private final Map<Long, Registration> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Registration> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Registration::getId))
                .toList();
    }

    public Optional<Registration> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Registration save(Registration registration) {
        registration.setId(sequence.incrementAndGet());
        store.put(registration.getId(), registration);
        return registration;
    }

    public Optional<Registration> update(Long id, Registration registration) {
        registration.setId(id);
        return Optional.ofNullable(store.computeIfPresent(id, (key, existing) -> registration));
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public List<Registration> findByStudentId(Long studentId) {
        return findAll().stream()
                .filter(registration -> registration.getStudentId().equals(studentId))
                .toList();
    }

    public List<Registration> findByCourseId(Long courseId) {
        return findAll().stream()
                .filter(registration -> registration.getCourseId().equals(courseId))
                .toList();
    }

    public Optional<Registration> findByStudentIdAndCourseId(Long studentId, Long courseId) {
        return store.values().stream()
                .filter(registration -> registration.getStudentId().equals(studentId)
                        && registration.getCourseId().equals(courseId))
                .findFirst();
    }

    public void deleteByStudentId(Long studentId) {
        store.values().removeIf(registration -> registration.getStudentId().equals(studentId));
    }

    public void deleteByCourseId(Long courseId) {
        store.values().removeIf(registration -> registration.getCourseId().equals(courseId));
    }
}
