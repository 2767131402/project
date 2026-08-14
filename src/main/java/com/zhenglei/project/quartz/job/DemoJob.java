package com.zhenglei.project.quartz.job;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.StringJoiner;

@Slf4j
@Component
@DisallowConcurrentExecution
public class DemoJob extends QuartzJobBean {

    @Override
    protected void executeInternal(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        StringJoiner joiner = new StringJoiner(" | ")
                .add("---Executed Job---")
                .add(jobExecutionContext.getTrigger().getKey().getName())
                .add("Hello, the first demo job.")
                .add(DateFormatUtils.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
        log.info(String.valueOf(joiner));
    }
}
