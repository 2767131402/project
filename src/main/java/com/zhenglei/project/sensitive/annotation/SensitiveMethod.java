package com.zhenglei.project.sensitive.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SensitiveMethod {
    //这个字段优先于字段上的SensitiveField注解：meta有值，以meta为准处理脱敏。meta没值，取实体类上SensitiveField注解
    SensitiveField[] meta() default {};
}
