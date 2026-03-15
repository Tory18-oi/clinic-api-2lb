package org.example.repository;

import org.example.model.Diagnosis;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class DiagnosisRepository {

    private final Map<Long, Diagnosis> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Diagnosis> findAll(){
        return new ArrayList<>(storage.values());
    }

    public Optional<Diagnosis> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }

    public Diagnosis save(Diagnosis d){
        d.setId(idCounter++);
        storage.put(d.getId(), d);
        return d;
    }
}