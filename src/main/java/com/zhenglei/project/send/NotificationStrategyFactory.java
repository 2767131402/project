package com.zhenglei.project.send;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NotificationStrategyFactory {
    // Spring会自动将所有NotificationService的实现类注入到这个Map
    // Key是Bean的名称（如"smsNotification"），Value是具体的实现类
    private final Map<String, NotificationService> strategyMap;

    // 通过构造器注入（推荐）
    public NotificationStrategyFactory(Map<String, NotificationService> strategyMap) {
        this.strategyMap = strategyMap;
    }

    // 根据渠道名称获取对应的通知服务
    public NotificationService getStrategy(String channel) {
        NotificationService service = strategyMap.get(channel);
        if (service == null) {
            throw new IllegalArgumentException("不支持的通知渠道: " + channel);
        }
        return service;
    }
}