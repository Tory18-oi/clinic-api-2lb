package org.example.repository;

import org.example.model.Visit;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class VisitRepository {

    private final Map<Long, Visit> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Visit> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Visit> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Visit save(Visit visit) {
        visit.setId(idCounter++);
        storage.put(visit.getId(), visit);
        return visit;
    }
}