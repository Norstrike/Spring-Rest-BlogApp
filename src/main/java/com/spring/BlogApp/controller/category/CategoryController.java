package com.spring.BlogApp.controller.category;

import com.spring.BlogApp.dto.CategoryRequestDTO;
import com.spring.BlogApp.dto.CategoryResponseDTO;
import com.spring.BlogApp.model.ResponseModel;
import com.spring.BlogApp.service.category.ICategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final ICategoryService iCategoryService;

    public CategoryController(ICategoryService iCategoryService) {
        this.iCategoryService = iCategoryService;
    }

    @PostMapping
    public ResponseEntity<ResponseModel> createCategoryType(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO) {
        CategoryResponseDTO categoryResponseDTO = iCategoryService.createCategory(categoryRequestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Category type created successfully")
                        .data(categoryResponseDTO)
                        .build());
    }

    public ResponseEntity<ResponseModel> deleteCategoryType(String categoryType) {
        String response = iCategoryService.deleteCategoryByType(categoryType);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Category type deleted successfully")
                        .data(response)
                        .build());
    }

}
