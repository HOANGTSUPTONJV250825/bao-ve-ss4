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

public class CustomerGroupRequestDTO {
    @NotBlank(message = "ten nhom khong duoc bo trong")
    @Size(max = 100,message = "ten nhom khong duoc qua 100 ky tu")
    private String groupName;
    private String description;
}
