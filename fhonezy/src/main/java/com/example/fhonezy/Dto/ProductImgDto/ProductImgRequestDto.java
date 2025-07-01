package com.example.fhonezy.Dto.ProductImgDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductImgRequestDto {
    private String imageUrl;
    private Long productId;
}
