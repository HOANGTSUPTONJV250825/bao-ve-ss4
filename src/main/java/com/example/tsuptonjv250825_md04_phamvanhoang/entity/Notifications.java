package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Notifications {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private Users users;
    @Column(name = "message",columnDefinition = "TEXT",nullable = false)
    private String message;
    @Column(name = "type", length = 100, nullable = true)
    private String type;
    @Column(name = "target_url",length = 255,nullable = true)
    private String targetUrl;
    @Column(name = "is_read",nullable = false)
    private boolean isRead = false;
    @CreationTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "created_at",nullable = false)
    private LocalDateTime createdAt;

}
