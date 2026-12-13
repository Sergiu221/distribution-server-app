package com.distribution.dtos;

import com.distribution.utils.StatusExam;

public record CandidateDto(Long cnp, String firstName, String lastName, String categoryName, String highSchool,
        Double bacGrade, Double bacBestGrade, String hallName, Integer hallId, StatusExam statusExam) {
}
