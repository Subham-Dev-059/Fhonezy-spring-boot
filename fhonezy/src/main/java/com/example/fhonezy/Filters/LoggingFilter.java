package com.example.fhonezy.Filters;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
//@Order(2)
public class LoggingFilter extends OncePerRequestFilter {

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String requestPath = request.getRequestURI();
        List<String> public_routes = List.of(
                "/api/auth/signUp",
                "/api/auth/login",
                "/v3/api-docs/**",
                "/v3/api-docs",
                "/swagger-ui.html",
                "/swagger-ui/",
                "/actuator/**",
                "/swagger-ui/**"
        );
        AntPathMatcher pathMatcher = new AntPathMatcher();
        return public_routes.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, requestPath));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        System.out.println("Request:-------========>>>>>>> " + request.getRequestURI());
        filterChain.doFilter(request, response);
    }
}
