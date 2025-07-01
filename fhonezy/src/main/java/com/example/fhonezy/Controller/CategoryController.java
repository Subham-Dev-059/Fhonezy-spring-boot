package com.example.fhonezy.Controller;

import com.example.fhonezy.Advices.ApiResponse;
import com.example.fhonezy.Dto.CategoryDto.CategoriesDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryRequestDto;
import com.example.fhonezy.Dto.CategoryDto.CategoryResponseDto;
import com.example.fhonezy.Services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR') or @isStoreBelongsToLoginUser.matchStoreAndUser()")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<CategoryResponseDto>>> getAllCategories(){
        List<CategoryResponseDto> categoriesDtos = categoryService.getAllCategories();
        return new ResponseEntity<>(new ApiResponse<>(categoriesDtos), HttpStatus.OK);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryResponseDto>> getCategoriesById(@PathVariable Long categoryId){
        CategoryResponseDto categoriesDtos = categoryService.getCategoriesById(categoryId);
        return new ResponseEntity<>(new ApiResponse<>(categoriesDtos), HttpStatus.OK);
    }

    @PostMapping("/")

    public ResponseEntity<ApiResponse<CategoryResponseDto>> createCategory(@RequestBody CategoryRequestDto categoriesDto){
        return new ResponseEntity<>(new ApiResponse<>(categoryService.createCategories(categoriesDto)), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDto>> updateCategory(@RequestBody CategoryRequestDto categoriesDto, @PathVariable Long id){
        return new ResponseEntity<>(new ApiResponse<>(categoryService.updateCategoryById(categoriesDto, id)), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDto>> partialUpdateCategory(@RequestBody Map<String, Object> categoriesDto, @PathVariable Long id){
        return new ResponseEntity<>(new ApiResponse<>(categoryService.partialUpdateCategoriesById(categoriesDto, id)), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteCategoryById(@PathVariable Long id){
        return new ResponseEntity<>(new ApiResponse<Boolean>(categoryService.deleteCategoryById(id)), HttpStatus.OK);
    }
}
