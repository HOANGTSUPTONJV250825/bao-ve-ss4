package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class CustomerGroups {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "group_name",length = 100,unique = true,nullable = false)
    private String groupName;
    @Column(name = "description",columnDefinition = "TEXT",nullable = true)
    private String description;
    @CreationTimestamp
    @Column(name = "created_at",nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "updated_at",nullable = false)
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "customerGroups",fetch = FetchType.LAZY)
    private Set<Customers> customers;
}
