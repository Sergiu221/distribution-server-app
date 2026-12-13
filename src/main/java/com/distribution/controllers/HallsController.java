package com.distribution.controllers;

import java.util.List;

import com.distribution.services.HallsService;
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

import com.distribution.dtos.HallDto;

@CrossOrigin
@RestController
public class HallsController {
    @Autowired
    private HallsService hallsService;

    @GetMapping("/halls")
    public List<HallDto> getAllHalls() {
        return hallsService.getAllHalls();
    }

    @PostMapping("/halls")
    public void createHall(@Validated @RequestBody HallDto hallDTO) {
        hallsService.createHall(hallDTO);
    }

    @GetMapping("/halls/{id}")
    public HallDto getHallById(@PathVariable(value = "id") Integer id) {
        return hallsService.getHallById(id);
    }

    @PutMapping("/halls/{id}")
    public HallDto updateHall(@PathVariable(value = "id") Integer id, @Validated @RequestBody HallDto hallDTO) {
        return hallsService.updateHall(id, hallDTO);
    }

    @DeleteMapping("/halls/{id}")
    public ResponseEntity<?> deleteHall(@PathVariable(value = "id") Integer id) {
        hallsService.deleteHall(id);
        return ResponseEntity.ok().build();
    }
}
