package org.vatana.productsimpdemo.model.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.vatana.productsimpdemo.model.dto.CategoryRequest;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.dto.UpdateCategoryRequest;
import org.vatana.productsimpdemo.model.entity.Category;

import java.util.List;

@Service
public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse createCategory(CategoryRequest categoryRequest);
    Page<CategoryResponse> findAllCategoriesPage(Pageable pageable);
    CategoryResponse getCategoryById(int id);
    CategoryResponse updateCategory(int id,  UpdateCategoryRequest updateCategoryRequest);
    void deleteCategoryById(int id);
    List<CategoryResponse> findByName(String name);
}
