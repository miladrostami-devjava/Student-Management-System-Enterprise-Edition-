package com.docker.aspect;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
// 7. Controller Audit Aspect
@Aspect
@Component
@Slf4j
@Order(2)
class ControllerAuditAspect {
    @Pointcut("within(com.docker.controller..*)")
    public void controllerPackage() {}

    @Before("controllerPackage()")
    public void logApiCall() {
        log.info("API Endpoint hit detected.");
    }
}
