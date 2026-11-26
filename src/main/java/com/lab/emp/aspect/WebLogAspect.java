package com.lab.emp.aspect;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class WebLogAspect {

    private static final Logger LOGGER = Logger.getLogger(WebLogAspect.class.getName());

    @Around("execution(public * com.lab.emp.controller..*(..))")
    public Object logRequest(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        String method = joinPoint.getSignature().toShortString();
        LOGGER.info("[REQ] " + method);
        try {
            Object result = joinPoint.proceed();
            String status = result instanceof ResponseEntity
                    ? " status=" + ((ResponseEntity<?>) result).getStatusCodeValue() : "";
            LOGGER.info("[RESP] " + method + status + " elapsedMs=" + elapsedMillis(start));
            return result;
        } catch (Throwable exception) {
            LOGGER.warning("[ERR] " + method + " error=" + exception.getClass().getSimpleName()
                    + " elapsedMs=" + elapsedMillis(start));
            throw exception;
        }
    }

    private static long elapsedMillis(long start) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
    }
}
