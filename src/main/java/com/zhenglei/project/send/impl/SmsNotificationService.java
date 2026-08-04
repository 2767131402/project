package com.zhenglei.project.send.impl;

import com.zhenglei.project.send.NotificationService;
import org.springframework.stereotype.Service;

@Service("smsNotification")
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String to, String subject, String content) {
        // 调用短信服务商API发送短信
        System.out.println("发送短信至: " + to + ", 内容: " + content);
    }
}