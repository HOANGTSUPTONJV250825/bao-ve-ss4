package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import com.example.tsuptonjv250825_md04_phamvanhoang.enums.CustomerStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.swing.*;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class CustomerStatusUpdateRequestDTO {
    private CustomerStatus status;
}
