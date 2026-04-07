package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class UserUpdateRequestDTO {
    @Size(max = 100,message = "ho va ten khong vuot qua 100 ky tu")
    private String fullName;
    @Email(message = "email sai dinh dang")
    @Size(max = 100,message = "email khong vuot qua 100 ky tu")
    private String email;
    @Size(max = 20,message = "so dien thoai khong vuot qua 100 ky tu")
    private String phoneNumber;

}
