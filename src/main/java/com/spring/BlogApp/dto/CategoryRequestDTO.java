package com.spring.BlogApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryRequestDTO {

    @NotBlank(message = "categoryType is required")
    @Size(min = 3, max = 50, message = "categoryType must be between 3 and 50 characters")
    private String categoryType;
}
