package com.example.bai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* com.example.bai1.service.ProductService.deleteProduct(..))
        && args(id, username, role)
    """)
    public void checkAdmin(
            JoinPoint joinPoint,
            Long id,
            String username,
            String role
    ) {

        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new SecurityException(
                    "Chi ADMIN moi duoc xoa san pham"
            );
        }
    }
}