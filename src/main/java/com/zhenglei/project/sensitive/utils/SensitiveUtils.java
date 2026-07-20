package com.zhenglei.project.sensitive.utils;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.enums.SensitiveType;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

public class SensitiveUtils {
    public static Map<String,SensitiveField> transMeta(SensitiveField[] meta){
        Map<String,SensitiveField> map = new HashMap<>();
        for (SensitiveField type : meta) {
            map.put(type.key(), type);
        }
        return map;
    }

    /**
     * 脱敏
     * @param value 脱敏的值
     * @param type 脱敏类型
     */
    public static String sensitive(Object value, SensitiveType type){
        if(ObjectUtils.isEmpty(value)){
            return "";
        }
        String data = value.toString();
        switch (type) {
            case TEL:
                data = mobile(data);
                break;
            case ADDRESS:
                data = address(data);
                break;
            case EMAIL:
                data = email(data);
                break;
            default:
                System.out.println("未知的类型");
                break;
        }
        return data;
    }

    // 手机号脱敏
    private static String mobile(String mobile) {
        if (StringUtils.isBlank(mobile)) return mobile;
        if (mobile.length() < 11) return mobile; // 或者直接返回****
        return mobile.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
    }
    // 邮箱脱敏
    private static String email(String email) {
        if (StringUtils.isBlank(email)) return email;
        int at = email.indexOf('@');
        if (at <= 1) return email;
        String prefix = email.substring(0, at);
        String domain = email.substring(at);
        if (prefix.length() <= 2) return prefix + "***" + domain;
        return prefix.substring(0, 2) + "***" + domain;
    }
    // 地址脱敏
    private static String address(String address) {
        if (StringUtils.isBlank(address)) return address;
        int len = address.length();
        if (len <= 6) return "****";
        // 保留前6个字符和后4个字符
        return address.substring(0, 6) + "****" + address.substring(len - 4);
    }
}
