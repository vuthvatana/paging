package org.vatana.productsimpdemo.model.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record CategoryRequest(
        @NotBlank(message = "Category name must be provided")
        String name,
        @NotBlank(message = "Category description must be provided")
        String description,
        @AssertTrue(message = "Status Must be provided with a TRUE value")
        Boolean status
) {
}
