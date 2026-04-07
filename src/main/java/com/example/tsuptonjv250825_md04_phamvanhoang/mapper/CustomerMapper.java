package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerPostRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(source = "users.username", target = "username")
    @Mapping(source = "customerGroups.groupName", target = "customerGroups")
    CustomerResponseDTO toDTO(Customers customers);

    @Mapping(target = "users", ignore = true)
    @Mapping(target = "customerGroups", ignore = true)
    Customers toCustomer(CustomerPostRequestDTO requestDTO);

    @Mapping(target = "users", ignore = true)
    @Mapping(target = "customerGroups", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCustomerFromDTO(CustomerUpdateRequestDTO dto, @MappingTarget Customers customers);
}
