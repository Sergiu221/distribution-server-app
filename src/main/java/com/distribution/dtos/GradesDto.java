package com.distribution.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GradesDto(Long cnp, @JsonProperty(access = JsonProperty.Access.READ_ONLY) CandidateDto candidateDto,
        Double firstGrade, String nameProfessorOne, Double secondGrade, String nameProfessorTwo) {
}
