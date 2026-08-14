package com.zhenglei.project.quartz.model;

import lombok.Data;

@Data
public class JobInfo {
    private String jobName;
    private String jobClassPath;//JobBean执行类的包路径如：com.xx.xx.DemoJob
    private String jobGroup;
    private String description;
    private String cron;
    private String timeZoneId;//设置成默认值Asia/Shanghai，并对前端调用隐藏
    private String status;//设置对前端调用隐藏，仅在查询Job时回显状态
}