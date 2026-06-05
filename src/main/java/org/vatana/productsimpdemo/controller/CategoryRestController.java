package org.vatana.productsimpdemo.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.vatana.productsimpdemo.model.dto.CategoryRequest;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.dto.UpdateCategoryRequest;
import org.vatana.productsimpdemo.model.service.CategoryService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryRestController {
    private final CategoryService categoryService;

    @GetMapping("")
    public List<CategoryResponse> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable int id){
        return categoryService.getCategoryById(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteCategoryById(@PathVariable int id){
        return categoryService.deleteCategoryById(id);
    }

    @PostMapping("")
    public CategoryResponse createCategory(@Valid CategoryRequest categoryRequest){
        return categoryService.createCategory(categoryRequest);
    }

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(@PathVariable int id , UpdateCategoryRequest updateCategoryRequest){
        return categoryService.updateCategory(id, updateCategoryRequest);
    }


}
