package com.example.fhonezy.Filters;

import com.example.fhonezy.Context.StoreContextHolder;
import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;
import com.example.fhonezy.JwtUtil.JwtService;
import com.example.fhonezy.Services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.List;

@Component
//@Order(3)
//@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    @Autowired
    @Qualifier("handlerExceptionResolver")
    private final HandlerExceptionResolver handlerExceptionResolver;
    private final JwtService jwtService;
    private final UserService userService;


    public JwtAuthFilter(HandlerExceptionResolver handlerExceptionResolver, JwtService jwtService, UserService userService) {

        this.handlerExceptionResolver = handlerExceptionResolver;
        this.jwtService = jwtService;
        this.userService = userService;
    }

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
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try{
            final String requestTokenHeader = request.getHeader("Authorization");

            if(requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer")){
                throw new RuntimeException("Authorization token is missing or malformed");
            }
            String token = requestTokenHeader.substring(7).trim();
            Long userId = jwtService.getUserIdFromToken(token);
            if(userId != null && SecurityContextHolder.getContext().getAuthentication() == null){
                User user = userService.getUserById(userId);
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                authenticationToken.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request)
                );
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
            filterChain.doFilter(request, response);
        }catch (Exception e){
            System.out.println("Jwt Error =======>>>>"+e.getMessage());
            handlerExceptionResolver.resolveException(request, response, null, e);
        }
    }
}
