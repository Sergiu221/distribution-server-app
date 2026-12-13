package com.distribution.dtos;

import com.distribution.utils.AdmissionOption;

public record CandidateOptionDto(String id, Long cnp, AdmissionOption admissionOption, Integer priority) {
}
