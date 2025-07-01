package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.OrderDto.OrderRequestDto;
import com.example.fhonezy.Dto.OrderDto.OrderResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto placeOrder(OrderRequestDto request);
    List<OrderResponseDto> getOrdersByUserId(Long userId);
}
