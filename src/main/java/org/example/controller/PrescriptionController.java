package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.PrescriptionDTO;
import org.example.model.Prescription;
import org.example.service.PrescriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    public PrescriptionController(PrescriptionService service){
        this.service = service;
    }

    @GetMapping
    public List<Prescription> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Prescription get(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Prescription> create(@Valid @RequestBody PrescriptionDTO dto){
        return ResponseEntity.status(201).body(service.create(dto));
    }
}