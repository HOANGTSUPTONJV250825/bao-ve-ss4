package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerGroupRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerGroupResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.RoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.CustomerGroups;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.exception.HttpConflict;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.CustomerGroupMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.CustomerGroupRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.CustomerRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.CustomerGroupService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class CustomerGroupServiceImpl implements CustomerGroupService {
    @Autowired
    private CustomerGroupRepository customerGroupRepository;

    @Autowired
    private CustomerGroupMapper customerGroupMapper;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public responseWrapper<?> createCustomerGroup(CustomerGroupRequestDTO requestDTO) {
        CustomerGroups customerGroups = customerGroupMapper.toCustomerGroup(requestDTO);
        customerGroupRepository.save(customerGroups);
        CustomerGroupResponseDTO responseDTO = customerGroupMapper.toDTO(customerGroups);
        return responseWrapper.success(responseDTO,"tao moi nhom khach hang thanh cong", HttpStatus.CREATED.value());
    }

    @Override
    public responseWrapper<?> getAllCustomerGroup(Pageable pageable) {
        Page<CustomerGroups> customerGroupPage = customerGroupRepository.findAll(pageable);
        Page<CustomerGroupResponseDTO> responseDTO = customerGroupPage.map(customerGroupMapper::toDTO);
        return responseWrapper.success(responseDTO,"lay danh sach nhom khach hang thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> deleteCustomerGroup(Long id) {
        if(!customerGroupRepository.existsById(id)){
            throw new EntityNotFoundException("nhom khach hang khong ton tai");
        }

        if(customerRepository.existsByCustomerGroups_Id(id)){
            return responseWrapper.error(
                    "khong the xoa nhom khach hang dang duoc su dung",
                    "loi du lieu",
                    HttpStatus.BAD_REQUEST.value()
            );
        }
        customerGroupRepository.deleteById(id);
        return responseWrapper.success(null, "xoa nhom khach hang thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updateCustomerGroup(Long id,CustomerGroupRequestDTO requestDTO) {
        CustomerGroups customerGroup = customerGroupRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("nhom khach hang khong ton tai"));
        customerGroupMapper.updateCustomerGroup(requestDTO, customerGroup);
        customerGroupRepository.save(customerGroup);
        CustomerGroupResponseDTO responseDTO = customerGroupMapper.toDTO(customerGroup);
        return responseWrapper.success(responseDTO, "cap nhat nhom khach hang thanh cong", HttpStatus.OK.value());
    }

}
