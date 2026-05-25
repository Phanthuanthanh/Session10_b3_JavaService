package com.example.b3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* com.example.b3.service.InventoryService.*(..))")
    public Object monitorAndHandle(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;

            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            } else {
                log.info("Hàm {} chạy mất {} ms", methodName, executionTime);
            }
            return result;

        } catch (IllegalArgumentException ex) {
            log.warn("Lỗi nghiệp vụ tại {}: {}", methodName, ex.getMessage());
            throw ex;
        } catch (DataAccessException ex) {
            log.error("Lỗi Database tại {}: ", methodName, ex);
            throw ex;
        } catch (Exception ex) {
            log.error("Lỗi hệ thống tại {}: ", methodName, ex);
            throw ex;
        }
    }
}