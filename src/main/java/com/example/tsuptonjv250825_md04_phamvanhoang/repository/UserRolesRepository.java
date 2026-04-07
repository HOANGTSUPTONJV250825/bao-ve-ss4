package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserRoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRolesRepository extends JpaRepository<UserRoles,Long> {
    void deleteByRolesId(Long id);
    @Query("""
        SELECT new com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserRoleResponseDTO(
            ur.id,
            u.username,
            r.roleName,
            ur.assignedAt
        )
        FROM UserRoles ur
        JOIN ur.users u
        JOIN ur.roles r
        WHERE (:username IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :username, '%')))
        AND (:roleName IS NULL OR LOWER(r.roleName) LIKE LOWER(CONCAT('%', :roleName, '%')))
    """)
    Page<UserRoleResponseDTO> findUserRoles(@Param("username") String username,
                                            @Param("roleName") String roleName,
                                            Pageable pageable);
}
