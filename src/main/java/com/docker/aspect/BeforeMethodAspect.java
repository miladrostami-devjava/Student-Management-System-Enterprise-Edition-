package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// 2. Logging Before Method Call
@Aspect
@Component
@Slf4j
@Order(3)
class BeforeMethodAspect {
    @Before("execution(* com.docker.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Request entering: {}", joinPoint.getSignature().getName());
    }
}