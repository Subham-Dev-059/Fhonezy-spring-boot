package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;

import java.util.List;
import java.util.Map;

public interface SubCategoryService {
    SubCategoriesDto getSubCategoriesById(Long subCategoryId);
    List<SubCategoriesDto> getAllSubCategories();
    SubCategoriesDto createSubCategories(SubCategoriesDto subCategoriesDto);
    SubCategoriesDto partialUpdateSubCategoriesById(Map<String, Object> subCategory, Long subCategoryId);
    SubCategoriesDto updateSubCategoryById(SubCategoriesDto subCategoriesDto, Long subCategoryId);
    boolean deleteSubCategoryById(Long subCategoryId);
}
