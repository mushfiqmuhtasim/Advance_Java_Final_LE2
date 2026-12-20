package org.example.repository;

import org.example.domain.Course;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CourseRepository {

    private final Map<Long, Course> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Course> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Course::getId))
                .toList();
    }

    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Course save(Course course) {
        course.setId(sequence.incrementAndGet());
        store.put(course.getId(), course);
        return course;
    }

    public Optional<Course> update(Long id, Course course) {
        course.setId(id);
        return Optional.ofNullable(store.computeIfPresent(id, (key, existing) -> course));
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public Optional<Course> findByCourseCode(String courseCode) {
        return store.values().stream()
                .filter(course -> course.getCourseCode().equalsIgnoreCase(courseCode))
                .findFirst();
    }
}
