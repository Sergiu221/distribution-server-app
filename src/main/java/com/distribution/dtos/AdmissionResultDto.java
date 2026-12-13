package com.distribution.dtos;

import com.distribution.utils.ListAllocationType;

public record AdmissionResultDto(Long cnp, CandidateDto candidate, Double testGrade, Double finalGrade,
        ListAllocationType listName) {
}
