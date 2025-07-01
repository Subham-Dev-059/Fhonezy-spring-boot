package com.example.fhonezy.Dto.ProductsDto;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponseDto {

    private Long id;
    private String title;
    private String slug;
    private String description;
    private BigDecimal price;
    private int stock;

    private Long subcategoryId;
    private String subcategoryName;

    private Long categoryId;
    private String categoryName;

    private String storeName;
    private String storeSlug;
}
