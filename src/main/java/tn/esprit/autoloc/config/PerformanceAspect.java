package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j

public class PerformanceAspect {

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        long executionTime = end - start;

        String methodName = joinPoint.getSignature().getName();

        log.info("Méthode : " + methodName);
        log.info("Temps d'exécution : " + executionTime + " ms");

        if (executionTime > 1000) {
            System.out.println("ATTENTION : La méthode " + methodName
                    + " dépasse 1000 ms !");
        }

        return result;
    }
}
