package org.example.repository;

import org.example.model.Prescription;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PrescriptionRepository {

    private final Map<Long, Prescription> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Prescription> findAll(){
        return new ArrayList<>(storage.values());
    }

    public Optional<Prescription> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }

    public Prescription save(Prescription p){
        p.setId(idCounter++);
        storage.put(p.getId(), p);
        return p;
    }
}