package org.vatana.productsimpdemo.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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

//    @GetMapping("")
//    public List<CategoryResponse> getCategories() {
//        return categoryService.getAllCategories();
//    }

    @GetMapping
    public Page<CategoryResponse> findAllCategories(Pageable pageable) {
        return categoryService.findAllCategoriesPage(pageable);
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable int id){
        return categoryService.getCategoryById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategoryById(@PathVariable int id){
        categoryService.deleteCategoryById(id);
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody CategoryRequest categoryRequest){
        return categoryService.createCategory(categoryRequest);
    }

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(@PathVariable int id , @RequestBody UpdateCategoryRequest updateCategoryRequest){
        return categoryService.updateCategory(id, updateCategoryRequest);
    }

    @GetMapping("{name}")
    public void findCategoryByName(@PathVariable String name){
        categoryService.findByName(name);
    }
}
