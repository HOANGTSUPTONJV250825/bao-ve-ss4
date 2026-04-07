package com.example.tsuptonjv250825_md04_phamvanhoang.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
public class Roles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "role_name",length = 50,unique = true,nullable = false)
    private String roleName;
    @Column(name = "description",columnDefinition = "TEXT",nullable = true)
    private String description;
    @OneToMany(mappedBy = "roles",fetch = FetchType.EAGER)
    private Set<UserRoles> userRoles;
}
