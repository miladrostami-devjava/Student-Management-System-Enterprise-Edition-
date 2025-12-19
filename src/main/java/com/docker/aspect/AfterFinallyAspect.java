package com.docker.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;

// 5. Logging After (Finally - runs always)
@Aspect
@Component
@Slf4j
@Order(12)
class AfterFinallyAspect {
    @After("execution(* com.docker.repository.*.*(..))")
    public void logAfterRepositoryAccess(JoinPoint joinPoint) {
        log.debug("Repository access finished: {}", joinPoint.getSignature().getName());
    }
}