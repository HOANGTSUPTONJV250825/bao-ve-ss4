package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "username",length = 50,nullable = false,unique = true)
    private String username;
    @Column(name = "password_hash",length = 255,nullable = false)
    private String passwordHash;
    @Column(name = "email",length = 100,unique = true,nullable = false)
    private String email;
    @Column(name = "full_name",length = 100,nullable = false)
    private String fullName;
    @Column(name = "phone_number",length = 20,nullable = true)
    private String phoneNumber;
    @Column(name = "is_active",nullable = false)
    private boolean isActive = true;
    @Column(name = "email_verified",nullable = false)
    private boolean emailVerified = false;
    @CreationTimestamp
    @Column(name = "created_at",nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createAt;
    @UpdateTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_at",nullable = false)
    private LocalDateTime updateAt;
    @OneToMany(mappedBy = "users",fetch = FetchType.EAGER)
    private Set<UserRoles> userRoles;
    @OneToOne(mappedBy = "users")
    private Customers customers;
    @OneToOne(mappedBy = "users")
    private Sessions sessions;
    @OneToMany(mappedBy = "users")
    private List<Notifications> notifications;
}
