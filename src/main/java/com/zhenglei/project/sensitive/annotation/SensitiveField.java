package com.zhenglei.project.sensitive.annotation;

import com.zhenglei.project.sensitive.enums.SensitiveType;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SensitiveField {
    SensitiveType value(); //脱敏类型

    String key() default "";//脱敏字段

    String encPrefix() default "real";//
}
