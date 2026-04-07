package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerPostRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.PurchaseRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.PurchaseResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.*;
import com.example.tsuptonjv250825_md04_phamvanhoang.enums.CustomerStatus;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.CustomerMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.PurchaseMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.CustomerGroupRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.CustomerRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.PurchaseRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.CustomerService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerMapper customerMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerGroupRepository customerGroupRepository;

    @Autowired
    private PurchaseRepository purchageRepository;

    @Autowired
    private PurchaseMapper purchaseMapper;


    @Override
    public responseWrapper<?> createCustomer(CustomerPostRequestDTO requestDTO) {
        Users user = userRepository.findByUsername(requestDTO.getUsername()).orElseThrow(() -> new EntityNotFoundException("thong tin username nay khong ton tai"));
        CustomerGroups customerGroups = customerGroupRepository.findByGroupName(requestDTO.getCustomerGroups().toUpperCase()).orElseThrow(() -> new EntityNotFoundException("thong tin nhom khach hang nay khong ton tai"));
        if (customerRepository.existsByUsers(user)){
            throw new RuntimeException("Customer nay da duoc tao");
        }
        Customers customers = customerMapper.toCustomer(requestDTO);
        customers.setUsers(user);
        customers.setCustomerGroups(customerGroups);
        customerRepository.save(customers);
        CustomerResponseDTO customerResponseDTO = customerMapper.toDTO(customers);
        return responseWrapper.success(customerResponseDTO,"tao moi Customer thanh cong",HttpStatus.CREATED.value());

    }

    @Override
    public responseWrapper<?> getAllCustomer(int page, int size, String fullName, String groupName) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<CustomerResponseDTO> result = customerRepository.findCustomers(fullName,groupName,pageable);
        return responseWrapper.success(result,"Lay danh sanh khach hang thanh cong", HttpStatus.OK.value()
        );
    }

    @Override
    public responseWrapper<?> getCustomerById(Long id) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang khong ton tai"));
        CustomerResponseDTO responseDTO = customerMapper.toDTO(customers);
        return responseWrapper.success(responseDTO,"lay thong tin khach hang thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updateCustomerById(Long id, CustomerUpdateRequestDTO requestDTO) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        customerMapper.updateCustomerFromDTO(requestDTO,customers);
        if (requestDTO.getGroupName()!=null) {
            CustomerGroups customerGroups = customerGroupRepository.findByGroupName(requestDTO.getGroupName().toUpperCase()).orElseThrow(() -> new EntityNotFoundException("thong tin nhom khach hang nay khong ton tai"));
            customers.setCustomerGroups(customerGroups);
        }
        Customers updateCustomer = customerRepository.save(customers);
        CustomerResponseDTO responseDTO = customerMapper.toDTO(updateCustomer);
        return responseWrapper.success(responseDTO,"cap nhat thong tin khach hang thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updateStatusCustomerById(Long id, CustomerStatusUpdateRequestDTO requestDTO) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        customers.setStatus(requestDTO.getStatus());
        customerRepository.save(customers);
        CustomerResponseDTO responseDTO = customerMapper.toDTO(customers);
        return responseWrapper.success(responseDTO,"cap nhat trang thai khach hang thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> softDeleteCustomerById(Long id) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        customers.setStatus(CustomerStatus.INACTIVE);
        customerRepository.save(customers);
        return responseWrapper.success(null,"xoa thong tin khach hang thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> createCustomerPurchase(Long id, PurchaseRequestDTO requestDTO) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        Purchases purchases = purchaseMapper.toEntity(requestDTO);
        purchases.setCustomers(customers);
        Purchases savePurchage = purchageRepository.save(purchases);
        PurchaseResponseDTO responseDTO = purchaseMapper.toDTO(savePurchage);
        return responseWrapper.success(responseDTO,"tao moi giao dich thanh cong",HttpStatus.CREATED.value());
    }

    @Override
    public responseWrapper<?> getAllPurchaseByCustomerId(Long id) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        List<Purchases> purchasesList = purchageRepository.findByCustomersId(customers.getId());
        List<PurchaseResponseDTO> responseDTO = purchasesList.stream().map(purchaseMapper::toDTO).toList();
        return responseWrapper.success(responseDTO,"tim kiem lich su giao dich thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updatePurChaseByIdAndCustomerId(Long id, Long purchageId, PurchaseRequestDTO requestDTO) {
        Customers customers = customerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin khach hang nay khong ton tai"));
        Purchases purchases = purchageRepository.findByIdAndCustomersId(purchageId, customers.getId()).orElseThrow(() -> new EntityNotFoundException("giao dich khong ton tai"));
        purchaseMapper.updatePurchaseFromDTO(requestDTO, purchases);
        if (purchases.getCurrency() == null) {
            purchases.setCurrency("VND");
        }
        purchageRepository.save(purchases);
        PurchaseResponseDTO responseDTO = purchaseMapper.toDTO(purchases);
        return responseWrapper.success(
                responseDTO, "cap nhat giao dich thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> deletePurchaseByIdAndCustomerId(Long customerId, Long purchaseId) {
        if (!customerRepository.existsById(customerId)) {
            throw new EntityNotFoundException("khach hang khong ton tai");
        }
        Purchases purchases = purchageRepository.findByIdAndCustomersId(purchaseId, customerId).orElseThrow(() -> new EntityNotFoundException("giao dich khong ton tai"));
        purchageRepository.delete(purchases);
        return responseWrapper.success(null, "xoa giao dich thanh cong", HttpStatus.OK.value());
    }


}
