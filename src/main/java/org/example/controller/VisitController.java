package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.VisitDTO;
import org.example.model.Visit;
import org.example.service.VisitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visits")
public class VisitController {

    private final VisitService service;

    public VisitController(VisitService service) {
        this.service = service;
    }

    @GetMapping
    public List<Visit> getAllVisits() {
        return service.getAllVisits();
    }

    @GetMapping("/{id}")
    public Visit getVisit(@PathVariable Long id) {
        return service.getVisitById(id);
    }

    @PostMapping
    public ResponseEntity<Visit> createVisit(@Valid @RequestBody VisitDTO dto) {
        return ResponseEntity.status(201).body(service.createVisit(dto));
    }


    @GetMapping("/repeat/{patientId}")
    public boolean checkRepeat(@PathVariable Long patientId){
        return service.isRepeatVisit(patientId);
    }
}