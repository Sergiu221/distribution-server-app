package com.distribution.controllers;

import com.distribution.dtos.CategoryDto;
import com.distribution.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CategoriesController {

    private final CategoryService categoryService;

    @Autowired
    public CategoriesController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public List<CategoryDto> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping("/categories")
    public ResponseEntity<?> addCategory(@Validated @RequestBody CategoryDto categoryDTO) {
        categoryService.add(categoryDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/categories/{id}")
    public CategoryDto updateCategory(@PathVariable(value = "id") Integer id,
            @Validated @RequestBody CategoryDto categoryDTO) {
        return categoryService.updateCategory(id, categoryDTO);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable(value = "id") Integer cnp) {
        categoryService.deleteCategory(cnp);
        return ResponseEntity.ok().build();
    }
}
