package com.example.fhonezy.JwtUtil;

import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;

import javax.crypto.SecretKey;

public interface JwtService {
    SecretKey getSecretKey();
    String generateAccessToken(User user);
    String generateRefreshToken(User user);
    Long getUserIdFromToken(String token);
}
