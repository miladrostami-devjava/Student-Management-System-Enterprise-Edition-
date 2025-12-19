package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
// 8. Service Audit Aspect
@Aspect
@Component
@Slf4j
@Order(6)
class ServiceAuditAspect {
    @Pointcut("bean(*ServiceImpl)")
    public void allServiceBeans() {}

    @Before("allServiceBeans()")
    public void logServiceAccess() {
        log.debug("Service bean logic accessed.");
    }
}
