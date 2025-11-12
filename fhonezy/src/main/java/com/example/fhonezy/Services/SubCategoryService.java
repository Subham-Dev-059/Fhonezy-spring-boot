package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryRequestDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryResponseDto;

import java.util.List;
import java.util.Map;

public interface SubCategoryService {
    SubCategoryResponseDto getSubCategoriesById(Long subCategoryId);
    List<SubCategoryResponseDto> getAllSubCategories();
    SubCategoryResponseDto createSubCategories(SubCategoryRequestDto subCategoryRequestDto);
    SubCategoryResponseDto partialUpdateSubCategoriesById(Map<String, Object> subCategory, Long subCategoryId);
    SubCategoryResponseDto updateSubCategoryById(SubCategoryRequestDto subCategoryRequestDto, Long subCategoryId);
    boolean deleteSubCategoryById(Long subCategoryId);
}
