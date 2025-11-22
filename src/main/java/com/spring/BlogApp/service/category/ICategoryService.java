package com.spring.BlogApp.service.category;

import com.spring.BlogApp.dto.CategoryRequestDTO;
import com.spring.BlogApp.dto.CategoryResponseDTO;

public interface ICategoryService {

    CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);
    String deleteCategoryByType(String categoryType);
}
