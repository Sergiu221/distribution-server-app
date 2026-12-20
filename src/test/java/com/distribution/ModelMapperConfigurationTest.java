package com.distribution;

import com.distribution.dtos.SupervisorDto;
import com.distribution.entities.Supervisor;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * DTOs are Java records: no no-arg constructor, no getters/setters. The
 * application's ModelMapper must map both ways between entities and records.
 */
class ModelMapperConfigurationTest {
    private final ModelMapper modelMapper = new Application().modelMapper();

    @Test
    void mapsEntityToRecord() {
        Supervisor supervisor = new Supervisor();
        supervisor.setId(7);
        supervisor.setFirstName("Ion");
        supervisor.setLastName("Eminescu");
        SupervisorDto dto = modelMapper.map(supervisor, SupervisorDto.class);
        assertThat(dto).isEqualTo(new SupervisorDto(7, "Ion", "Eminescu"));
    }

    @Test
    void mapsRecordToEntity() {
        Supervisor supervisor = modelMapper.map(new SupervisorDto(7, "Ion", "Eminescu"), Supervisor.class);
        assertThat(supervisor.getId()).isEqualTo(7);
        assertThat(supervisor.getFirstName()).isEqualTo("Ion");
        assertThat(supervisor.getLastName()).isEqualTo("Eminescu");
    }
}
