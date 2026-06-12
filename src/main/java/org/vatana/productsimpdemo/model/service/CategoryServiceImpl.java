package org.vatana.productsimpdemo.model.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.vatana.productsimpdemo.mapper.CategoryMapper;
import org.vatana.productsimpdemo.model.dto.CategoryRequest;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.dto.UpdateCategoryRequest;
import org.vatana.productsimpdemo.model.entity.Category;
import org.vatana.productsimpdemo.model.repo.CategoryRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepo categoryRepo;
    private final CategoryMapper categoryMapper;

//    private Category mapToEntity(CategoryRequest request){
//            Category category = new Category();
//
//            category.setName(request.name());
//            category.setDescription(request.description());
//            category.setStatus(request.status());
//            return  category;
//    }
//    private CategoryResponse mapToResponse(Category category){
//        return new CategoryResponse(
//                category.getName(),
//                category.getDescription(),
//                category.getStatus(),
//                category.getCreationDate()
//        );
//    }
    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepo.findAll().stream()
                .map(categoryMapper::mapToResponse)
                .toList();
    }
    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        // map from request to entity
        Category newCategory = categoryMapper.mapToEntity(categoryRequest);

        newCategory.setCreationDate(LocalDateTime.now());

//        TODO: check if the name already exist also known as Conflicted
        if(categoryRepo.existsByName(categoryRequest.name())){
            throw new RuntimeException("Category with name " + categoryRequest.name() + " already exists");
        };

        categoryRepo.save(newCategory);

        return  categoryMapper.mapToResponse(newCategory);
    }

    @Override
    public Page<CategoryResponse> findAllCategoriesPage(Pageable pageable) {
        return categoryRepo.findAll(pageable).map(categoryMapper::mapToResponse);
    }

    @Override
    public CategoryResponse getCategoryById(int id) {

        var category = categoryRepo.findById(id).orElseThrow(() -> new NoSuchElementException("category with id ="+ id +" is not found"));

        return categoryMapper.mapToResponse(category);
    }
    @Override
    public CategoryResponse updateCategory(int id, UpdateCategoryRequest updateCategoryRequest) {
        var existingCategory = categoryRepo.findById(id)
                .orElseThrow(
                        () -> new NoSuchElementException("category with id ="+ id +" is not found"));

        if(updateCategoryRequest.name() != null){
            existingCategory.setName(updateCategoryRequest.name());
        }
        if(updateCategoryRequest.description() != null){
            existingCategory.setName(updateCategoryRequest.description());
        }
        categoryRepo.save(existingCategory);

        return categoryMapper.mapToResponse(existingCategory);
    }
    @Override
    public void deleteCategoryById(int id) {
//        if(!categoryRepo.existsById(id)){
//            throw new NoSuchElementException("category with id "+ id +" is not found");
//        }

        var category = categoryRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("category with id "+ id +" is not found"));
        category.setIsDeleted(true);
        categoryRepo.save(category);

//        categoryRepo.deleteById(id);
    }

    @Override
    public List<CategoryResponse> findByName(String name) {
//        TODO: find category by name if there's is 2 return as list
        return categoryRepo.findAll().stream()
                .filter(n -> n.getName().equals(name))
                .map(categoryMapper::mapToResponse)
                .toList();
    }
}
