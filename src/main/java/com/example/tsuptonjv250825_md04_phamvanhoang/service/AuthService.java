package com.example.tsuptonjv250825_md04_phamvanhoang.service;


import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.ChangePasswordRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserLoginRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserProfileRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.userRegisterRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserLoginResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;

public interface AuthService {
    responseWrapper<?> register(userRegisterRequestDTO userRegisterRequestDTO);
    UserLoginResponseDTO login(UserLoginRequestDTO userLoginRequestDTO);
    responseWrapper<?> getCurrentUserProfile();
    responseWrapper<?> updateCurrentUserProfile(UserProfileRequestDTO userProfileRequestDTO);
    responseWrapper<?> changePassword(ChangePasswordRequestDTO requestDTO);
}
