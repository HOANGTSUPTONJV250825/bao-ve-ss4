package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class UserRoleUpdateRequestDTO {
    @NotBlank(message = "ten vai tro khong duoc de trong")
    @Size(max = 50,message = "ten vai tro khong duoc vuot qua 50 ky tu")
    private String roleName;
}
