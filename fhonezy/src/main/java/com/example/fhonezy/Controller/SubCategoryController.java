package com.example.fhonezy.Controller;

import com.example.fhonezy.Advices.ApiResponse;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryRequestDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoryResponseDto;
import com.example.fhonezy.Services.SubCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subCategory")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR') or @isStoreBelongsToLoginUser.matchStoreAndUser()")
public class SubCategoryController {

    private final SubCategoryService subCategoryService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<SubCategoryResponseDto>>> getAllCategories(){
        List<SubCategoryResponseDto> subCategoriesDtos = subCategoryService.getAllSubCategories();
        return new ResponseEntity<>(new ApiResponse<>(subCategoriesDtos), HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SubCategoryResponseDto>> getSubCategoriesById(@PathVariable Long id){
        SubCategoryResponseDto subCategoriesDtos = subCategoryService.getSubCategoriesById(id);
        return new ResponseEntity<>(new ApiResponse<>(subCategoriesDtos), HttpStatus.FOUND);
    }

    @PostMapping("/")
    public ResponseEntity<ApiResponse<SubCategoryResponseDto>> getSubCategoriesById(@RequestBody SubCategoryRequestDto subCategoryRequestDto){
        SubCategoryResponseDto subCategoryResponseDto = subCategoryService.createSubCategories(subCategoryRequestDto);
        return new ResponseEntity<>(new ApiResponse<>(subCategoryResponseDto), HttpStatus.FOUND);
    }
}
