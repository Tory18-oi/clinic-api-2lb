package org.example.service;

import org.example.dto.PatientDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Patient;
import org.example.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
    }

    public Patient createPatient(PatientDTO dto) {

        Patient patient = new Patient();

        patient.setName(dto.getName());
        patient.setBirthDate(dto.getBirthDate());
        patient.setPhone(dto.getPhone());
        patient.setEmail(dto.getEmail());

        return repository.save(patient);
    }
}