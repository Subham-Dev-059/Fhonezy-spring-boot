package com.example.fhonezy.Controller;

import com.example.fhonezy.Advices.ApiResponse;
import com.example.fhonezy.Dto.NewStoreRequestDto;
import com.example.fhonezy.Dto.StoreDetailsDto;
import com.example.fhonezy.Services.StoreDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/store")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
public class RegisterNewStoreController {
    private final StoreDetailsService storeDetailsService;

    @PostMapping("/registerStore")
    public ResponseEntity<ApiResponse<StoreDetailsDto>> registerNewStore(@RequestBody NewStoreRequestDto newStoreRequestDto){
        StoreDetailsDto storeDetailsDto = storeDetailsService.registerNewStore(newStoreRequestDto);
        return new ResponseEntity<>(new ApiResponse<>(storeDetailsDto),HttpStatus.CREATED);
    }

    @PutMapping("/activate/{slug}")
    public ResponseEntity<ApiResponse<StoreDetailsDto>> activateStore(@PathVariable String slug){
        StoreDetailsDto storeDetailsDto = storeDetailsService.activateStore(slug);
        return new ResponseEntity<>(new ApiResponse<>(storeDetailsDto), HttpStatus.CREATED);
    }

    @PutMapping("/deactivate/{slug}")
    public ResponseEntity<ApiResponse<StoreDetailsDto>> deactivateStore(@PathVariable String slug){
        try{
            StoreDetailsDto storeDetailsDto = storeDetailsService.deactivateStore(slug);
            return new ResponseEntity<>(new ApiResponse<>(storeDetailsDto), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
