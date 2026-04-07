package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.RoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RolesMapper {
    RoleResponseDTO toDTO(Roles roles);
    Roles toRoles(RolesRequestDTO requestDTO);
    void updateRoleFromDTO(RolesRequestDTO dto, @MappingTarget Roles roles);
}
