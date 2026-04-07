package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class UserResponseDTO {
    private Long id;
    private String username;
    private Set<String> roles;
    private String fullName;
    private String email;
    private String phoneNumber;
    private boolean active;
    private boolean emailVerified;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
