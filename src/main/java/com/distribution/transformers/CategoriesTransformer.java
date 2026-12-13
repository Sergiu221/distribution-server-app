package com.distribution.transformers;

import com.distribution.dtos.CategoryDto;
import com.distribution.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoriesTransformer {
    @Autowired
    private CandidatesTransformer candidatesTransformer;

    public List<CategoryDto> toDTO(List<Category> entities) {
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public CategoryDto toDTO(Category entity) {
        return new CategoryDto(entity.getId(), entity.getName(), entity.getDiscipline(), entity.getLanguage(),
                entity.getAdmissionType(),
                entity.getCandidateEntities() != null
                        ? candidatesTransformer.toDTO(entity.getCandidateEntities())
                        : Collections.emptyList());
    }

    public Category toEntity(CategoryDto categoryDto) {
        Category entity = new Category();
        entity.setId(categoryDto.id());
        entity.setName(categoryDto.name());
        entity.setDiscipline(categoryDto.discipline());
        entity.setLanguage(categoryDto.language());
        entity.setAdmissionType(categoryDto.admissionType());
        return entity;
    }
}
