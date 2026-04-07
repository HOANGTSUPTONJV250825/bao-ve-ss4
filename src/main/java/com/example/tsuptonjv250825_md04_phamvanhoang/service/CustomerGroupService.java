package com.example.tsuptonjv250825_md04_phamvanhoang.service;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerGroupRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import org.springframework.data.domain.Pageable;

public interface CustomerGroupService {
    responseWrapper<?> createCustomerGroup(CustomerGroupRequestDTO requestDTO);
    responseWrapper<?> getAllCustomerGroup(Pageable pageable);
    responseWrapper<?> deleteCustomerGroup(Long id);
    responseWrapper<?> updateCustomerGroup(Long id,CustomerGroupRequestDTO requestDTO);
}
