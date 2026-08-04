package com.zhenglei.project.send;

public interface NotificationService {
    void send(String to, String subject, String content);
}