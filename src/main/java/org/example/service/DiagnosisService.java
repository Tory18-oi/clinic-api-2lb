package org.example.service;

import org.example.dto.DiagnosisDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Diagnosis;
import org.example.repository.DiagnosisRepository;
import org.springframework.stereotype.Service;
import org.example.model.TreatmentHistory;
import org.example.repository.TreatmentHistoryRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class DiagnosisService {

    private final DiagnosisRepository repository;
    private final TreatmentHistoryRepository historyRepository;

    public DiagnosisService(DiagnosisRepository repository,
                            TreatmentHistoryRepository historyRepository){
        this.repository = repository;
        this.historyRepository = historyRepository;
    }

    public List<Diagnosis> getAll(){
        return repository.findAll();
    }

    public Diagnosis getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis not found"));
    }

    // DiagnosisService.java → метод create
    public Diagnosis create(DiagnosisDTO dto) {
        Diagnosis diagnosis = new Diagnosis();
        diagnosis.setVisitId(dto.getVisitId());
        diagnosis.setDescription(dto.getDescription());

        Diagnosis saved = repository.save(diagnosis);

        TreatmentHistory history = new TreatmentHistory();
        history.setPatientId(dto.getPatientId());          // ← тепер правильно
        history.setTreatmentDetails("Diagnosis: " + dto.getDescription());
        history.setDate(LocalDate.now());

        historyRepository.save(history);

        return saved;
    }
}