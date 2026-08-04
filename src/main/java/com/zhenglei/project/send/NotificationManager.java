package com.zhenglei.project.send;

import com.zhenglei.project.send.config.NotificationConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class NotificationManager {
    @Autowired
    private List<NotificationService> services;
    @Autowired
    private NotificationStrategyFactory factory;

    @Autowired
    private NotificationConfig config;

    @PostConstruct
    private void init(){
        // 根据配置的渠道名称，从工厂获取对应的服务实例
        this.services = config.getEnabledChannels().stream()
                .map(factory::getStrategy)
                .collect(Collectors.toList());
    }

    // 发送通知：遍历所有启用的渠道，逐一发送
    public void sendNotification(String to, String subject, String content) {
        if (services.isEmpty()) {
            System.out.println("警告：未配置任何通知渠道");
            return;
        }
        // 这里可以改为异步并行发送，提高效率
        services.forEach(service -> service.send(to, subject, content));
    }
}