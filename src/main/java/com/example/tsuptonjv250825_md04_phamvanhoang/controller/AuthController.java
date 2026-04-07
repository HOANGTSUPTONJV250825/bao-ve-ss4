package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.ChangePasswordRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserLoginRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserProfileRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.userRegisterRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserLoginResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody userRegisterRequestDTO userRegisterRequestDTO){
        responseWrapper<?> responseWrapper = authService.register(userRegisterRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody UserLoginRequestDTO userLoginRequestDTO){
        UserLoginResponseDTO userLoginResponseDTO = authService.login(userLoginRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper.success(userLoginResponseDTO,"Dang nhap thanh cong",HttpStatus.OK.value()));
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(){
        responseWrapper<?> responseWrapper = authService.getCurrentUserProfile();
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@Valid @RequestBody UserProfileRequestDTO userProfileRequestDTO){
        responseWrapper<?> responseWrapper = authService.updateCurrentUserProfile(userProfileRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/change-password")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = authService.changePassword(requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
}
