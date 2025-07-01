package com.example.fhonezy.Controller.Auth;

import com.example.fhonezy.Dto.LoginDto;
import com.example.fhonezy.Dto.ResponseDto;
import com.example.fhonezy.Services.Auth.LoginService;
import com.example.fhonezy.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;
    @PostMapping("/login")
    public ResponseEntity<ResponseDto> login(@RequestBody LoginDto loginDto){
        try {
            return ResponseEntity.ok(loginService.login(loginDto));
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
