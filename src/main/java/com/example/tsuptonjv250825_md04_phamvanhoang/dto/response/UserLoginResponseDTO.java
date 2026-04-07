package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import lombok.*;

import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class UserLoginResponseDTO {
    private String userName;
    private String fullName;
    private String typeToken;
    private String token;
    private Set<String> roles;
}
