package org.vatana.productsimpdemo.mapper;

import org.mapstruct.Mapper;
import org.vatana.productsimpdemo.model.dto.CategoryRequest;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper{
    CategoryResponse mapToResponse(Category category);
    Category mapToEntity(CategoryRequest categoryRequest );
}
