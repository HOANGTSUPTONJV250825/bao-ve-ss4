package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class RoleResponseDTO {
    private Long id;
    private String roleName;
    private String description;
}
