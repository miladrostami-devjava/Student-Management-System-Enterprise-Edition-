package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;

// 10. Deprecated Method Usage Alert (Educational)
@Aspect
@Component
@Slf4j
@Order(8)
class DeprecatedAlertAspect {
    // Assuming deleteStudent might be deprecated in future versions
    @Before("execution(* com.docker.service.StudentService.deleteStudent(..))")
    public void alertDeletion() {
        log.warn("ALERT: A deletion operation is being performed!");
    }
}