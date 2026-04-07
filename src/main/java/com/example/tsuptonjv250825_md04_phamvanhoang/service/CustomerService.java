package com.example.tsuptonjv250825_md04_phamvanhoang.service;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerPostRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.PurchaseRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;

import java.awt.print.Pageable;

public interface CustomerService {
    responseWrapper<?> createCustomer(CustomerPostRequestDTO requestDTO);
    responseWrapper<?> getAllCustomer(int page,int size,String fullName,String groupName);
    responseWrapper<?> getCustomerById(Long id);
    responseWrapper<?> updateCustomerById(Long id, CustomerUpdateRequestDTO requestDTO);
    responseWrapper<?> updateStatusCustomerById(Long id, CustomerStatusUpdateRequestDTO requestDTO);
    responseWrapper<?> softDeleteCustomerById(Long id);
    responseWrapper<?> createCustomerPurchase(Long id, PurchaseRequestDTO requestDTO);
    responseWrapper<?> getAllPurchaseByCustomerId(Long id);
    responseWrapper<?> updatePurChaseByIdAndCustomerId(Long id,Long purchageId,PurchaseRequestDTO requestDTO);
    responseWrapper<?> deletePurchaseByIdAndCustomerId(Long customerId, Long purchaseId);
}
