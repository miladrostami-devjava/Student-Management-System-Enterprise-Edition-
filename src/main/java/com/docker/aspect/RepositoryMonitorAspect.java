package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;

// 9. Repository Query Monitor
@Aspect
@Component
@Slf4j
@Order(9)
class RepositoryMonitorAspect {
    @Before("execution(* com.docker.repository.StudentRepository.find*(..))")
    public void logReadOperation() {
        log.info("Read operation on Database initiated.");
    }
}
