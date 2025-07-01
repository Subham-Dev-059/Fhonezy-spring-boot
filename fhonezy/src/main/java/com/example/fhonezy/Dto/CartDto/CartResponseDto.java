package com.example.fhonezy.Dto.CartDto;

import com.example.fhonezy.Dto.CartItemDto.CartItemResponseDto;
import com.example.fhonezy.Dto.StoreSummaryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartResponseDto {
    private Long id;
    private Long userId;
    private StoreSummaryDto store;
    private BigDecimal totalAmount;
    private List<CartItemResponseDto> items;
}
