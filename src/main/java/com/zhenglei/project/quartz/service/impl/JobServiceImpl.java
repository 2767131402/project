package com.zhenglei.project.quartz.service.impl;

import com.zhenglei.project.quartz.model.JobInfo;
import com.zhenglei.project.quartz.service.JobService;
import org.quartz.*;
import org.quartz.impl.matchers.GroupMatcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.*;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private Scheduler scheduler;

    private static final String timeZoneId = "Asia/Shanghai";

    @Override
    public void startScheduler() throws SchedulerException {
        scheduler.start();
    }

    @Override
    public void standbyScheduler() throws SchedulerException {
        scheduler.standby();
    }

    @Override
    public void shutdownScheduler() throws SchedulerException {
        scheduler.shutdown();
    }

    @Override
    public List<JobInfo> getAllJobs() throws SchedulerException {
        //Job list
        List<JobInfo> jobs = new ArrayList<>();
        List<String> jobGroups = scheduler.getJobGroupNames();
        Set<JobKey> jobKeySet = new HashSet<>();
        for (String jobGroup : jobGroups) {
            jobKeySet = scheduler.getJobKeys(GroupMatcher.jobGroupEquals(jobGroup));
        }
        for (JobKey jobKey : jobKeySet) {
            List<? extends Trigger> triggers = scheduler.getTriggersOfJob(jobKey);
            for (Trigger trigger : triggers) {
                JobInfo jobInfo = new JobInfo();
                jobInfo.setJobName(jobKey.getName());
                jobInfo.setJobGroup(jobKey.getGroup());
                jobInfo.setJobClassPath(scheduler.getJobDetail(jobKey).getJobClass().getName());
                jobInfo.setDescription(scheduler.getJobDetail(jobKey).getDescription());
                jobInfo.setStatus(scheduler.getTriggerState(trigger.getKey()).name());
                if (trigger instanceof CronTrigger) {
                    jobInfo.setCron(((CronTrigger) trigger).getCronExpression());
                    jobInfo.setTimeZoneId(((CronTrigger) trigger).getTimeZone().getID());
                }
                jobs.add(jobInfo);
            }

        }
        return jobs;
    }

    @Override
    public void addJob(JobInfo jobInfo) throws SchedulerException, ClassNotFoundException, ParseException {
        //查询是否已有相同任务 jobKey可以唯一确定一个任务
        JobKey jobKey = JobKey.jobKey(jobInfo.getJobName(), jobInfo.getJobGroup());
        JobDetail jobDetail = scheduler.getJobDetail(jobKey);
        if (Objects.nonNull(jobDetail)) {
            throw new SchedulerException("Job already exist.");
        }
	    //和执行具体业务的JobBean类分离
        Class<? extends Job> jobClass = null;
        if (!Job.class.isAssignableFrom(Class.forName(jobInfo.getJobClassPath()))) {
            throw new ClassNotFoundException("Class is not a Job.");
        } else {
            jobClass = (Class<? extends Job>) Class.forName(jobInfo.getJobClassPath());
        }

        //任务详情
        jobDetail = JobBuilder.newJob(jobClass)
                .withDescription(jobInfo.getDescription())  //任务描述
                .withIdentity(jobKey) //指定任务
                .usingJobData("id","1")
                .requestRecovery(true)  // 节点宕机后恢复执行[
                .build();

        //根据cron,TimeZone时区,指定执行计划
        CronScheduleBuilder builder = CronScheduleBuilder.cronSchedule(jobInfo.getCron())
                .inTimeZone(TimeZone.getTimeZone(timeZoneId))
                .withMisfireHandlingInstructionDoNothing();

        //触发器
        CronTrigger trigger = TriggerBuilder.newTrigger()
                .withIdentity(jobInfo.getJobName(), jobInfo.getJobGroup())
                .startNow()
                .withSchedule(builder)
                .build();
        //添加任务
        scheduler.scheduleJob(jobDetail, trigger);
    }

    @Override
    public void updateJob(JobInfo jobInfo) throws SchedulerException, ClassNotFoundException {
        JobKey jobKey = JobKey.jobKey(jobInfo.getJobName(), jobInfo.getJobGroup());
        if (!CronExpression.isValidExpression(jobInfo.getCron()) || !scheduler.checkExists(jobKey)) {
            throw new JobExecutionException("Job Not Exist");
        }
        TriggerKey triggerKey = TriggerKey.triggerKey(jobInfo.getJobName(), jobInfo.getJobGroup());

        Class<? extends Job> jobClass = null;
        if (!Job.class.isAssignableFrom(Class.forName(jobInfo.getJobClassPath()))) {
            throw new ClassNotFoundException("Class is not a Job.");
        } else {
            jobClass = (Class<? extends Job>) Class.forName(jobInfo.getJobClassPath());
        }
        //任务详情
        JobDetail jobDetail = JobBuilder.newJob(jobClass)
                .withDescription(jobInfo.getDescription())  //任务描述
                .withIdentity(jobKey) //指定任务
                .build();

        //根据cron,TimeZone时区,指定执行计划
        CronScheduleBuilder builder = CronScheduleBuilder.cronSchedule(jobInfo.getCron())
                .inTimeZone(TimeZone.getTimeZone(timeZoneId))
                .withMisfireHandlingInstructionDoNothing();

        //触发器
        CronTrigger trigger = TriggerBuilder.newTrigger()
                .withIdentity(jobInfo.getJobName(), jobInfo.getJobGroup())
                .startNow()
                .withSchedule(builder)
                .build();

        scheduler.rescheduleJob(triggerKey, trigger);
    }

    @Override
    public void removeJob(String jobName, String jobGroup) throws SchedulerException {
        //获取任务触发器
        TriggerKey triggerKey = TriggerKey.triggerKey(jobName, jobGroup);
        //停止触发器
        scheduler.pauseTrigger(triggerKey);
        //移除触发器
        scheduler.unscheduleJob(triggerKey);
        //删除任务
        scheduler.deleteJob(JobKey.jobKey(jobName, jobGroup));
    }

    @Override
    public void resumeJob(String jobName, String jobGroup) throws SchedulerException {
        //根据jobName,jobGroup获取jobKey 恢复任务
        scheduler.resumeJob(JobKey.jobKey(jobName, jobGroup));
    }

    @Override
    public void pauseAllJobs() throws SchedulerException {
        scheduler.pauseAll();
    }

    @Override
    public void resumeAllJobs() throws SchedulerException {
        scheduler.resumeAll();
    }

    @Override
    public void pauseJob(String jobName, String jobGroup) throws SchedulerException {
        //根据jobName,jobGroup获取jobKey 暂停任务
        scheduler.pauseJob(JobKey.jobKey(jobName, jobGroup));
    }

    @Override
    public void execJob(String jobName, String jobGroup) throws SchedulerException {
        //根据jobName,jobGroup获取jobKey 立即执行任务
        scheduler.triggerJob(JobKey.jobKey(jobName, jobGroup));
    }
}