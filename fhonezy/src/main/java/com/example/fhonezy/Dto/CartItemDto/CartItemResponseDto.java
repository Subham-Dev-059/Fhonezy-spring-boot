package com.example.fhonezy.Dto.CartItemDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemResponseDto {
    private Long productId;
    private String productTitle;
    private int quantity;
    private BigDecimal price;
}
