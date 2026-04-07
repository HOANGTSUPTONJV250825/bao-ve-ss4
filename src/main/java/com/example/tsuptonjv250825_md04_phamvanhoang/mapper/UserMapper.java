package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "userRoles", target = "roles")
    UserResponseDTO toDTO(Users users);
    default Set<String> mapRoles(Set<UserRoles> userRoles){
        if (userRoles == null){
            return null;
        }
        return userRoles.stream().map(userRole -> userRole.getRoles().getRoleName()).collect(Collectors.toSet());
    }

    Users toUser(UserUpdateRequestDTO userUpdateRequestDTO);
    void updateUserFromDTO(UserUpdateRequestDTO dto, @MappingTarget Users user);
}
