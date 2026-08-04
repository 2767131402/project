package com.zhenglei.project.send.impl;

import com.zhenglei.project.send.NotificationService;
import org.springframework.stereotype.Service;

@Service("phoneNotification")
public class PhoneNotificationService implements NotificationService {
    @Override
    public void send(String to, String subject, String content) {
        // 调用语音通知API
        System.out.println("拨打电话至: " + to + ", 内容: " + content);
    }
}