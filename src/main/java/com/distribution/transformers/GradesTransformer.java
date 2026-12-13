package com.distribution.transformers;

import com.distribution.dtos.GradesDto;
import com.distribution.entities.Grades;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GradesTransformer {
    @Autowired
    private CandidatesTransformer candidatesTransformer;

    public List<GradesDto> toDTO(List<Grades> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public GradesDto toDTO(Grades entity) {
        return new GradesDto(entity.getCnp(),
                entity.getCandidate() != null ? candidatesTransformer.toDTO(entity.getCandidate()) : null,
                entity.getFirstGrade(), entity.getNameProfessorOne(), entity.getSecondGrade(),
                entity.getNameProfessorTwo());
    }

    public Grades toEntity(GradesDto gradesDto) {
        Grades grades = new Grades();
        grades.setCnp(gradesDto.cnp());
        grades.setFirstGrade(gradesDto.firstGrade());
        grades.setNameProfessorOne(gradesDto.nameProfessorOne());
        grades.setSecondGrade(gradesDto.secondGrade());
        grades.setNameProfessorTwo(gradesDto.nameProfessorTwo());
        return grades;
    }
}
