package com.plataforma.eventos.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EventCategoryDTO(
        Long categoryId,

        @NotBlank(message = "Category name is required")
        @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
        String categoryName) {
}
