package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.DoctorDTO;
import org.example.model.Doctor;
import org.example.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctor(@PathVariable Long id) {
        return service.getDoctorById(id);
    }

    @PostMapping
    public ResponseEntity<Doctor> createDoctor( @Valid @RequestBody DoctorDTO dto) {
        return ResponseEntity.status(201).body(service.createDoctor(dto));
    }
}