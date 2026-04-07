package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserRoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import com.example.tsuptonjv250825_md04_phamvanhoang.enums.CustomerStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends JpaRepository<Customers,Long> {
    boolean existsByUsers(Users users);
    @Query("""
        SELECT new com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerResponseDTO(
            c.id,
            u.username,
            cg.groupName,
            c.address,
            c.city,
            c.country,
            c.status,
            c.createdAt,
            c.updatedAt
        )
        FROM Customers c
        JOIN c.users u
        JOIN c.customerGroups cg
        WHERE (:fullName IS NULL OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :fullName, '%')))
        AND (:groupName IS NULL OR LOWER(cg.groupName) LIKE LOWER(CONCAT('%', :groupName, '%')))
    """)
    Page<CustomerResponseDTO> findCustomers(@Param("fullName") String fullName,
                                            @Param("groupName") String groupName,
                                            Pageable pageable);
    boolean existsByIdAndUsersUsername(Long id,String username);
    boolean existsByCustomerGroups_Id(Long id);
}
