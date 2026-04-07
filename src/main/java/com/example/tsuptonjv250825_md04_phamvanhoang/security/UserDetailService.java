package com.example.tsuptonjv250825_md04_phamvanhoang.security;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Users;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepository.getUsersByUsername(username);
        //convert users sang UserPrinciple
        UserPrinciple userPrinciple = new UserPrinciple();
        userPrinciple.setUser(users);
        userPrinciple.setAuthorities(users.getUserRoles().stream().map(role -> new SimpleGrantedAuthority(role.getRoles().getRoleName())).collect(Collectors.toSet()));
        return userPrinciple;
    }

}
