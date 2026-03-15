package org.example.service;

import org.example.dto.VisitDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Visit;
import org.example.repository.VisitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitService {

    private final VisitRepository repository;

    public VisitService(VisitRepository repository) {
        this.repository = repository;
    }

    public List<Visit> getAllVisits() {
        return repository.findAll();
    }

    public Visit getVisitById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found"));
    }

    public Visit createVisit(VisitDTO dto) {

        Visit visit = new Visit();

        visit.setPatientId(dto.getPatientId());
        visit.setDoctorId(dto.getDoctorId());
        visit.setVisitDate(dto.getVisitDate());
        visit.setStatus(dto.getStatus());

        return repository.save(visit);
    }
    public boolean isRepeatVisit(Long patientId){

        long count = repository.findAll()
                .stream()
                .filter(v -> v.getPatientId().equals(patientId))
                .count();

        return count > 1;
    }
}