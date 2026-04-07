package com.example.tsuptonjv250825_md04_phamvanhoang.service;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserRoleUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import org.springframework.data.domain.Pageable;

public interface UserRoleService {
    responseWrapper<?> getAllUserRole(int page,int size,String roleName,String username);
    responseWrapper<?> getUserRoleById(Long id);
    responseWrapper<?> updateUserRoleById(Long id, UserRoleUpdateRequestDTO requestDTO);
    responseWrapper<?> deleteUserRoleById(Long id);
}
