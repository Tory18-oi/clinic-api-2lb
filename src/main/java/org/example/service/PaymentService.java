package org.example.service;

import org.example.dto.PaymentDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Payment;
import org.example.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository){
        this.repository = repository;
    }

    public List<Payment> getAll(){
        return repository.findAll();
    }

    public Payment getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
    }

    public Payment create(PaymentDTO dto){
        Payment p = new Payment();
        p.setVisitId(dto.getVisitId());
        p.setAmount(dto.getAmount());
        p.setDate(dto.getDate());
        return repository.save(p);
    }
    public Double calculateServiceCost(Long visitId){

        double visitCost = 50.0;
        double diagnosisCost = 30.0;
        double prescriptionCost = 20.0;

        return visitCost + diagnosisCost + prescriptionCost;
    }
}