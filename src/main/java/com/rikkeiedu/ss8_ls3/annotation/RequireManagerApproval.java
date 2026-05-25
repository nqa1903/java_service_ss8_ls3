package com.rikkeiedu.ss8_ls3.annotation;

import java.lang.annotation.*;

@Target(
        ElementType.METHOD
)

@Retention(
        RetentionPolicy.RUNTIME
)

public @interface
RequireManagerApproval {
}