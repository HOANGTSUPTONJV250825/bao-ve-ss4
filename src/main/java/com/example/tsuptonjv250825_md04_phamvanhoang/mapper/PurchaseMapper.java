package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.PurchageRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.PurchageResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Purchases;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "Spring")
public interface PurchageMapper {
    @Mapping(source = "customers.users.username", target = "username")
    PurchageResponseDTO toDTO(Purchases purchases);
    @Mapping(target = "currency", defaultValue = "VND")
    Purchases toEntity(PurchageRequestDTO requestDTO);
}
