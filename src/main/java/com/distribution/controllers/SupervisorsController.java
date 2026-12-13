package com.distribution.controllers;

import java.util.List;

import com.distribution.services.SupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.distribution.dtos.SupervisorDto;

@CrossOrigin
@RestController
public class SupervisorsController {
    @Autowired
    private SupervisorService supervisorService;

    @GetMapping("/supervisors")
    public List<SupervisorDto> getAllSupervisors() {
        return supervisorService.getAllSupervisors();
    }

    @PostMapping("/supervisors")
    public void createSupervisor(@Validated @RequestBody SupervisorDto supervisorDTO) {
        supervisorService.createSupervisor(supervisorDTO);
    }

    @GetMapping("/supervisors/{id}")
    public SupervisorDto getSupervisorById(@PathVariable(value = "id") Integer id) {
        return supervisorService.getSupervisorById(id);
    }

    @PutMapping("/supervisors/{id}")
    public SupervisorDto updateSupervisor(@PathVariable(value = "id") Integer id,
            @Validated @RequestBody SupervisorDto supervisorDTO) {
        return supervisorService.updateSupervisor(id, supervisorDTO);
    }

    @DeleteMapping("/supervisors/{id}")
    public ResponseEntity<?> deleteSupervisor(@PathVariable(value = "id") Integer id) {
        supervisorService.deleteSupervisor(id);
        return ResponseEntity.ok().build();
    }
}
