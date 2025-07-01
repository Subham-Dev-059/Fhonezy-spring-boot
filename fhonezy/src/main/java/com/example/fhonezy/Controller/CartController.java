package com.example.fhonezy.Controller;

import com.example.fhonezy.Dto.CartDto.CartRequestDto;
import com.example.fhonezy.Dto.CartDto.CartResponseDto;
import com.example.fhonezy.Services.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponseDto> createOrUpdateCart(@RequestBody CartRequestDto dto) {
        return ResponseEntity.ok(cartService.createOrUpdateCart(dto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDto> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}

