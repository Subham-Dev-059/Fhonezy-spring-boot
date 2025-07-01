package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.ProductsDto.ProductRequestDto;
import com.example.fhonezy.Dto.ProductsDto.ProductResponseDto;
import com.example.fhonezy.Dto.ProductsDto.ProductsDto;

import java.util.List;
import java.util.Map;


public interface ProductService {
    List<ProductResponseDto> getAllProductsByStoreSlug();
    ProductResponseDto getProductsByIdAndSlug(Long id);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto createProducts(ProductRequestDto productRequestDto);
    ProductResponseDto partialUpdateProductsById(Map<String, Object> productDto, Long productId);
    ProductResponseDto updateProductById(ProductRequestDto productRequestDto, Long productId);
    boolean deleteProductById(Long productId);

}
