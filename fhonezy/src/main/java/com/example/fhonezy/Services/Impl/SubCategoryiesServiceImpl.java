package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.example.fhonezy.Entities.Categories;
import com.example.fhonezy.Entities.SubCategories;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.CategoryRepository;
import com.example.fhonezy.Repository.SubCategoryRepository;
import com.example.fhonezy.Services.StoreDetailsService;
import com.example.fhonezy.Services.SubCategoryService;
import com.example.fhonezy.Utils.SlugGenerator;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubCategoryiesServiceImpl implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;
    private final StoreDetailsService storeDetailsService;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public SubCategoriesDto getSubCategoriesById(Long subCategoryId) {
        SubCategories subCategories = subCategoryRepository.findById(subCategoryId).orElseThrow(
                ()-> new ResourceNotFound("Subcategory not found with id: "+subCategoryId)
        );
        return modelMapper.map(subCategories, SubCategoriesDto.class);
    }

    @Override
    public List<SubCategoriesDto> getAllSubCategories() {
        List<SubCategories> subCategories = subCategoryRepository.findAll();
        return subCategories.stream().map(subCategories1 -> modelMapper.map(subCategories1, SubCategoriesDto.class)).collect(Collectors.toList());
    }

    @Override
    public SubCategoriesDto createSubCategories(SubCategoriesDto subCategoriesDto) {
        SubCategories subCategories = modelMapper.map(subCategoriesDto, SubCategories.class);
        Categories categories = categoryRepository.findById(subCategoriesDto.getCategory().getId()).orElseThrow(
                ()->new ResourceNotFound("Category Not Found with id : " + subCategoriesDto.getCategory().getId())
        );
        if(!Objects.equals(categories.getStoreDetails().getId(), storeDetailsService.findByStoreHeader().getId())){
            throw new ResourceNotFound("Category not found with category name "+ categories.getName() + " for this store.....!!");
        }
        subCategories.setSlug(SlugGenerator.generateSlug(subCategoriesDto.getName()));
        subCategories.setStoreDetails(storeDetailsService.findByStoreHeader());
        subCategories.setCategory(categories);
        SubCategories savedSubCategory = subCategoryRepository.save(subCategories);
        return modelMapper.map(savedSubCategory, SubCategoriesDto.class);
    }

    @Override
    public SubCategoriesDto partialUpdateSubCategoriesById(Map<String, Object> subCategory, Long subCategoryId) {
        return null;
    }

    @Override
    public SubCategoriesDto updateSubCategoryById(SubCategoriesDto subCategoriesDto, Long subCategoryId) {
        return null;
    }

    @Override
    public boolean deleteSubCategoryById(Long subCategoryId) {
        return false;
    }
}
