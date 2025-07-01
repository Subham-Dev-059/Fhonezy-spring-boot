package com.example.fhonezy.Dto.CartDto;

import com.example.fhonezy.Dto.CartItemDto.CartItemRequestDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartRequestDto {
    private Long userId; // or session ID for guest
    private List<CartItemRequestDto> items;
}