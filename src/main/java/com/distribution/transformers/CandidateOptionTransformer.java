package com.distribution.transformers;

import com.distribution.dtos.CandidateOptionDto;
import com.distribution.entities.CandidateOption;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CandidateOptionTransformer {
    public List<CandidateOptionDto> toDTO(List<CandidateOption> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public CandidateOptionDto toDTO(CandidateOption entity) {
        String id = entity.getCandidateOptionId().getCnp()
                + entity.getCandidateOptionId().getAdmissionOption().toString();
        return new CandidateOptionDto(id, entity.getCandidateOptionId().getCnp(),
                entity.getCandidateOptionId().getAdmissionOption(), entity.getPriority());
    }
}
