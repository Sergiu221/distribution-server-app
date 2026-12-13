package com.distribution.transformers;

import com.distribution.dtos.SupervisorDto;
import com.distribution.entities.Supervisor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SupervisorsTransformer {
    public SupervisorDto toDTO(Supervisor entity) {
        return new SupervisorDto(entity.getId(), entity.getFirstName(), entity.getLastName());
    }

    public List<SupervisorDto> toDTO(List<Supervisor> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Supervisor toEntity(SupervisorDto supervisorDto) {
        Supervisor entity = new Supervisor();
        entity.setId(supervisorDto.id());
        entity.setFirstName(supervisorDto.firstName());
        entity.setLastName(supervisorDto.lastName());
        return entity;
    }
}
