package com.example.fhonezy.Services.Auth;

import com.example.fhonezy.Dto.LoginDto;
import com.example.fhonezy.Dto.ResponseDto;
import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;
import com.example.fhonezy.JwtUtil.JwtService;
import com.example.fhonezy.Repository.UserRepository;
import com.example.fhonezy.Services.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {
    private final JwtService jwtService;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;

    public ResponseDto login(LoginDto loginDto){
        System.out.println("Login--------->");
        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
            );
            System.out.println("Authentication------>>>");
            User user = (User) authentication.getPrincipal();
            System.out.println(user);
//            UserDto userDto = modelMapper.map(user, UserDto.class);
            String token = jwtService.generateAccessToken(user);
            String refreshToken = jwtService.generateRefreshToken(user);

            return ResponseDto.builder()
                    .id(user.getId())
                    .token(token)
                    .refreshToken(refreshToken)
                    .build();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }



    }
}
