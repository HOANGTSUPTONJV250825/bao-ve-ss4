package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Long> {
    Users getUsersByUsername(String username);
    Optional<Users> findByUsername(String username);
    boolean existsByUsername(String username);
}
