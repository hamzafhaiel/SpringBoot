package tn.esprit.spring.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    private static final String SERVICE_METHODS =
            "execution(public * tn.esprit.spring.service..*.*(..))";

    @Before(SERVICE_METHODS)
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("Début méthode : {} | paramètres : {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @After(SERVICE_METHODS)
    public void logMethodExit(JoinPoint joinPoint) {
        logger.info("Fin méthode : {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = SERVICE_METHODS, returning = "result")
    public void logMethodReturn(JoinPoint joinPoint, Object result) {
        logger.info("Retour normal méthode : {} | résultat : {}",
                joinPoint.getSignature().getName(), result);
    }
}
