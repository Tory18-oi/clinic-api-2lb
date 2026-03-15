package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.DiagnosisDTO;
import org.example.model.Diagnosis;
import org.example.service.DiagnosisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diagnoses")
public class DiagnosisController {

    private final DiagnosisService service;

    public DiagnosisController(DiagnosisService service){
        this.service = service;
    }

    @GetMapping
    public List<Diagnosis> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Diagnosis get(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Diagnosis> create(  @Valid @RequestBody DiagnosisDTO dto){
        return ResponseEntity.status(201).body(service.create(dto));
    }
}