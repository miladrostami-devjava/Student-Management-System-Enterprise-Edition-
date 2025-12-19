package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
// 6. Parameter Logging Aspect
@Aspect
@Component
@Slf4j
@Order(4)
class ParameterLoggerAspect {
    @Before("execution(* com.docker.service.StudentService.update*(..))")
    public void logUpdateParameters(JoinPoint joinPoint) {
        log.info("Update called with args: {}", Arrays.toString(joinPoint.getArgs()));
    }
}