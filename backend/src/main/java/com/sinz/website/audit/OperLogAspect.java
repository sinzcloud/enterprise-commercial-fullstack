package com.sinz.website.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sinz.website.entity.SysOperLog;
import com.sinz.website.mapper.SysOperLogMapper;
import com.sinz.website.security.LoginUser;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.*;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class OperLogAspect {
    private final SysOperLogMapper logMapper;
    private final ObjectMapper objectMapper;

    @Around("@annotation(operLog)")
    public Object around(ProceedingJoinPoint point, OperLog operLog) throws Throwable {
        long start = System.currentTimeMillis();
        SysOperLog log = new SysOperLog();
        log.setOperation(operLog.value());
        log.setCreatedAt(LocalDateTime.now());

        try {
            ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                HttpServletRequest req = attrs.getRequest();
                log.setMethod(req.getMethod());
                log.setUri(req.getRequestURI());
                log.setIp(req.getRemoteAddr());
            }

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof LoginUser loginUser) {
                log.setUsername(loginUser.getUsername());
            }

            try {
                log.setParams(objectMapper.writeValueAsString(point.getArgs()));
            } catch (Exception ignored) {}

            Object result = point.proceed();
            log.setSuccess(1);
            return result;
        } catch (Throwable e) {
            log.setSuccess(0);
            log.setErrorMsg(e.getMessage());
            throw e;
        } finally {
            log.setCostMs(System.currentTimeMillis() - start);
            try {
                logMapper.insert(log);
            } catch (Exception ignored) {}
        }
    }
}
