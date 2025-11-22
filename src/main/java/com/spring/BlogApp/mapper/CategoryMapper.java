package com.spring.BlogApp.mapper;

import com.spring.BlogApp.dto.CategoryRequestDTO;
import com.spring.BlogApp.dto.CategoryResponseDTO;
import com.spring.BlogApp.model.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public static Category toCategoryEntity(CategoryRequestDTO categoryRequestDTO) {
        return Category.builder()
                .categoryType(categoryRequestDTO.getCategoryType())
                .build();
    }

    public static CategoryResponseDTO toCategoryResponseDTO(Category category) {
        return CategoryResponseDTO
                .builder()
                .categoryId(category.getCategoryId())
                .categoryType(category.getCategoryType())
                .build();
    }
}
