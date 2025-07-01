package com.example.fhonezy.Dto.OrderDto;

import com.example.fhonezy.Dto.OrderItemDto.OrderItemRequestDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequestDto {
    private Long userId;
    private String shippingAddress;
    private String paymentMethod;
    private List<OrderItemRequestDto> orderItems;
}
