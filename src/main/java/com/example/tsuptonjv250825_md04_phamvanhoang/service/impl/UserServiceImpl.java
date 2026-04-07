package com.example.tsuptonjv250825_md04_phamvanhoang.service.impl;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserStatusUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.request.UserUpdateRequestDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.UserResponseDTO;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import com.example.tsuptonjv250825_md04_phamvanhoang.mapper.UserMapper;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRepository;
import com.example.tsuptonjv250825_md04_phamvanhoang.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRepository userRepository;

    @Override
    public responseWrapper<?> getAllUser(Pageable pageable) {
        Page<Users> usersPage = userRepository.findAll(pageable);
        Page<UserResponseDTO> userDTOPage = usersPage.map(userMapper::toDTO);
        return responseWrapper.success(userDTOPage,"lay danh sach users thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> getUserByID(Long id) {
        Users users = userRepository.findById(id).orElseThrow(()->new EntityNotFoundException("user khong ton tai"));
        UserResponseDTO responseDTO = userMapper.toDTO(users);
        return responseWrapper.success(responseDTO,"lay thong tin user thanh cong",HttpStatus.OK.value());

    }

    @Override
    public responseWrapper<?> updateUserInfor(Long id, UserUpdateRequestDTO userUpdateRequestDTO) {
        Users users = userRepository.findById(id).orElseThrow(()->new EntityNotFoundException("user khong ton tai"));
        userMapper.updateUserFromDTO(userUpdateRequestDTO,users);
        userRepository.save(users);
        UserResponseDTO userResponseDTO = userMapper.toDTO(users);
        return responseWrapper.success(userResponseDTO,"cap nhat thong tin user thanh cong",HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> updateUserStatus(Long id, UserStatusUpdateRequestDTO request) {
        Users user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("user khong ton tai"));
        user.setActive(request.getIsActive());
        userRepository.save(user);
        UserResponseDTO responseDTO = userMapper.toDTO(user);
        return responseWrapper.success(responseDTO,"cap nhat trang thai thanh cong", HttpStatus.OK.value());
    }

    @Override
    public responseWrapper<?> softDeleteUser(Long id) {
        Users users = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("user khong ton tai"));
        users.setActive(false);
        userRepository.save(users);
        return responseWrapper.success(null,"xoa tai khoan thanh cong",HttpStatus.OK.value());
    }
}
