package com.distribution.services;

import com.distribution.dtos.CategoryDto;
import com.distribution.entities.Category;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.CategoryRepository;
import com.distribution.transformers.CategoriesTransformer;
import com.distribution.utils.AdmissionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CategoryService.class);
    private final CategoryRepository categoryRepository;
    private final CandidateRepository candidateRepository;
    private final CategoriesTransformer categoriesTransformer;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository, CandidateRepository candidateRepository,
            CategoriesTransformer categoriesTransformer) {
        this.categoryRepository = categoryRepository;
        this.candidateRepository = candidateRepository;
        this.categoriesTransformer = categoriesTransformer;
    }

    public List<Category> getAllCategoriesWithCandidates() {
        List<Category> categories = categoryRepository.findAllByAdmissionType(AdmissionType.ADMITERE);
        List<Category> result = new ArrayList<>();
        for (Category category : categories) {
            if (candidateRepository.findAllByCategory_Id(category.getId()).size() > 0) {
                category.setCandidateEntities(candidateRepository.findAllByCategory_Id(category.getId()));
                result.add(category);
            } else {
                LOGGER.info("Skipped the category with id [{}].", category.getId());
            }
        }
        return result;
    }

    public List<CategoryDto> getAllCategories() {
        return categoriesTransformer.toDTO(categoryRepository.findAll());
    }

    public void add(CategoryDto categoryDTO) {
        Category category = categoriesTransformer.toEntity(categoryDTO);
        categoryRepository.save(category);
    }

    public CategoryDto updateCategory(Integer id, CategoryDto categoryDTO) {
        Category category = categoryRepository.save(categoriesTransformer.toEntity(categoryDTO));
        return categoriesTransformer.toDTO(category);
    }

    public void deleteCategory(Integer id) {
        categoryRepository.deleteById(id);
    }
}
