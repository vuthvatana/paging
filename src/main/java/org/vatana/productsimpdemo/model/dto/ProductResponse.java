package org.vatana.productsimpdemo.model.dto;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        Float price,
        CategoryResponse category
){}
