package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryRequestDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryResponseDto;
import com.example.fhonezy.Entities.Categories;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.SubCategories;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.CategoryRepository;
import com.example.fhonezy.Repository.SubCategoryRepository;
import com.example.fhonezy.Services.StoreDetailsService;
import com.example.fhonezy.Services.SubCategoryService;
import com.example.fhonezy.Utils.SlugGenerator;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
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
    public SubCategoryResponseDto getSubCategoriesById(Long subCategoryId) {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            SubCategories subCategories = subCategoryRepository.findById(subCategoryId).orElseThrow(
                    ()-> new ResourceNotFound("Subcategory not found with id: "+subCategoryId)
            );
            return modelMapper.map(subCategories, SubCategoryResponseDto.class);
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        SubCategories subCategories = subCategoryRepository.findByIdAndStoreDetails(subCategoryId, storeDetails).orElseThrow(
                ()-> new ResourceNotFound("Subcategory not found with id: "+subCategoryId)
        );
        return modelMapper.map(subCategories, SubCategoryResponseDto.class);
    }

    @Override
    public List<SubCategoryResponseDto> getAllSubCategories() {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            List<SubCategories> subCategories = subCategoryRepository.findAll();
            return subCategories.stream().map(subCategories1 -> modelMapper.map(subCategories1, SubCategoryResponseDto.class)).collect(Collectors.toList());
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        List<SubCategories> subCategories = subCategoryRepository.findByStoreDetails(storeDetails);
        return subCategories.stream().map(subCategories1 -> modelMapper.map(subCategories1, SubCategoryResponseDto.class)).collect(Collectors.toList());
    }

    @Override
    public SubCategoryResponseDto createSubCategories(SubCategoryRequestDto subCategoryRequestDto) {
//        SubCategories subCategories = modelMapper.map(subCategoryRequestDto, SubCategories.class);
        Categories categories = categoryRepository.findById(subCategoryRequestDto.getCategoryId()).orElseThrow(
                ()->new ResourceNotFound("Category Not Found with id : " + subCategoryRequestDto.getCategoryId())
        );
        if(!Objects.equals(categories.getStoreDetails().getId(), storeDetailsService.findByStoreHeader().getId())){
            throw new ResourceNotFound("Category not found with category name "+ categories.getName() + " for this store.....!!");
        }
        SubCategories savingSubCategory = SubCategories.builder()
                .name(subCategoryRequestDto.getName())
                .slug(SlugGenerator.generateSlug(subCategoryRequestDto.getName()))
                .storeDetails(storeDetailsService.findByStoreHeader())
                .category(categories)
                .build();
        SubCategories savedSubCategory = subCategoryRepository.save(savingSubCategory);
        return modelMapper.map(savedSubCategory, SubCategoryResponseDto.class);
    }

    @Override
    public SubCategoryResponseDto partialUpdateSubCategoriesById(Map<String, Object> subCategory, Long subCategoryId) {
        return null;
    }

    @Override
    public SubCategoryResponseDto updateSubCategoryById(SubCategoryRequestDto subCategoryRequestDto, Long subCategoryId) {
        return null;
    }

    @Override
    public boolean deleteSubCategoryById(Long subCategoryId) {
        return false;
    }
}
