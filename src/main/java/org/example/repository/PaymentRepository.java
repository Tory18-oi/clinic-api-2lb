package org.example.repository;

import org.example.model.Payment;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PaymentRepository {

    private final Map<Long, Payment> storage = new HashMap<>();
    private Long idCounter = 1L;

    public List<Payment> findAll(){
        return new ArrayList<>(storage.values());
    }

    public Optional<Payment> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }

    public Payment save(Payment p){
        p.setId(idCounter++);
        storage.put(p.getId(), p);
        return p;
    }
}