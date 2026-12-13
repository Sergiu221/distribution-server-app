package com.distribution.controllers;

import com.distribution.dtos.AdmissionDto;
import com.distribution.services.AdmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/admissions")
public class AdmissionController {

    @Autowired
    private AdmissionService admissionService;

    @GetMapping
    public List<AdmissionDto> getAll() {
        return admissionService.getAll();
    }

    @GetMapping("/{id}")
    public AdmissionDto getById(@PathVariable Integer id) {
        return admissionService.getById(id);
    }

    @PostMapping
    public AdmissionDto create(@Validated @RequestBody AdmissionDto dto) {
        return admissionService.create(dto);
    }

    @PutMapping("/{id}")
    public AdmissionDto update(@PathVariable Integer id, @Validated @RequestBody AdmissionDto dto) {
        return admissionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        admissionService.delete(id);
        return ResponseEntity.ok().build();
    }
}
