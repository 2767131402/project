package com.zhenglei.project.send;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test2Controller {
    @Autowired
    private NotificationManager notificationManager;

    @GetMapping("/test")
    public String test() {
        // 会根据配置，同时发送短信和邮件
        notificationManager.sendNotification("13800138000", "验证码", "您的验证码是123456");
        return "通知已发送";
    }
}
