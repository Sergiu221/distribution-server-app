package com.distribution.controllers;

import com.distribution.dtos.CandidateDto;
import com.distribution.services.CandidatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CandidatesController {

    private final CandidatesService candidatesService;

    @Autowired
    public CandidatesController(CandidatesService candidatesService) {
        this.candidatesService = candidatesService;
    }

    @GetMapping("/candidates")
    public List<CandidateDto> getAllCandidates() {
        return candidatesService.getAllCandidates();
    }

    @PostMapping("/candidates")
    public ResponseEntity<?> createCandidate(@Validated @RequestBody CandidateDto candidateDTO) {
        candidatesService.createCandidate(candidateDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/candidates/{cnp}")
    public CandidateDto getCandidateByCnp(@PathVariable(value = "cnp") Long cnp) {
        return candidatesService.getCandidateByCnp(cnp);
    }

    @PutMapping("/candidates/{cnp}")
    public CandidateDto updateCandidate(@PathVariable(value = "cnp") Long cnp,
                                        @Validated @RequestBody CandidateDto candidateDTO) {
        return candidatesService.updateCandidate(cnp, candidateDTO);
    }

    @DeleteMapping("/candidates/{cnp}")
    public ResponseEntity<?> deleteCandidate(@PathVariable(value = "cnp") Long cnp) {
        candidatesService.deleteCandidate(cnp);
        return ResponseEntity.ok().build();
    }
}
