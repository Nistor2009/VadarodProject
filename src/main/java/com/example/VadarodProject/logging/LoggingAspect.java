package com.example.VadarodProject.logging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Aspect
@Slf4j
@RequiredArgsConstructor
public class LoggingAspect {

    @Pointcut(value = "@annotation(com.example.VadarodProject.logging.LoggingControllerAnnotation)")
    public void controllerLogs(){

    }

    @Around(value = "controllerLogs()")
    public Object beforeControllerLogs(ProceedingJoinPoint proceedingJoinPoint){
        LocalDateTime time = LocalDateTime.now();
        Object result;
        log.info("Controller begin {}: {}", proceedingJoinPoint.getSignature(), time);
        try {
            result = proceedingJoinPoint.proceed();
        } catch (Throwable e){
            log.error("Controller error {}: {}", proceedingJoinPoint.getSignature(), e.getMessage());
            throw new RuntimeException(e);
        }
        log.info("Controller finish {} with args {}. Time begin: {}. Duration: {} mls"
                                            , proceedingJoinPoint.getSignature()
                                            , proceedingJoinPoint.getArgs()
                                            , time, Math.abs(LocalDateTime.now().getNano() - time.getNano())/1000000L)
                                    ;
        return result;
    }
}
