package org.example.repository;

import org.example.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PatientRepository {

    private final Map<Long, Patient> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Patient> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Patient> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Patient save(Patient patient) {
        patient.setId(idCounter++);
        storage.put(patient.getId(), patient);
        return patient;
    }
}