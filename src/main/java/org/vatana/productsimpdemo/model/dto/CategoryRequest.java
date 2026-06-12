package org.vatana.productsimpdemo.model.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CategoryRequest(
        @NotBlank(message = "Category name must be provided")
        @Size(min= 1, max = 100)
        String name,
        @NotBlank(message = "Category description must be provided")
        @Size(min = 1, max = 255)
        String description
//        @AssertTrue(message = "Status Must be provided with a TRUE value")
//        Boolean isDeleted
) {
}
