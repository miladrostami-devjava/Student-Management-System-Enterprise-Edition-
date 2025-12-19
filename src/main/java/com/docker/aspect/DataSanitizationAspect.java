package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
// 12. Sanitization Aspect (Simulated)
@Aspect
@Component
@Slf4j
@Order(1)
class DataSanitizationAspect {
    @Before("execution(* com.docker.service.StudentService.create*(..))")
    public void checkDataSanity(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        if (args.length > 0 && args[0] == null) {
            log.warn("Warning: Received null argument in create method!");
        }
    }
}
