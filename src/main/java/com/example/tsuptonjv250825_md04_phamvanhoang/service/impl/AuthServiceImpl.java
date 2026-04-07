package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.ChangePasswordRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserLoginRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserProfileRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.userRegisterRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserLoginResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserProfileResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Roles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.UserRoles;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.UserProfileMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.UserRegisterMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.RoleRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRolesRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.security.UserPrinciple;
import com.example.tsuptonjv250825_md04_phamvanhoang.security.jwt.JwtProvider;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserRegisterMapper userRegisterMapper;
    @Autowired
    private UserProfileMapper userProfileMapper;
    @Autowired
    private AuthenticationProvider authenticationProvider;
    @Autowired
    private JwtProvider jwtProvider;
    @Autowired
    private UserRolesRepository userRolesRepository;

    @Override
    public responseWrapper<?> register(userRegisterRequestDTO userRegisterRequestDTO) {
        //kiem tra xem user name da ton tai hay chua
        if (userRepository.existsByUsername(userRegisterRequestDTO.getUsername())){
            return responseWrapper.success(null,"Username da ton tai",HttpStatus.BAD_REQUEST.value());
        }
        //gan quyen mac dinh la Customer
        Roles role = roleRepository.getRolesByRoleName("CUSTOMER");

        //convert DTO sang Entity
        Users users = userRegisterMapper.toUser(userRegisterRequestDTO);

        //ma hoa mat khau
        users.setPasswordHash(new BCryptPasswordEncoder().encode(userRegisterRequestDTO.getPassword()));

        //set trang thai mac dinh dang ky moi la true
        users.setActive(true);

        //luu user
        userRepository.save(users);

        //tao bang trung gian
        UserRoles userRoles = new UserRoles();
        userRoles.setUsers(users);
        userRoles.setRoles(role);
        userRolesRepository.save(userRoles);

        //set trang thai UserRole cua User


        return responseWrapper.success(null,"dang ky tai khoan thanh cong", HttpStatus.CREATED.value());

    }

    @Override
    public UserLoginResponseDTO login(UserLoginRequestDTO userLoginRequestDTO) {
        Authentication authentication;
        authentication = authenticationProvider.authenticate(new UsernamePasswordAuthenticationToken(userLoginRequestDTO.getUsername(),userLoginRequestDTO.getPassword()));
        assert authentication != null;
        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        return UserLoginResponseDTO.builder()
                .token(jwtProvider.generateToken(userPrinciple))
                .fullName(userPrinciple.getUser().getFullName())
                .roles(userRegisterMapper.mapRoles(userPrinciple.getUser().getUserRoles()))
                .typeToken("Bearer Token")
                .userName(userPrinciple.getUsername())
                .build();
    }
    @Override
    public responseWrapper<?> getCurrentUserProfile() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        Users user = userPrinciple.getUser();
        UserProfileResponseDTO response = userProfileMapper.toProfileDTO(user);

        return responseWrapper.success(response,"lay thong tin User thanh cong", HttpStatus.OK.value()
        );
    }

    @Override
    public responseWrapper<?> updateCurrentUserProfile(UserProfileRequestDTO userProfileRequestDTO){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        Users users = userPrinciple.getUser();
        users.setFullName(userProfileRequestDTO.getFullName());
        users.setEmail(userProfileRequestDTO.getEmail());
        users.setPhoneNumber(userProfileRequestDTO.getPhone());
        Users updateUsers = userRepository.save(users);
        UserProfileResponseDTO response = userProfileMapper.toProfileDTO(updateUsers);
        return responseWrapper.success(response,"cap nhat thong tin thanh cong",HttpStatus.OK.value());
    }
    @Override
    public responseWrapper<?> changePassword(ChangePasswordRequestDTO requestDTO){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        Users user = userPrinciple.getUser();

        // kiem tra mat khau cu
        if(!new BCryptPasswordEncoder().matches(requestDTO.getOldPassword(), user.getPasswordHash())){
            return responseWrapper.error(null,"mat khau cu khong dung",HttpStatus.UNAUTHORIZED.value());
        }

        // confirm
        if(!requestDTO.getNewPassword().equals(requestDTO.getConfirmPassword())){
            return responseWrapper.error(null,"xac nhan mat khau khong khop",HttpStatus.UNAUTHORIZED.value());
        }

        // encode mat khau moi
        String newPasswordHash = new BCryptPasswordEncoder().encode(requestDTO.getNewPassword());

        user.setPasswordHash(newPasswordHash);

        userRepository.save(user);

        return responseWrapper.success(null,"doi mat khau thanh cong",HttpStatus.OK.value());
    }
}
