package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.enums.PurchaseStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class PurchaseResponseDTO {
    private Long id;
    private String username;
    private LocalDateTime purchageDate;
    private BigDecimal totalAmount;
    private String currency;
    private String paymentMethod;
    private PurchaseStatus status;
    private String note;
}
