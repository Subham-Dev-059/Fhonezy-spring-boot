package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;
import com.example.fhonezy.Exception.UserAlreadyExistsException;
import com.example.fhonezy.Repository.UserRepository;
import com.example.fhonezy.Services.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Override
    public UserDto findByUsername(UserDto userDto) {
        return null;
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        return null;
    }

    @Override
    public User getUserById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(()->
                new RuntimeException("User Not Found With Id: "+userId)
                );
        return user;
    }

    @Override
    public void checkIfUserExistByEmail(UserDto userDto) {
        userRepository.findByEmail(userDto.getEmail())
                .ifPresent(user -> {
                    throw new UserAlreadyExistsException("User with email " + userDto.getEmail() + " already exists");
                });
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new IllegalStateException("User password is missing for user: " + username);
        }

        return user;
    }

}
