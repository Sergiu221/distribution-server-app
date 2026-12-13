package com.distribution.transformers;

import com.distribution.dtos.CandidateDto;
import com.distribution.dtos.HallDto;
import com.distribution.entities.Hall;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class HallsTransformer {
    @Autowired
    private CandidatesTransformer candidatesTransformer;

    public HallDto toDTO(Hall entity) {
        List<CandidateDto> candidates = entity.getListCandidates() != null
                ? candidatesTransformer.toDTO(entity.getListCandidates())
                : Collections.emptyList();
        return new HallDto(entity.getId(), entity.getName(), entity.getSize(), entity.getUtilizableSize(), candidates);
    }

    public List<HallDto> toDTO(List<Hall> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Hall toEntity(HallDto hallDto) {
        Hall entity = new Hall();
        entity.setId(hallDto.id());
        entity.setName(hallDto.name());
        entity.setSize(hallDto.size());
        entity.setUtilizableSize(hallDto.utilizableSize());
        return entity;
    }
}
