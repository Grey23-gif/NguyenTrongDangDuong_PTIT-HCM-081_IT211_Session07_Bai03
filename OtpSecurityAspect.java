package com.bank.digital.transaction.bai3;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {
    @Around("@annotation(requiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        Object [] args = joinPoint.getArgs();

        String otp = null;

        // Tìm tham số String cuối cùng làm OTP
        for (Object arg : args) {

            if (arg instanceof String) {
                otp = (String) arg;
            }
        }

        // Bẫy dữ liệu null hoặc rỗng
        if (otp == null || otp.trim().isEmpty()) {

            throw new RuntimeException(
                    "OTP không được để trống"
            );
        }

        // Giả lập OTP đúng
        if (!"123456".equals(otp)) {

            throw new RuntimeException(
                    "OTP không hợp lệ"
            );
        }

        return joinPoint.proceed();
    }
}
