package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.example.tsuptonjv250825_md04_phamvanhoang.enums.CustomerStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Customers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id",unique = true,nullable = false)
    private Users users;
    @ManyToOne
    @JoinColumn(name = "group_id", nullable = true)
    private CustomerGroups customerGroups;
    @Column(name = "address",length = 255,nullable = true)
    private String address;
    @Column(name = "city",length = 100,nullable = true)
    private String city;
    @Column(name = "country",length = 100,nullable = true)
    private String country;
    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private CustomerStatus status = CustomerStatus.ACTIVE;
    @CreationTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "created_at",nullable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "updated_at",nullable = false)
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "customers")
    private Set<Purchases> purchases;
}
