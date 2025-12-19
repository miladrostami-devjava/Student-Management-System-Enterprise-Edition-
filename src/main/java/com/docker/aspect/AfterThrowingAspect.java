package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
// 4. Logging After Throwing (Exception)
@Aspect
@Component
@Slf4j
@Order(10)
class AfterThrowingAspect {
    @AfterThrowing(pointcut = "execution(* com.docker.service.*.*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        log.error("Exception in {}: {}", joinPoint.getSignature(), ex.getMessage());
    }
}
