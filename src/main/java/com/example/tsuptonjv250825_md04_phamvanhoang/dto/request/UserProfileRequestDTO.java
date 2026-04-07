package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserProfileRequestDTO {
    @Size(max = 100,message = "ho va ten khong duoc vuot qua 100 ky tu")
    private String fullName;
    @Size(max = 100,message = "email khong duoc vuot qua 100 ky tu")
    private String email;
    @Size(max = 20,message = "so dien thoai khong duoc vuot qua 100 ky tu")
    private String phone;
}
