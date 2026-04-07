package com.example.tsuptonjv250825_md04_phamvanhoang.mapper;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.userRegisterRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.security.core.userdetails.User;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserRegisterMapper {
    //chuyen tu entity qua DTO
    userRegisterRequestDTO toUserRegisterRequestDTO(User user);
    default Set<String> mapRoles(Set<UserRoles> userRoles){
        if (userRoles == null){
            return null;
        }
        return userRoles.stream().map(userRole -> userRole.getRoles().getRoleName()).collect(Collectors.toSet());
    }
    //chuyen tu DTO sang entity
    Users toUser(userRegisterRequestDTO userRegisterRequestDTO);
}
