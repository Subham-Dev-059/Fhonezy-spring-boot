package com.example.fhonezy.Filters;

import com.example.fhonezy.Context.StoreContextHolder;
import com.example.fhonezy.Exception.ResourceNotFound;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.List;

@Component
//@Order(1)
public class StoreContextFilter extends OncePerRequestFilter {

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private final HandlerExceptionResolver handlerExceptionResolver;

    public StoreContextFilter(HandlerExceptionResolver handlerExceptionResolver) {
        this.handlerExceptionResolver = handlerExceptionResolver;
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
                "/swagger-ui/**",
                "/api/store/registerStore"
        );
        AntPathMatcher pathMatcher = new AntPathMatcher();
        return public_routes.stream()
                .anyMatch(pattern -> pathMatcher.match(pattern, requestPath));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String storeSlug = request.getHeader("X-Store-Slug");
            if(storeSlug == null || storeSlug.isBlank()){
                throw new ResourceNotFound("Store header is missing or malformed");
            }
            if (storeSlug != null && !storeSlug.isBlank()) {
                StoreContextHolder.setSlug(storeSlug);
            }
            filterChain.doFilter(request, response);
        } catch (RuntimeException e) {
            System.out.println("e = " + e);
//            throw new ResourceNotFound(e.getMessage());
            handlerExceptionResolver.resolveException(request, response, null, e);
        }
        finally {
            StoreContextHolder.clear();
        }
    }
}
