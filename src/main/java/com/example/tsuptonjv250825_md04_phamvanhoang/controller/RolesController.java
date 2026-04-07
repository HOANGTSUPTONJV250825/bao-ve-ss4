package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.RolesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/roles")
public class RolesController {
    @Autowired
    private RolesService rolesService;

    @GetMapping
    public ResponseEntity<responseWrapper<?>> getAllRole(Pageable pageable){
        responseWrapper<?> responseWrapper = rolesService.getAllRole(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PostMapping
    public ResponseEntity<responseWrapper<?>> createRoles(@Valid @RequestBody RolesRequestDTO requestDTO) {
        responseWrapper<?> responseWrapper = rolesService.createRoles(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> updateRoleInfor(@PathVariable Long id,@Valid @RequestBody RolesRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = rolesService.updateRoleInfor(id,requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> deleteRole(@PathVariable Long id){
        responseWrapper<?> responseWrapper = rolesService.deleteRole(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
}
