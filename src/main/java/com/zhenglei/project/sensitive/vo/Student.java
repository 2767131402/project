package com.zhenglei.project.sensitive.vo;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.enums.SensitiveType;
import lombok.Data;

@Data
public class Student {
    @SensitiveField(value = SensitiveType.TEL)
    private String tel;
}
