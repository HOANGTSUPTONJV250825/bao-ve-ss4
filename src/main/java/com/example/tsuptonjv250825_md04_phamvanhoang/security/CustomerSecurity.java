package com.example.tsuptonjv250825_md04_phamvanhoang.security;

import com.example.tsuptonjv250825_md04_phamvanhoang.entity.Customers;
import com.example.tsuptonjv250825_md04_phamvanhoang.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CustomerSecurity {
    @Autowired
    private CustomerRepository customerRepository;

    public boolean isOwner(Long customerId) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            return false;
        }

        String username = authentication.getName();

        return customerRepository.existsByIdAndUsersUsername(customerId, username);
    }
}

