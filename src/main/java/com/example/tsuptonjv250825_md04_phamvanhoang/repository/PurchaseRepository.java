package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Purchases;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PurchaseRepository extends JpaRepository<Purchases,Long> {
    List<Purchases> findByCustomersId(Long customerId);
    Optional<Purchases> findByIdAndCustomersId(Long purchaseId, Long customerId);
    void deleteByIdAndCustomersId(Long purchaseId, Long customerId);
}
