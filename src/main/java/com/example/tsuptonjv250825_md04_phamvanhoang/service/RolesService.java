package com.example.tsuptonjv250825_md04_phamvanhoang.service;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import org.springframework.data.domain.Pageable;

public interface RolesService {
    responseWrapper<?> getAllRole(Pageable pageable);
    responseWrapper<?> createRoles(RolesRequestDTO requestDTO);
    responseWrapper<?> updateRoleInfor(Long id, RolesRequestDTO requestDTO);
    responseWrapper<?> deleteRole(Long id);
}
