package com.example.tsuptonjv250825_md04_phamvanhoang.repository;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Roles,Long> {
    Roles getRolesByRoleName(String name);
    boolean existsByRoleName(String roleName);
    boolean existsByRoleNameAndIdNot(String roleName,Long id);
}
