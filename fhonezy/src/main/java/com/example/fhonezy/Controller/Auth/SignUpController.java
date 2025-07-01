package com.example.fhonezy.Controller.Auth;

import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Services.Auth.SignUpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class SignUpController {
    private final SignUpService signUpService;

    @PostMapping("/signUp")
    public ResponseEntity<UserDto> signUp(@Valid @RequestBody UserDto userDto){
        try {
            return ResponseEntity.ok(signUpService.signUp(userDto));
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
