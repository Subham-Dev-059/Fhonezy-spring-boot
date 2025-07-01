package com.example.fhonezy.Services;


import com.example.fhonezy.Dto.CartDto.CartRequestDto;
import com.example.fhonezy.Dto.CartDto.CartResponseDto;

public interface CartService {
    CartResponseDto createOrUpdateCart(CartRequestDto cartRequestDto);
    CartResponseDto getCartByUserId(Long userId);
    void clearCart(Long userId);
}

