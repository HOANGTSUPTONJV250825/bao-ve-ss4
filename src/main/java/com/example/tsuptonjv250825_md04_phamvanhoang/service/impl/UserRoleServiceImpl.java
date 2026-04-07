package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;


import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserRoleUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserRoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.UserRoleMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.RoleRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRolesRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.UserRoleService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserRoleServiceImpl implements UserRoleService {
    @Autowired
    private UserRolesRepository userRolesRepository;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public responseWrapper<?> getAllUserRole(int page,int size, String roleName, String username) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<UserRoleResponseDTO> result = userRolesRepository.findUserRoles(username, roleName, pageable);
        return responseWrapper.success(result,"Lay danh sanh phan quen user thanh cong", HttpStatus.OK.value()
        );
    }

    @Override
    public responseWrapper<?> getUserRoleById(Long id) {
        UserRoles userRoles = userRolesRepository.findById(id).orElseThrow(()->new EntityNotFoundException("thong tin phan quyen nay khong ton tai"));
        UserRoleResponseDTO responseDTO = userRoleMapper.toDTO(userRoles);
        return responseWrapper.success(responseDTO,"lay thong tin phan quyen thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updateUserRoleById(Long id, UserRoleUpdateRequestDTO requestDTO) {
        UserRoles userRoles = userRolesRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("thong tin phan quyen nay khong ton tai"));
        String roleName = requestDTO.getRoleName().toUpperCase();
        if (!roleRepository.existsByRoleName(roleName)){
            return responseWrapper.error(null,"khong tim thay role nay trong danh sach",HttpStatus.BAD_REQUEST.value());
        }
        Roles getRole = roleRepository.getRolesByRoleName(roleName);
        userRoles.setRoles(getRole);
        UserRoleResponseDTO responseDTO = userRoleMapper.toDTO(userRoles);
        return responseWrapper.success(responseDTO,"cap nhat phan quyen thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> deleteUserRoleById(Long id) {
     return null;
    }
}
