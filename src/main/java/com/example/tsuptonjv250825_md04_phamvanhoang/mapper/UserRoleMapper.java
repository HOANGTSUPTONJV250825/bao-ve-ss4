package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserRoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserRoleMapper {
    @Mapping(source = "users.username", target = "username")
    @Mapping(source = "roles.roleName", target = "roleName")
    UserRoleResponseDTO toDTO(UserRoles userRoles);
}
