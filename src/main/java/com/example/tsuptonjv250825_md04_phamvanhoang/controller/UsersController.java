package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.UserService;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UsersController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<responseWrapper<?>> getAllUser(Pageable pageable){
        responseWrapper<?> responseWrapper = userService.getAllUser(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
    @GetMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> getUserNameByID(@PathVariable Long id){
        responseWrapper<?> responseWrapper = userService.getUserByID(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> updateUserInfor(@PathVariable Long id, @Valid @RequestBody UserUpdateRequestDTO userUpdateRequestDTO){
        responseWrapper<?> responseWrapper = userService.updateUserInfor(id,userUpdateRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<responseWrapper<?>> updateUserStatus(@PathVariable Long id, @RequestBody UserStatusUpdateRequestDTO request) {
        responseWrapper<?> responseWrapper = userService.updateUserStatus(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> softDeleteUser(@PathVariable Long id){
        responseWrapper<?> responseWrapper = userService.softDeleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }


}
