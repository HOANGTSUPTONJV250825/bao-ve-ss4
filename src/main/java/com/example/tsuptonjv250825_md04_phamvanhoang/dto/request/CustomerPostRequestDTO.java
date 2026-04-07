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

public class CustomerPostRequestDTO {
    @NotBlank(message = "Username khong duoc de trong")
    private String username;
    @Size(max = 100,message = "do dai ten nhom khong duoc vuot qua 100 ky tu")
    private String customerGroups;
    @Size(max = 255,message = "do dai ten dia chi khong duoc vuot qua 255 ky tu")
    private String address;
    @Size(max = 100,message = "do dai ten thanh pho khong duoc vuot qua 100 ky tu")
    private String city;
    @Size(max = 100,message = "do dai ten dat nuoc khong duoc vuot qua 100 ky tu")
    private String country;
}
