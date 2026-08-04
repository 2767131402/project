package com.zhenglei.project.send.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "notification")
public class NotificationConfig {
    private List<String> enabledChannels = new ArrayList<>(); // 初始化防止空指针
    
    public List<String> getEnabledChannels() {
        return enabledChannels;
    }
    public void setEnabledChannels(List<String> enabledChannels) {
        this.enabledChannels = enabledChannels;
    }
}