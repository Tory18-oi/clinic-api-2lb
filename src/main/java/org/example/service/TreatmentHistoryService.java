package org.example.service;

import org.example.dto.TreatmentHistoryDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.TreatmentHistory;
import org.example.repository.TreatmentHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreatmentHistoryService {

    private final TreatmentHistoryRepository repository;

    public TreatmentHistoryService(TreatmentHistoryRepository repository){
        this.repository = repository;
    }

    public List<TreatmentHistory> getAll(){
        return repository.findAll();
    }

    public TreatmentHistory getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("History not found"));
    }

    public TreatmentHistory create(TreatmentHistoryDTO dto){
        TreatmentHistory t = new TreatmentHistory();
        t.setPatientId(dto.getPatientId());
        t.setTreatmentDetails(dto.getTreatmentDetails());
        t.setDate(dto.getDate());
        return repository.save(t);
    }
}