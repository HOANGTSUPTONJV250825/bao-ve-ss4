package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.PurchaseRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.PurchaseResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Purchases;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PurchaseMapper {
    @Mapping(source = "customers.users.username", target = "username")
    PurchaseResponseDTO toDTO(Purchases purchases);
    @Mapping(target = "currency", defaultValue = "VND")
    Purchases toEntity(PurchaseRequestDTO requestDTO);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updatePurchaseFromDTO(PurchaseRequestDTO dto, @MappingTarget Purchases entity);
}
