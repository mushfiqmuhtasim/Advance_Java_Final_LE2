package org.example.repository;

import org.example.domain.Student;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Student> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Student::getId))
                .toList();
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Student save(Student student) {
        student.setId(sequence.incrementAndGet());
        store.put(student.getId(), student);
        return student;
    }

    public Optional<Student> update(Long id, Student student) {
        student.setId(id);
        return Optional.ofNullable(store.computeIfPresent(id, (key, existing) -> student));
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public Optional<Student> findByEmail(String email) {
        return store.values().stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
