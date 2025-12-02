package com.Ecom.ShoppingSite.config;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        String authHeader = request.getHeader("Authorization");

        try {
            if (authHeader != null && !authHeader.isBlank()) {
                String token = authHeader;

                if (!JwtUtil.isTokenExpired(token)) {
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    JwtUtil.extractUsername(token), null, Collections.emptyList()
                            );

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    request.setAttribute("expired", true);
                }
            }
        } catch (Exception e) {
            request.setAttribute("expired", true);
        }

        chain.doFilter(request, response);
    }
}
