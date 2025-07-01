package com.example.fhonezy.AllConfig;

import com.example.fhonezy.Advices.ApiError;
import com.example.fhonezy.Advices.ApiResponse;
import com.example.fhonezy.Exception.GetCommonExceptionMessage;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Filters.JwtAuthFilter;
import com.example.fhonezy.Filters.LoggingFilter;
import com.example.fhonezy.Filters.StoreContextFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.security.sasl.AuthenticationException;
import java.nio.file.AccessDeniedException;

import static com.example.fhonezy.Entities.enums.RoleEnum.ADMIN;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class WebSecurityConfigs {
    private static final String[] PUBLIC_ROUTES={
            "/api/auth/login",
            "/api/auth/signUp",
            "/v3/api-docs/**",
            "/v3/api-docs",
            "/swagger-ui.html",
            "/swagger-ui/",
            "/actuator/**",
            "/swagger-ui/**"
    };

    private final JwtAuthFilter jwtAuthFilter;
    private final StoreContextFilter storeContextFilter;
    private final LoggingFilter loggingFilter;
    private final GetCommonExceptionMessage commonExceptionMessage;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
                .authorizeHttpRequests(auth->auth
//                        .requestMatchers("/api/auth/signUp/").permitAll()
                        .requestMatchers("/api/store/**").hasAnyRole(ADMIN.name())
                        .requestMatchers(PUBLIC_ROUTES).permitAll()
                        .anyRequest().authenticated()
                ).exceptionHandling(ex->ex
                .authenticationEntryPoint((request, response, authException) -> {
//                    If your goal is to return a consistent JSON response, write to the HttpServletResponse directly, like this:
//                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                    response.setContentType("application/json");
//                    response.getWriter().write("{\"message\": \"Unauthorized: " + authException.getMessage() + "\"}");
//                    throw new AuthenticationException("Unauthorized: " + authException.getMessage());
                    ApiError apiError = ApiError.builder()
                            .status(HttpStatus.UNAUTHORIZED)
                            .message("Unauthorized: " + authException.getMessage())
                            .build();

                    ApiResponse<ApiError> errorResponse = new ApiResponse<>(apiError);

                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    response.setContentType("application/json");

                    new ObjectMapper().writeValue(response.getWriter(), errorResponse);
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
//                    If your goal is to return a consistent JSON response, write to the HttpServletResponse directly, like this:
//                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//                    response.setContentType("application/json");
//                    response.getWriter().write("{\"message\": \"Access Denied: " + accessDeniedException.getMessage() + "\"}");
//                    throw new AccessDeniedException("Access Denied: " + accessDeniedException.getMessage());
                    String path = request.getRequestURI();
                    System.out.println("pathhhhhhhh=====>"+path);
                    String message = commonExceptionMessage.sendMessage(path);
                    ApiError apiError = ApiError.builder()
                            .status(HttpStatus.FORBIDDEN)
                            .message(message)
                            .build();

                    ApiResponse<ApiError> errorResponse = new ApiResponse<>(apiError);

                    response.setStatus(HttpStatus.FORBIDDEN.value());
                    response.setContentType("application/json");

                    new ObjectMapper().writeValue(response.getWriter(), errorResponse);
                })
                )
                .csrf(csrfConfig->csrfConfig.disable())
                .sessionManagement(sessionConfig->sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(storeContextFilter, UsernamePasswordAuthenticationFilter.class)
//                .addFilterBefore(loggingFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
            return httpSecurity.build();
    }


    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
        return config.getAuthenticationManager();
    }
}
