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
public class UserLoginRequestDTO {
    @NotBlank(message = "username khong duoc de trong")
    private String username;
    @NotBlank(message = "password khong duoc de trong")
    private String password;
}
