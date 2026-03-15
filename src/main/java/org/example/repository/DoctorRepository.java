package org.example.repository;

import org.example.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class DoctorRepository {

    private final Map<Long, Doctor> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Doctor> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Doctor> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Doctor save(Doctor doctor) {
        doctor.setId(idCounter++);
        storage.put(doctor.getId(), doctor);
        return doctor;
    }
}