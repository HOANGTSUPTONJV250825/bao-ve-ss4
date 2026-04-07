package com.example.tsuptonjv250825_md04_phamvanhoang.security.jwt;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;


@Component
public class CustomAccessDenied implements AccessDeniedHandler {
    private final Logger logger = LoggerFactory.getLogger(CustomAccessDenied.class);
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        logger.error("CustomAccessDenied {}",accessDeniedException.getMessage());
        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json");
        response.getWriter().write(objectMapper.writeValueAsString(responseWrapper.error(null,"tai khoan khong co quyen thuc hien thao tac",HttpStatus.FORBIDDEN.value())));
    }
}
