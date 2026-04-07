package com.example.tsuptonjv250825_md04_phamvanhoang.service;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import org.springframework.data.domain.Pageable;

public interface UserService {
    responseWrapper<?> getAllUser(Pageable pageable);
    responseWrapper<?> getUserByID(Long id);
    responseWrapper<?> updateUserInfor(Long id, UserUpdateRequestDTO userUpdateRequestDTO);
    responseWrapper<?> updateUserStatus(Long id, UserStatusUpdateRequestDTO request);
    responseWrapper<?> softDeleteUser(Long id);
}
