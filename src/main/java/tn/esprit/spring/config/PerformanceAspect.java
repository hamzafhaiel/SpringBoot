package tn.esprit.spring.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final String SERVICE_METHODS =
            "execution(public * tn.esprit.spring.service..*.*(..))";

    @Around(SERVICE_METHODS)
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long durationMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            String methodName = joinPoint.getSignature().getName();

            logger.info("Durée d'exécution de {} : {} ms", methodName, durationMs);
            if (durationMs > 1000) {
                logger.warn("La méthode {} a dépassé 1000 ms ({} ms)", methodName, durationMs);
            }
        }
    }
}
