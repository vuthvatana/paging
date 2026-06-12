package org.vatana.productsimpdemo.model.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CategoryResponse(
        String name,
        String description,
        Boolean isDeleted,
        LocalDateTime creationDate
) {
}
