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

public class RolesRequestDTO {
    @NotBlank(message = "khong duoc de trong ten vai tro")
    @Size(max = 50,message = "ten vai tro khong duoc lon hon 50 ky tu")
    private String roleName;
    private String description;
}
