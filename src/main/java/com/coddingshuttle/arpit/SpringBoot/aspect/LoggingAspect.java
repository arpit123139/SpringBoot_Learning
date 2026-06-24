package com.coddingshuttle.arpit.SpringBoot.aspect;

import com.coddingshuttle.arpit.SpringBoot.service.Impl.OrderServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

//    @Before("execution(* com.coddingshuttle.arpit.SpringBoot.service.Impl.*.*(..))")
//    public void BeforeExecution(JoinPoint joinPoint){
//        log.info(joinPoint.getKind());
//        log.info(joinPoint.getSignature().toString());
//      log.info("Logging Aspect before");
//    }
//
//    @Before("within(com.coddingshuttle.arpit.SpringBoot.service.Impl.*)")
//    public void BeforeWithin(JoinPoint joinPoint){
//        log.info(joinPoint.getKind());
//        log.info(joinPoint.getSignature().toString());
//        log.info("Logging Aspect Within");
//    }
//
//    @Before("beforeOrderMethod() || beforeTrackOrderMethod()")
//    public void declarePointCut(JoinPoint joinPoint){
//        log.info(joinPoint.getKind());
//        log.info(joinPoint.getSignature().toString());
//        log.info("Logging Aspect Within");
//    }

    @Around("beforeTrackOrderMethod()")
    public Object tmp(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object args[]= proceedingJoinPoint.getArgs();
        Integer userId= (Integer) args[0];
        log.info("Argueemnt "+userId);

        if(userId>0)
            return proceedingJoinPoint.proceed(new Object[]{userId*2});
        else
            return "Wrong UserID";
    }

    @AfterReturning(value = "beforeOrderMethod()",returning = "returnedOnj")
    public void  tmp1(JoinPoint joinPoint ,Object returnedOnj) throws Throwable {
        log.info(joinPoint.getSignature().toString());
        log.info("RETURNED Object , "+returnedOnj);
    }
    @Pointcut("execution(* com.coddingshuttle.arpit.SpringBoot.service.Impl.*.order(..))")
    public void beforeOrderMethod(){}
    @Pointcut("execution(* com.coddingshuttle.arpit.SpringBoot.service.Impl.*.TrackOrder(..))")
    public void beforeTrackOrderMethod(){}
}
