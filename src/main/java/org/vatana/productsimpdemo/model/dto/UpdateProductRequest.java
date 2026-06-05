package org.vatana.productsimpdemo.model.dto;

public record UpdateProductRequest(
        String name,
        String description,
        Float price
) {
}
