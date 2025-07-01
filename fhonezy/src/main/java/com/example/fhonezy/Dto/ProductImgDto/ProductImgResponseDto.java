package com.example.fhonezy.Dto.ProductImgDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductImgResponseDto {
    private Long id;
    private String imageUrl;
    private Long productId;
    private String productTitle; // Optional - from Products entity
}
