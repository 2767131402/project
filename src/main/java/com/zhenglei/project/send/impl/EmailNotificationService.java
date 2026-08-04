package com.zhenglei.project.send.impl;

import com.zhenglei.project.send.NotificationService;
import org.springframework.stereotype.Service;

@Service("emailNotification")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String to, String subject, String content) {
        // 使用JavaMailSender发送邮件
        System.out.println("发送邮件至: " + to + ", 主题: " + subject);
    }
}