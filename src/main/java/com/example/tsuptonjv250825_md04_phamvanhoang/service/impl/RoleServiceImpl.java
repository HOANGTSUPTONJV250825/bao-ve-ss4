package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.RolesRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.RoleResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.RolesMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.RoleRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRolesRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.RolesService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RolesService {
    @Autowired
    private RolesMapper rolesMapper;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserRolesRepository userRolesRepository;

    @Override
    public responseWrapper<?> getAllRole(Pageable pageable) {
        Page<Roles> rolesPage = roleRepository.findAll(pageable);
        Page<RoleResponseDTO> RoleDTOPage = rolesPage.map(rolesMapper::toDTO);
        return responseWrapper.success(RoleDTOPage,"lay danh sach roles thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> createRoles(RolesRequestDTO requestDTO) {
        if (roleRepository.existsByRoleName(requestDTO.getRoleName())){
            return responseWrapper.error(null,"role da ton tai",HttpStatus.BAD_REQUEST.value());
        }
        Roles roles = rolesMapper.toRoles(requestDTO);
        roles.setRoleName(roles.getRoleName().toUpperCase());
        Roles saveRoles = roleRepository.save(roles);
        return responseWrapper.success(saveRoles,"tao moi roles thanh cong",HttpStatus.CREATED.value());
    }

    @Override
    public responseWrapper<?> updateRoleInfor(Long id, RolesRequestDTO requestDTO) {
        Roles roles = roleRepository.findById(id).orElseThrow(()->new EntityNotFoundException("role khong ton tai"));
        String roleName = requestDTO.getRoleName().toUpperCase();
        if (roleRepository.existsByRoleNameAndIdNot(roleName,id)){
            return responseWrapper.success(null,"roleName da ton tai",HttpStatus.BAD_REQUEST.value());
        }
        rolesMapper.updateRoleFromDTO(requestDTO,roles);
        roles.setRoleName(roleName);
        roleRepository.save(roles);
        RoleResponseDTO roleResponseDTO = rolesMapper.toDTO(roles);
        return responseWrapper.success(roleResponseDTO,"cap nhat thong tin user thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> deleteRole(Long id) {
        Roles roles = roleRepository.findById(id).orElseThrow(()->new EntityNotFoundException("role khong ton tai"));
        if ("ADMIN".equalsIgnoreCase(roles.getRoleName())) {
            return responseWrapper.error(null, "khong duoc xoa quyen ADMIN", HttpStatus.BAD_REQUEST.value());
        }
        userRolesRepository.deleteByRolesId(id);
        roleRepository.delete(roles);
        return responseWrapper.success(null,"xoa thanh cong roleName",HttpStatus.OK.value());
    }
}
