package com.bt4;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {

    private static final Logger logger = Logger.getLogger(ServiceExceptionLoggingAspect.class.getName());

    @AfterThrowing(pointcut = "execution(* com.example.elearning.service..*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        logger.severe("Lỗi tại phương thức: " + joinPoint.getSignature().toShortString());
        logger.severe("Chi tiết lỗi: " + ex.getMessage());
        // Có thể ghi thêm stacktrace vào file log
    }
}
