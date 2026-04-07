package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserProfileResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    @Mapping(source = "userRoles", target = "roles")
    UserProfileResponseDTO toProfileDTO(Users users);
    default Set<String> mapRoles(Set<UserRoles> userRoles){
        if (userRoles == null){
            return null;
        }
        return userRoles.stream().map(userRole -> userRole.getRoles().getRoleName()).collect(Collectors.toSet());
    }
}
