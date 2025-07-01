package com.example.fhonezy.Controller;

import com.example.fhonezy.Dto.OrderDto.OrderRequestDto;
import com.example.fhonezy.Dto.OrderDto.OrderResponseDto;
import com.example.fhonezy.Services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR') or @isStoreBelongsToLoginUser.matchStoreAndUser()")
public class OrderController {

    private final OrderService orderService;

//    @PreAuthorize("#dto.userId == authentication.name or hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto dto) {
        return ResponseEntity.ok(orderService.placeOrder(dto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderResponseDto>> getUserOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
    }
}

