package org.vatana.productsimpdemo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.entity.Category;
import org.vatana.productsimpdemo.model.entity.Product;

@Mapper(componentModel = "spring", uses ={CategoryMapper.class})
public interface ProductMapper {

    ProductResponse mapToResponse(Product product);
    Product mapToProduct(ProductRequest productRequest);

}
