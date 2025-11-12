package com.example.fhonezy.Context;

import com.example.fhonezy.Exception.ResourceNotFound;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class StoreInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String storeSlug = request.getHeader("X-Store-Slug");
        if(storeSlug != null){
            StoreContextHolder.setSlug(storeSlug);
        }
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

//        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
        StoreContextHolder.clear();
    }
}
