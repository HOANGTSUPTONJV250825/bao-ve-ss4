package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerGroupRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.CustomerGroupService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer-groups")
public class CustomerGroupController {
    @Autowired
    private CustomerGroupService customerGroupService;

    @PostMapping
    public ResponseEntity<responseWrapper<?>> createCustomerGroup(@Valid @RequestBody CustomerGroupRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerGroupService.createCustomerGroup(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);
    }

    @GetMapping
    public ResponseEntity<responseWrapper<?>> getAllCustomerGroup(Pageable pageable){
        responseWrapper<?> responseWrapper = customerGroupService.getAllCustomerGroup(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> deleteCustomerGroup(@PathVariable Long id){
        responseWrapper<?> responseWrapper = customerGroupService.deleteCustomerGroup(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> updateCustomerGroup(@PathVariable Long id,@Valid @RequestBody CustomerGroupRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerGroupService.updateCustomerGroup(id,requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
}
