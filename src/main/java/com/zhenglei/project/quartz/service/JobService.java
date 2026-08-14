package com.zhenglei.project.quartz.service;

import com.zhenglei.project.quartz.model.JobInfo;
import org.quartz.SchedulerException;
import org.springframework.web.bind.annotation.RequestBody;
import java.text.ParseException;
import java.util.List;

/**
 * @author : Mao
 * 该接口按需定义定时任务全生命周期方法
 * 包括  启动Scheduler、暂停Scheduler、关闭Scheduler、获取所有执行中的Jobs
 * 新增Job、更新Job、删除Job、暂停Job、恢复Job、暂停所有Jobs、恢复所有Jobs、立即执行一个Job(主要是用于执行一次任务的场景)
 * 注意： standbyScheduler将暂停所有Jobs（包括新添加的），pauseAllJobs将暂停所有已添加的Jobs（新添加的不受影响）
 */
public interface JobService {

    /**
     * 启动Scheduler
     */
    void startScheduler() throws SchedulerException;

    /**
     * 暂停Scheduler
     */
    void standbyScheduler() throws SchedulerException;

    /**
     * 关闭Scheduler
     */
    void shutdownScheduler() throws SchedulerException;

    /**
     * 获取所有执行中的Jobs
     *
     * @return 任务信息
     */
    List<JobInfo> getAllJobs() throws SchedulerException;

    /**
     * 新增一个Job
     *
     * @param jobInfo 任务信息
     */
    void addJob(@RequestBody JobInfo jobInfo) throws SchedulerException, ClassNotFoundException, ParseException;

    /**
     * 更新一个Job
     *
     * @param jobInfo 任务信息
     */
    void updateJob(@RequestBody JobInfo jobInfo) throws SchedulerException, ParseException, ClassNotFoundException;

    /**
     * 删除一个Job
     *
     * @param jobName  任务名称
     * @param jobGroup 任务组
     */
    void removeJob(String jobName, String jobGroup) throws SchedulerException;

    /**
     * 暂停一个Job
     *
     * @param jobName  任务名称
     * @param jobGroup 任务组
     */
    void pauseJob(String jobName, String jobGroup) throws SchedulerException;

    /**
     * 恢复一个Job
     *
     * @param jobName  任务名称
     * @param jobGroup 任务组
     */
    void resumeJob(String jobName, String jobGroup) throws SchedulerException;

    /**
     * 暂停所有Jobs
     */
    void pauseAllJobs() throws SchedulerException;

    /**
     * 恢复所有Jobs
     */
    void resumeAllJobs() throws SchedulerException;

    /**
     * 立即执行一个Job(主要是用于执行一次任务的场景)
     *
     * @param jobName  任务名称
     * @param jobGroup 任务组
     */
    void execJob(String jobName, String jobGroup) throws SchedulerException;

}