package com.example.fhonezy.Services.Auth;

import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;
import com.example.fhonezy.Entities.enums.RoleEnum;
import com.example.fhonezy.Repository.UserRepository;
import com.example.fhonezy.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SignUpService {
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UserService userService;

    public UserDto signUp(UserDto userDto){
        userService.checkIfUserExistByEmail(userDto);
        User user = modelMapper.map(userDto, User.class);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        Set<RoleEnum> rolesFromRequest = userDto.getRoles(); // assuming it's a Set<String>
        Set<RoleEnum> finalRoles = new HashSet<RoleEnum>(rolesFromRequest);
        finalRoles.add(RoleEnum.valueOf(RoleEnum.USER.name())); // Add default role
        user.setRoles(finalRoles);
        System.out.println("Encoded password: " + user.getPassword());
        User savedUser = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }
}
