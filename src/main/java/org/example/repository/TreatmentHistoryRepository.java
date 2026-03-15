package org.example.repository;

import org.example.model.TreatmentHistory;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TreatmentHistoryRepository {

    private final Map<Long, TreatmentHistory> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<TreatmentHistory> findAll(){
        return new ArrayList<>(storage.values());
    }

    public Optional<TreatmentHistory> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }

    public TreatmentHistory save(TreatmentHistory t){
        t.setId(idCounter++);
        storage.put(t.getId(), t);
        return t;
    }
}