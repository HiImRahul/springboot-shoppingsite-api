package com.Ecom.ShoppingSite.config;

import com.Ecom.ShoppingSite.dto.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        boolean isExpired = request.getAttribute("expired") != null &&
                Boolean.TRUE.equals(request.getAttribute("expired"));

        ApiResponse apiResponse = ApiResponse.builder()
                .hasError(true)
                .errorCode(401)
                .message(isExpired ? "Token Expired" : "Token Missing or Invalid")
                .debugMessage(isExpired ? "JWT token has expired" : "Authorization header missing or invalid format")
                .response(null)
                .build();

        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
    }
}
