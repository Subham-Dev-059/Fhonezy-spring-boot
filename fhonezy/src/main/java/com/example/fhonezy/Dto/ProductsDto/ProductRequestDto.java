package com.example.fhonezy.Dto.ProductsDto;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequestDto {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private int stock;
    private Long subcategoryId;
}
