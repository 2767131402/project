package com.zhenglei.project.sensitive.vo;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.enums.SensitiveType;
import lombok.Data;

@Data
public class User {
    @SensitiveField(value = SensitiveType.ADDRESS)
    private String address;
    @SensitiveField(value = SensitiveType.TEL)
    private String tel;

    private Student student;
}
