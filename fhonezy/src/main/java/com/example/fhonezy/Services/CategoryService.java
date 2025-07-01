package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.CategoryDto.CategoriesDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryRequestDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryResponseDto;

import java.util.List;
import java.util.Map;

public interface CategoryService {
    CategoryResponseDto getCategoriesById(Long categoryId);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto createCategories(CategoryRequestDto categoryRequestDto);
    CategoryResponseDto partialUpdateCategoriesById(Map<String, Object> categoriesDto, Long categoryId);
    CategoryResponseDto updateCategoryById(CategoryRequestDto categoryRequestDto, Long categoryId);
    boolean deleteCategoryById(Long categoryId);
}
