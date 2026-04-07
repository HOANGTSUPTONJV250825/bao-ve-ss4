package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserRoleUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.UserRoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-roles")
public class UserRoleController {
    @Autowired
    private UserRoleService userRoleService;
    @GetMapping
    public ResponseEntity<responseWrapper<?>> getAllUserRole(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String roleName
    ){
        responseWrapper<?> responseWrapper = userRoleService.getAllUserRole(page,size,roleName,username);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @GetMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> getUserRoleById(@PathVariable Long id){
        responseWrapper<?> responseWrapper = userRoleService.getUserRoleById(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> updateUserRoleById(@PathVariable Long id,@Valid @RequestBody UserRoleUpdateRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = userRoleService.updateUserRoleById(id,requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
}
