package com.example.fhonezy.Controller;

import com.example.fhonezy.Advices.ApiResponse;
import com.example.fhonezy.Dto.ProductsDto.ProductRequestDto;
import com.example.fhonezy.Dto.ProductsDto.ProductResponseDto;
import com.example.fhonezy.Dto.ProductsDto.ProductsDto;
import com.example.fhonezy.Services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR') or @isStoreBelongsToLoginUser.matchStoreAndUser()")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/getStoreProducts")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getStoreProducts() {
        List<ProductResponseDto> productResponseDtos = productService.getAllProductsByStoreSlug();
        return new ResponseEntity<>(new ApiResponse<>(productResponseDtos), HttpStatus.FOUND);
    }

    @GetMapping("/getStoreProducts/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> getStoreProductsById(@PathVariable Long id) {
        ProductResponseDto productResponseDto = productService.getProductsByIdAndSlug(id);
        return new ResponseEntity<>(new ApiResponse<>(productResponseDto), HttpStatus.FOUND);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts() {
        List<ProductResponseDto> productResponseDtos = productService.getAllProducts();
        return new ResponseEntity<>(new ApiResponse<>(productResponseDtos), HttpStatus.FOUND);
    }

    @PostMapping("/")
    public ResponseEntity<ApiResponse<ProductResponseDto>> createProducts(@RequestBody ProductRequestDto productRequestDto) {
        return new ResponseEntity<>(new ApiResponse<>(productService.createProducts(productRequestDto)), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> createProducts(@RequestBody ProductRequestDto productRequestDto, @PathVariable Long id) {
        return new ResponseEntity<>(new ApiResponse<>(productService.updateProductById(productRequestDto, id)), HttpStatus.CREATED);
    }
}

