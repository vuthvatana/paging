package org.vatana.productsimpdemo.model.dto;

import java.time.LocalDateTime;

public record UpdateCategoryRequest(
        String name,
        String description,
        Boolean status
) {
}
