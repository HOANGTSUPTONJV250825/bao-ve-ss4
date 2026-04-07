package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import com.example.tsuptonjv250825_md04_phamvanhoang.enums.CustomerStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class CustomerResponseDTO {
    private Long id;
    private String username;
    private String customerGroups;
    private String address;
    private String city;
    private String country;
    private CustomerStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
