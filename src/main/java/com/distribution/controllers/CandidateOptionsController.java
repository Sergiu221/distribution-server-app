package com.distribution.controllers;

import com.distribution.dtos.CandidateOptionDto;
import com.distribution.services.CandidateOptionService;
import com.distribution.utils.AdmissionOption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CandidateOptionsController {

    private final CandidateOptionService candidateOptionService;

    @Autowired
    public CandidateOptionsController(CandidateOptionService candidateOptionService) {
        this.candidateOptionService = candidateOptionService;
    }

    @GetMapping("/candidate_option")
    public List<CandidateOptionDto> getAllCandidatesOptions() {
        return candidateOptionService.getAllCandidatesOptions();
    }

    @PostMapping("/candidate_option")
    public ResponseEntity<?> createCandidateOption(@Validated @RequestBody CandidateOptionDto candidateOptionDTO) {
        candidateOptionService.add(candidateOptionDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/candidate_option/{cnp}")
    public CandidateOptionDto updateCandidate(@PathVariable(value = "cnp") Long cnp,
                                              @Validated @RequestBody CandidateOptionDto candidateOptionDTO) {
        return candidateOptionService.updateCandidateOption(cnp, candidateOptionDTO);
    }

    @DeleteMapping("/candidate_option/{cnp}/{admissionOption}")
    public ResponseEntity<?> deleteCandidate(@PathVariable(value = "cnp") Long cnp,
            @PathVariable(value = "admissionOption") AdmissionOption admissionOption) {
        candidateOptionService.deleteCandidateOption(cnp, admissionOption);
        return ResponseEntity.ok().build();
    }
}
