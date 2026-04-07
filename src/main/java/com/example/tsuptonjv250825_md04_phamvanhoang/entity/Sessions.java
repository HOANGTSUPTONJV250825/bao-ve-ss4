package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Sessions {
    @Id
    @Column(length = 255, nullable = false)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private Users users;
    @CreationTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH-mm-ss")
    @Column(name = "login_time",nullable = false)
    private LocalDateTime loginTime;
    @UpdateTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH-mm-ss")
    @Column(name = "last_activity_time",nullable = false)
    private LocalDateTime lastActivityTime;
    @Column(name = "expiry_time",nullable = false)
    private LocalDateTime expiryTime;
    @Column(name = "ip_address",length = 45, nullable = true)
    private String ipAddress;
    @Column(name = "user_agent",length = 255,nullable = true)
    private String userAgent;

}
