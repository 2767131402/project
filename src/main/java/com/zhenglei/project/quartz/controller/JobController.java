package com.zhenglei.project.quartz.controller;

import com.zhenglei.project.quartz.model.JobInfo;
import com.zhenglei.project.quartz.service.JobService;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/job")
public class JobController {

    @Autowired
    JobService jobService;

    @GetMapping("/startScheduler")
    public String startScheduler() throws SchedulerException {
        jobService.startScheduler();
        return "Operation Succeeded.";
    }

    @GetMapping("/standbyScheduler")
    public String standbyScheduler() throws SchedulerException {
        jobService.standbyScheduler();
        return "Operation Succeeded.";
    }

    @GetMapping("/shutdownScheduler")
    public String shutdownScheduler() throws SchedulerException {
        jobService.shutdownScheduler();
        return "Operation Succeeded.";
    }

    @GetMapping("/getAllJobs")
    public List<JobInfo> getAllJobs() throws SchedulerException {
        return jobService.getAllJobs();
    }

    @PostMapping("/addJob")
    public String addJob(@RequestBody JobInfo jobInfo) throws SchedulerException, ClassNotFoundException, ParseException {
        jobService.addJob(jobInfo);
        return "Operation Succeeded.";
    }

    @PostMapping("/updateJob")
    public String updateJob(@RequestBody JobInfo jobInfo) throws SchedulerException, ParseException, ClassNotFoundException {
        jobService.updateJob(jobInfo);
        return "Operation Succeeded.";
    }

    @PostMapping("/removeJob")
    public String removeJob(String jobName, String jobGroup) throws SchedulerException {
        jobService.removeJob(jobName, jobGroup);
        return "Operation Succeeded.";
    }

    @PostMapping("/pauseJob")
    public String pauseJob(String jobName, String jobGroup) throws SchedulerException {
        jobService.pauseJob(jobName, jobGroup);
        return "Operation Succeeded.";
    }

    @PostMapping("/resumeJob")
    public String resumeJob(String jobName, String jobGroup) throws SchedulerException {
        jobService.resumeJob(jobName, jobGroup);
        return "Operation Succeeded.";
    }

    @GetMapping("/pauseAllJobs")
    public String pauseAllJobs() throws SchedulerException {
        jobService.pauseAllJobs();
        return "Operation Succeeded.";
    }

    @GetMapping("/resumeAllJobs")
    public String resumeAllJobs() throws SchedulerException {
        jobService.resumeAllJobs();
        return "Operation Succeeded.";
    }

    @PostMapping("/execJob")
    public String execJob(String jobName, String jobGroup) throws SchedulerException {
        jobService.execJob(jobName, jobGroup);
        return "Operation Succeeded.";
    }
}