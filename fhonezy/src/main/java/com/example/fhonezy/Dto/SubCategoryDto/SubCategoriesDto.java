package com.example.fhonezy.Dto.SubCategoryDto;

import com.example.fhonezy.Dto.CategoryDto.CategoriesDto;
import com.example.fhonezy.Dto.ProductsDto.ProductsDto;
import com.example.fhonezy.Dto.StoreSummaryDto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubCategoriesDto {
    private Long id;

    private String name;

    private String slug;
    @JsonIgnore
    private CategoriesDto category;
    @JsonIgnore
    private List<ProductsDto> products;

    private StoreSummaryDto storeDetails;

}
