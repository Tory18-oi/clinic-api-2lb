package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.TreatmentHistoryDTO;
import org.example.model.TreatmentHistory;
import org.example.service.TreatmentHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
public class TreatmentHistoryController {

    private final TreatmentHistoryService service;

    public TreatmentHistoryController(TreatmentHistoryService service){
        this.service = service;
    }

    @GetMapping
    public List<TreatmentHistory> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TreatmentHistory get(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TreatmentHistory> create(@Valid @RequestBody TreatmentHistoryDTO dto){
        return ResponseEntity.status(201).body(service.create(dto));
    }
}