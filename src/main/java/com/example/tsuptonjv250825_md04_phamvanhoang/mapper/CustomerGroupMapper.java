package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.ChangePasswordRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.CustomerGroupRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.CustomerGroupResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.CustomerGroups;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CustomerGroupMapper {
    @Mapping(source = "customers",target = "customers")
    CustomerGroupResponseDTO toDTO(CustomerGroups customerGroups);
    default Set<String> mapCustomers(Set<Customers> customers) {
        if (customers == null) {
            return null;
        }

        return customers.stream().map(customer -> customer.getUsers().getFullName()).collect(Collectors.toSet());
    }
    CustomerGroups toCustomerGroup(CustomerGroupRequestDTO customerGroupRequestDTO);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCustomerGroup(CustomerGroupRequestDTO dto, @MappingTarget CustomerGroups customerGroups);
}
