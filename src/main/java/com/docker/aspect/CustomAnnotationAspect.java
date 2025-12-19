package com.docker.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;

// 11. Custom Annotation Aspect (Needs a custom annotation)
// For demonstration, let's assume we have @Loggable annotation (not implemented here but shown logic)
@Aspect
@Component
@Slf4j
@Order(7)
class CustomAnnotationAspect {
    @Before("@annotation(org.springframework.transaction.annotation.Transactional)")
    public void logTransactionalMethods(JoinPoint joinPoint) {
        log.info("Transactional method called: {}", joinPoint.getSignature().getName());
    }
}