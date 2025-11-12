package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.CategoryDto.CategoriesDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryRequestDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryResponseDto;
import com.example.fhonezy.Entities.Categories;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.enums.RoleEnum;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.CategoryRepository;
import com.example.fhonezy.Services.CategoryService;
import com.example.fhonezy.Services.StoreDetailsService;
import com.example.fhonezy.Utils.SlugGenerator;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CategoriesServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final StoreDetailsService storeDetailsService;
//    private final SlugGenerator slugGenerator;


    @Override
    public CategoryResponseDto getCategoriesById(Long categoryId) {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            Categories categories = categoryRepository.findById(categoryId).orElseThrow(
                    ()-> new ResourceNotFound("Category Not Found With Id: "+categoryId)
            );
            return CategoryResponseDto.builder()
                    .id(categories.getId())
                    .name(categories.getName())
                    .slug(categories.getSlug())
                    .storeName(categories.getStoreDetails().getStoreName())
                    .storeSlug(categories.getStoreDetails().getStoreSlug())
                    .build();
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Categories categories = categoryRepository.findByIdAndStoreDetails(categoryId, storeDetails).orElseThrow(
                ()-> new ResourceNotFound("Category Not Found With Id: "+categoryId)
        );

        return CategoryResponseDto.builder()
                .id(categories.getId())
                .name(categories.getName())
                .slug(categories.getSlug())
                .storeName(categories.getStoreDetails().getStoreName())
                .storeSlug(categories.getStoreDetails().getStoreSlug())
                .build();
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            List<Categories> categories = categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name")); // replace "name"
            return categories.stream()
                    .map(cat -> modelMapper.map(cat, CategoryResponseDto.class))
                    .collect(Collectors.toList());
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        List<Categories> categories = categoryRepository.findByStoreDetails(storeDetails);
        return categories.stream().map(cat->modelMapper.map(cat, CategoryResponseDto.class)).collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDto createCategories(CategoryRequestDto categoriesDto) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Categories newCategory = Categories.builder()
                .name(categoriesDto.getName())
                .slug(SlugGenerator.generateSlug(categoriesDto.getName()))
                .storeDetails(storeDetails)
                .build();
        System.out.println("newCategory-------->>>>>>"+newCategory);
        Categories createCategory = categoryRepository.save(newCategory);
        return CategoryResponseDto.builder()
                .id(createCategory.getId())
                .name(createCategory.getName())
                .slug(createCategory.getSlug())
                .storeName(createCategory.getStoreDetails().getStoreName())
                .storeSlug(createCategory.getStoreDetails().getStoreSlug())
                .build();
    }

    @Override
    public CategoryResponseDto partialUpdateCategoriesById(Map<String, Object> categoriesDto, Long categoryId) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
            Categories categories = categoryRepository.findByIdAndStoreDetails(categoryId, storeDetails).orElseThrow(
                    ()->new ResourceNotFound("Category not found with id: "+categoryId)
            );
            categoriesDto.forEach((field, value)->{
                Field fieldToBeUpdated = ReflectionUtils.findField(Categories.class, field);
                fieldToBeUpdated.setAccessible(true);
                ReflectionUtils.setField(fieldToBeUpdated, categories, value);
            });
            categories.setSlug(SlugGenerator.generateSlug(categories.getName()));
            Categories savedCategories = categoryRepository.save(categories);
            return CategoryResponseDto.builder()
                    .id(savedCategories.getId())
                    .name(savedCategories.getName())
                    .slug(savedCategories.getSlug())
                    .storeName(savedCategories.getStoreDetails().getStoreName())
                    .storeSlug(savedCategories.getStoreDetails().getStoreSlug())
                    .build();
        }

    @Override
    public CategoryResponseDto updateCategoryById(CategoryRequestDto categoriesDto, Long categoryId) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Categories categories = categoryRepository.findByIdAndStoreDetails(categoryId, storeDetails).orElseThrow(
                ()->new ResourceNotFound("Category not found with id: "+categoryId)
        );
        Categories updatedCategory = Categories.builder()
                .id(categories.getId())
                .name(categoriesDto.getName())
                .slug(SlugGenerator.generateSlug(categoriesDto.getName()))
                .storeDetails(categories.getStoreDetails())
                .subcategories(categories.getSubcategories())
                .build();
        Categories savedCategory = categoryRepository.save(updatedCategory);
        return CategoryResponseDto.builder()
                .id(savedCategory.getId())
                .name(savedCategory.getName())
                .slug(savedCategory.getSlug())
                .storeName(savedCategory.getStoreDetails().getStoreName())
                .storeSlug(savedCategory.getStoreDetails().getStoreSlug())
                .build();
    }

    @Override
    public boolean deleteCategoryById(Long categoryId) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Categories categories = categoryRepository.findByIdAndStoreDetails(categoryId, storeDetails).orElseThrow(
                ()-> new ResourceNotFound("Category not found with id :"+categoryId+" .Hence cannot be deleted.....!!")
        );
        categoryRepository.delete(categories);
        return true;
    }
}
