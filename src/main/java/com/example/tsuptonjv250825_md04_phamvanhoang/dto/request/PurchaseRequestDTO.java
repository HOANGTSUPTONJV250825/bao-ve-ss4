package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;



import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class PurchageRequestDTO {
    private BigDecimal totalAmount;
    private String currency;
    private String paymentMethod;
    private String note;
}
