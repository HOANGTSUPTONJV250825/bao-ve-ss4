package com.example.tsuptonjv250825_md04_phamvanhoang.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class PurchaseRequestDTO {
    @NotNull(message = "tong so tien khong duoc de trong")
    @Digits(integer = 13, fraction = 2, message = "tong so tien toi da 13 so nguyen va 2 so thap phan")
    private BigDecimal totalAmount;
    @Size(max = 10,message = "don vi tien te khong duoc lon hon 10 ky tu")
    private String currency;
    @Size(max = 50,message = "phuong thuc thanh toan khong duoc lon hon 50 ky tu")
    private String paymentMethod;
    private String note;
}
