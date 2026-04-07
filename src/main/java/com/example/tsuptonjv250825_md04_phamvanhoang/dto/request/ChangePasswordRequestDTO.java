package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class ChangePasswordRequestDTO {
    @NotBlank(message = "mat khau khong duoc de trong")
    private String oldPassword;
    @NotBlank(message = "mat khau khong duoc de trong")
    private String newPassword;
    @NotBlank(message = "mat khau khong duoc de trong")
    private String confirmPassword;
}
