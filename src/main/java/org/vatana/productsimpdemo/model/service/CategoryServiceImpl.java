package org.vatana.productsimpdemo.model.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vatana.productsimpdemo.model.dto.CategoryRequest;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.dto.UpdateCategoryRequest;
import org.vatana.productsimpdemo.model.entity.Category;
import org.vatana.productsimpdemo.model.repo.CategoryRepo;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private CategoryRepo categoryRepo;
    private int id = 5;

    private Category mapToEntity(CategoryRequest request){
            Category category = new Category();

            category.setName(request.name());
            category.setDescription(request.description());
            category.setStatus(request.status());
            return  category;
    }

    private CategoryResponse mapToResponse(Category category){
        return new CategoryResponse(
                category.getName(),
                category.getDescription(),
                category.getStatus(),
                category.getCreationDate()
        );
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepo.getAllCategoryList()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {

        var category = mapToEntity(categoryRequest);

        category.setId(this.id++);
        category.setCreationDate(LocalDateTime.now());

        return mapToResponse(categoryRepo.createCategory(category));
    }

    @Override
    public CategoryResponse getCategoryById(int id) {

        var category = categoryRepo.getCategoryById(id);

        if(category == null){
            log.info("Category with id {} not found", id);
            return null;
        }

        return mapToResponse(category);
    }

    @Override
    public CategoryResponse updateCategory(int id, UpdateCategoryRequest updateCategoryRequest) {

        var existingCategory = categoryRepo.getCategoryById(id);

        if(updateCategoryRequest.name() != null){
            existingCategory.setName(updateCategoryRequest.name());
        }
        if(updateCategoryRequest.description() != null){
            existingCategory.setName(updateCategoryRequest.description());
        }

        categoryRepo.updateCategory(existingCategory);

        return mapToResponse(existingCategory);
    }

    @Override
    public boolean deleteCategoryById(int id) {
        return categoryRepo.deleteCategoryById(id);
    }
}
