package com.example.fhonezy.Dto.ProductsDto;

import com.example.fhonezy.Dto.*;
import com.example.fhonezy.Dto.BrandDto.BrandDto;
import com.example.fhonezy.Dto.ProductImgDto.ProductImgDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.example.fhonezy.Dto.TagDto.TagDto;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductsDto {
    private Long id;

    private String title;

    private String slug;

    private String description;

    private BigDecimal price;

    private int stock;

    private SubCategoriesDto subcategory;

    private StoreDetailsDto storeDetails;

    private BrandDto brand;

    private List<ProductImgDto> images;

    private Set<TagDto> tags;
}
