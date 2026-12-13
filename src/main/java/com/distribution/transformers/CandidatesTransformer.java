package com.distribution.transformers;

import com.distribution.dtos.CandidateDto;
import com.distribution.entities.Candidate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CandidatesTransformer {
    public List<CandidateDto> toDTO(List<Candidate> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public CandidateDto toDTO(Candidate entity) {
        return new CandidateDto(entity.getCnp(), entity.getFirstName(), entity.getLastName(),
                entity.getCategory() != null ? entity.getCategory().getName() : null, entity.getHighSchool(),
                entity.getBacGrade(), entity.getBacBestGrade(),
                entity.getHall() != null ? entity.getHall().getName() : null,
                entity.getHall() != null ? entity.getHall().getId() : null, entity.getStatusExam());
    }

    public Candidate toEntity(CandidateDto candidateDto) {
        Candidate entity = new Candidate();
        entity.setCnp(candidateDto.cnp());
        entity.setFirstName(candidateDto.firstName());
        entity.setLastName(candidateDto.lastName());
        entity.setHighSchool(candidateDto.highSchool());
        entity.setBacGrade(candidateDto.bacGrade());
        entity.setBacBestGrade(candidateDto.bacBestGrade());
        entity.setStatusExam(candidateDto.statusExam());
        return entity;
    }
}
