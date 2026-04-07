package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.CustomerGroups;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerGroupRepository extends JpaRepository<CustomerGroups,Long> {
    Optional<CustomerGroups> findByGroupName(String groupName);
    boolean existsById(Long id);
}
