package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;

public interface UserService{

    UserDto findByUsername(UserDto userDto);
    UserDto createUser(UserDto userDto);

    User getUserById(Long userId);

    void checkIfUserExistByEmail(UserDto userDto);
}
