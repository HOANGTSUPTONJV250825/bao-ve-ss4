package com.example.tsuptonjv250825_md04_phamvanhoang.controller;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerPostRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.PurchaseRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<responseWrapper<?>> createCustomer(@Valid @RequestBody CustomerPostRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerService.createCustomer(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);
    }

    @GetMapping
    public ResponseEntity<responseWrapper<?>> getAllCustomer(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "10") int size,
                                                             @RequestParam(required = false) String fullName,
                                                             @RequestParam(required = false) String groupName
                                                             ){
        responseWrapper<?> responseWrapper = customerService.getAllCustomer(page,size,fullName,groupName);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('STAFF') or @customerSecurity.isOwner(#id)")
    public ResponseEntity<responseWrapper<?>> getCustomerById(@PathVariable Long id){
        responseWrapper<?> responseWrapper = customerService.getCustomerById(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('STAFF') or @customerSecurity.isOwner(#id)")
    public ResponseEntity<responseWrapper<?>> updateCustomerById(@PathVariable Long id,@Valid @RequestBody CustomerUpdateRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerService.updateCustomerById(id,requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<responseWrapper<?>> updateCustomerStatusById(@PathVariable Long id,
                                                                       @RequestBody CustomerStatusUpdateRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerService.updateStatusCustomerById(id,requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<responseWrapper<?>> softDeleteCustomerById(@PathVariable Long id){
        responseWrapper<?> responseWrapper = customerService.softDeleteCustomerById(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PostMapping("/{id}/purchases")
    public ResponseEntity<responseWrapper<?>> createPurchageById(@PathVariable Long id,@Valid @RequestBody PurchaseRequestDTO requestDTO){
        responseWrapper<?> responseWrapper = customerService.createCustomerPurchase(id,requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseWrapper);
    }

    @GetMapping("/{id}/purchases")
    public ResponseEntity<responseWrapper<?>> getAllPurchaseByCustomerId(@PathVariable Long id){
        responseWrapper<?> responseWrapper = customerService.getAllPurchaseByCustomerId(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @PutMapping("/{id}/purchases/{purchaseId}")
    public ResponseEntity<responseWrapper<?>> updatePurchase(
            @PathVariable Long id,
            @PathVariable Long purchaseId,
            @Valid @RequestBody PurchaseRequestDTO dto
    ){
        responseWrapper<?> responseWrapper = customerService.updatePurChaseByIdAndCustomerId(id,purchaseId,dto);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }

    @DeleteMapping("/{id}/purchases/{purchaseId}")
    public ResponseEntity<responseWrapper<?>> deletePurchase(
            @PathVariable Long id,
            @PathVariable Long purchaseId
    ){
        responseWrapper<?> responseWrapper = customerService.deletePurchaseByIdAndCustomerId(id,purchaseId);
        return ResponseEntity.status(HttpStatus.OK).body(responseWrapper);
    }
}
