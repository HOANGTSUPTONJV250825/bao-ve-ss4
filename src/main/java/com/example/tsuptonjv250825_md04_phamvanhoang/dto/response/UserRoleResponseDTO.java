package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class UserRoleResponseDTO {
    private Long id;
    private String username;
    private String roleName;
    private LocalDateTime assignedAt;
}
