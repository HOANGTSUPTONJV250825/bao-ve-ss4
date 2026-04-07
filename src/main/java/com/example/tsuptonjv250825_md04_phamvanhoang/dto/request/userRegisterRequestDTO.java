package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.Email;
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
public class userRegisterRequestDTO {
    @NotBlank(message = "username khong duoc de trong")
    @Size(max = 50,message = "do dai username khong duoc vuot qua 50 ky tu")
    private String username;
    @NotBlank(message = "password khong duoc de trong")
    @Size(max = 255,message = "do dai password khong vuot qua 255 ky tu")
    private String password;
    @NotBlank(message = "ho va ten khong duoc de trong")
    @Size(max = 100, message = "do dai ho va ten khong vuot qua 100 ky tu")
    private String fullName;
    @Email(message = "email sai dinh dang")
    @NotBlank(message = "email khong duoc de trong")
    @Size(max = 100, message = "do dai email khong qua 100 ky tu")
    private String email;
    @Size(max = 20,message = "do dai so dien thoai khong qua 20 ky tu")
    private String phoneNumber;
}
