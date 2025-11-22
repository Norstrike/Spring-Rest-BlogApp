package com.spring.BlogApp.service.category;

import com.spring.BlogApp.dto.CategoryRequestDTO;
import com.spring.BlogApp.dto.CategoryResponseDTO;
import com.spring.BlogApp.exception.CategoryException;
import com.spring.BlogApp.mapper.CategoryMapper;
import com.spring.BlogApp.model.Category;
import com.spring.BlogApp.repository.CategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CategoryServiceImpl implements ICategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO  categoryRequestDTO) {
        try {
            Category category = CategoryMapper.toCategoryEntity(categoryRequestDTO);
            Category categoryEntity = categoryRepository.save(category);
            return CategoryMapper.toCategoryResponseDTO(categoryEntity);
        } catch (DataAccessException exception) {
            log.error("Cannot create category for:  {}", categoryRequestDTO.getCategoryType());
            throw new CategoryException("Failed to create category");
        }
    }

    @Override
    public String deleteCategoryByType(String categoryType) {
        try {
            categoryRepository.deleteByCategoryType(categoryType);
            return "success";
        } catch (DataAccessException exception) {
            log.error("Cannot delete category for:  {}", categoryType);
            throw new CategoryException("Failed to delete category");
        }

    }
}
