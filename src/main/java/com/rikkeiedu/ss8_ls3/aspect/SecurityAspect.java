package com.rikkeiedu.ss8_ls3.aspect;

import com.rikkeiedu.ss8_ls3.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

import org.aspectj.lang.annotation.*;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private final
    HttpServletRequest request;

    public SecurityAspect(
            HttpServletRequest request
    ) {

        this.request =
                request;
    }

    @Before(
            "@annotation(requireOtp)"
    )
    public void checkOtp(
            RequireOtp requireOtp
    ) {

        String otp =
                request.getHeader(
                        "X-OTP"
                );

        if (
                otp == null ||

                        !otp.equals(
                                "123456"
                        )
        ) {

            throw new RuntimeException(
                    "OTP sai"
            );
        }
    }

    @Before(
            "@annotation(manager)"
    )
    public void checkRole(
            RequireManagerApproval manager
    ) {

        String role =
                request.getHeader(
                        "X-Role"
                );

        if (
                role == null ||

                        !role.equals(
                                "MANAGER"
                        )
        ) {

            throw new RuntimeException(
                    "Không có quyền"
            );
        }
    }
}