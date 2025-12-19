package com.docker.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// 3. Logging After Returning (Success)
@Aspect
@Component
@Slf4j
@Order(11)
class AfterReturningAspect {
    @AfterReturning(pointcut = "execution(* com.docker.service.*.create*(..))", returning = "result")
    public void logAfterCreate(JoinPoint joinPoint, Object result) {
        log.info("Successfully created resource: {}", result);
    }
}