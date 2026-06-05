package org.vatana.productsimpdemo.model.dto;

import java.time.LocalDateTime;

public record CategoryResponse(
        String name,
        String description,
        Boolean status,
        LocalDateTime creationDate
) {
}
