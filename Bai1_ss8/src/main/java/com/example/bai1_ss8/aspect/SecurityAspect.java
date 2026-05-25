package com.example.bai1_ss8.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.example.bai1_ss8.service.imp.ProductServiceImp.deleteProduct(..))")
    public void checkDeletePermission(JoinPoint joinPoint) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String role = request.getHeader("X-Role");

        if (!"ADMIN".equals(role)) {
            throw new SecurityException("Only ADMIN can delete products");
        }
    }
}
