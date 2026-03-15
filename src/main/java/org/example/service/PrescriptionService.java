package org.example.service;

import org.example.dto.PrescriptionDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Prescription;
import org.example.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository){
        this.repository = repository;
    }

    public List<Prescription> getAll(){
        return repository.findAll();
    }

    public Prescription getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));
    }

    public Prescription create(PrescriptionDTO dto){
        Prescription p = new Prescription();
        p.setVisitId(dto.getVisitId());
        p.setMedication(dto.getMedication());
        p.setInstructions(dto.getInstructions());
        return repository.save(p);
    }
}