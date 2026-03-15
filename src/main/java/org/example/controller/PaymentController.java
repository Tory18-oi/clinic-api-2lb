package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.PaymentDTO;
import org.example.model.Payment;
import org.example.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service){
        this.service = service;
    }

    @GetMapping
    public List<Payment> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Payment get(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Payment> create(@Valid @RequestBody PaymentDTO dto){
        return ResponseEntity.status(201).body(service.create(dto));
    }
    @GetMapping("/calculate/{visitId}")
    public Double calculate(@PathVariable Long visitId){
        return service.calculateServiceCost(visitId);
    }
}