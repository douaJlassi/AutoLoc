package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.service.*.*(..))",
            throwing = "exception"
    )
    public void handleException(JoinPoint joinPoint, Throwable exception) {

        String methodName = joinPoint.getSignature().getName();

        log.info("Exception dans la méthode : " + methodName);
        log.info("Type d'exception : " + exception.getClass().getName());
        log.info("Message d'erreur : " + exception.getMessage());
    }
}
