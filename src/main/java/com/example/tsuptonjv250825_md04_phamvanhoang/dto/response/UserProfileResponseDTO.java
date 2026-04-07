package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import lombok.*;

import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class UserProfileResponseDTO {

        private Long id;
        private String username;
        private String fullName;
        private String email;
        private Set<String> roles;


}
