package com.example.fhonezy.Dto;

import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.enums.PermissionEnum;
import com.example.fhonezy.Entities.enums.RoleEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    @NotBlank(message = "First Name is required")
    private String first_name;
    @NotBlank(message = "Last Name is required")
    private String last_name;
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Username is required")
    private String username;
    @Column(unique = true, nullable = false)
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank
    @Size(min = 6, message = "Contact Number must be at least 10 digits long")
    private String contact_no;
    @NotBlank
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;
    @JsonIgnore
    private Set<StoreDetailsDto> stores;
//    @JsonIgnore
//    private Set<StoreSummaryDto> stores;
    private Set<RoleEnum> roles;
    private Set<PermissionEnum> permissions;
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        Set<SimpleGrantedAuthority> authorities = roles.stream().map(
//                role1 -> new SimpleGrantedAuthority("ROLES_"+role1.name())
//        ).collect(Collectors.toSet());
//        return authorities;
//    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UserDto userDto)) return false;
        return Objects.equals(id, userDto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
