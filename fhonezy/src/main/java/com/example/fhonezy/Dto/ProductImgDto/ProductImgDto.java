package com.example.fhonezy.Dto.ProductImgDto;

import com.example.fhonezy.Entities.Products;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductImgDto {
    private Long id;
    private String imageUrl;
    private Products product;
}
