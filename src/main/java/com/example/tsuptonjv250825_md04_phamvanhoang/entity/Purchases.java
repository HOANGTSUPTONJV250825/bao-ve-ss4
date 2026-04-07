package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.example.tsuptonjv250825_md04_phamvanhoang.enums.PurchaseStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Purchases {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customers customers;
    @CreationTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "purchase_date",nullable = false)
    private LocalDateTime purchageDate;
    @Column(name = "total_amount",nullable = false,precision = 15,scale = 2)
    private BigDecimal totalAmount;
    @Column(name = "currency",length = 10,nullable = false)
    private String currency = "VND";
    @Column(name = "payment_method",length = 50,nullable = true)
    private String paymentMethod;
    @Column(name = "status",nullable = false)
    @Enumerated(EnumType.STRING)
    private PurchaseStatus status = PurchaseStatus.COMPLETED;
    @Column(name = "note",columnDefinition = "TEXT",nullable = true)
    private String note;

}
