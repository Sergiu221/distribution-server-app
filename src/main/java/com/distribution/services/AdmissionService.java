package com.distribution.services;

import com.distribution.dtos.AdmissionDto;
import com.distribution.entities.Admission;
import com.distribution.exceptions.ResourceNotFoundException;
import com.distribution.repositories.AdmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionService {

    @Autowired
    private AdmissionRepository admissionRepository;

    public List<AdmissionDto> getAll() {
        return admissionRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public AdmissionDto getById(Integer id) {
        return toDto(admissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admission", "id", id)));
    }

    public AdmissionDto create(AdmissionDto dto) {
        Admission admission = new Admission();
        admission.setName(dto.name());
        admission.setDate(dto.date());
        return toDto(admissionRepository.save(admission));
    }

    public AdmissionDto update(Integer id, AdmissionDto dto) {
        Admission admission = admissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admission", "id", id));
        admission.setName(dto.name());
        admission.setDate(dto.date());
        return toDto(admissionRepository.save(admission));
    }

    public void delete(Integer id) {
        admissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admission", "id", id));
        admissionRepository.deleteById(id);
    }

    private AdmissionDto toDto(Admission admission) {
        return new AdmissionDto(admission.getId(), admission.getName(), admission.getDate());
    }
}
