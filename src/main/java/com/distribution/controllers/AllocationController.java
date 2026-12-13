package com.distribution.controllers;

import com.distribution.dtos.AdmissionResultDto;
import com.distribution.exceptions.FrameworkException;
import com.distribution.models.AllocationModel;
import com.distribution.services.AllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
public class AllocationController {

    private final AllocationService allocationService;

    @Autowired
    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @GetMapping("admission/{cnp}")
    public AdmissionResultDto getCandidateResult(@PathVariable(name = "cnp") Long cnp) {

        return allocationService.getCandidateResult(cnp);
    }

    @GetMapping(path = "/allocation")
    public ResponseEntity<?> startAllocation() {
        try {
            allocationService.startAllocateCandidates();
            return ResponseEntity.ok().build();
        } catch (FrameworkException e) {
            return ResponseEntity.notFound().header(e.getMessage()).build();
        }

    }

    @GetMapping(path="allocation/details")
    public AllocationModel allocationDetails(){
        return allocationService.getAllocationDetails();
    }

    @GetMapping(path = "/admission/reject/{cnp}")
    public ResponseEntity<?> rejectCandidate(@PathVariable(name = "cnp") Long cnp) {
        allocationService.rejectCandidate(cnp);
        return ResponseEntity.ok().build();
    }
}
