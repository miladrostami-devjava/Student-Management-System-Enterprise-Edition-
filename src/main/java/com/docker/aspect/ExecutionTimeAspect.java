package com.docker.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

// 1. Logging Execution Time (Performance)
@Aspect
@Component
@Slf4j
@Order(5)
class ExecutionTimeAspect {
    @Around("execution(* com.docker.service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        Object proceed = joinPoint.proceed();
        stopWatch.stop();
        log.info("Method {} executed in {} ms", joinPoint.getSignature(), stopWatch.getTotalTimeMillis());
        return proceed;
    }
}