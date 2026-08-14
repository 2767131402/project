package com.zhenglei.project.quartz.config;

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import org.quartz.utils.DBConnectionManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

@Configuration
public class QuartzManualConfig {

    @Autowired
    private DataSource dataSource;  // 注入的是 DynamicRoutingDataSource

    @Bean
    public SchedulerFactoryBean schedulerFactoryBean() {
        // 1. 获取真实的 master 数据源
        DynamicRoutingDataSource dynamicDataSource = (DynamicRoutingDataSource) dataSource;
        DataSource masterDataSource = dynamicDataSource.getDataSource("master");
        if (masterDataSource == null) {
            throw new IllegalStateException("DataSource 'master' not found");
        }

        // 2. 手动注册数据源到 Quartz 的 DBConnectionManager（使用任意自定义名称）
        String dsName = "myQuartzDS";
        // Quartz 2.3.x 的 DBConnectionManager 需要一个 ConnectionProvider，
        // 我们可以用简单的包装类实现。
        // 注意：此处直接使用 DataSource 的 getConnection 方法
        DBConnectionManager.getInstance().addConnectionProvider(
                dsName,
                new org.quartz.utils.ConnectionProvider() {
                    @Override
                    public Connection getConnection() throws SQLException {
                        return masterDataSource.getConnection();
                    }
                    @Override
                    public void shutdown() throws SQLException {
                        // 无需关闭，由 Spring 管理
                    }
                    @Override
                    public void initialize() throws SQLException {
                        // 无需初始化
                    }
                }
        );

        // 3. 构建 Quartz 属性
        Properties quartzProps = new Properties();
        quartzProps.setProperty("org.quartz.scheduler.instanceName", "MyClusteredScheduler");
        quartzProps.setProperty("org.quartz.scheduler.instanceId", "AUTO");
        quartzProps.setProperty("org.quartz.jobStore.class", "org.quartz.impl.jdbcjobstore.JobStoreTX");
        quartzProps.setProperty("org.quartz.jobStore.driverDelegateClass", "org.quartz.impl.jdbcjobstore.StdJDBCDelegate");
        quartzProps.setProperty("org.quartz.jobStore.tablePrefix", "QRTZ_");
        quartzProps.setProperty("org.quartz.jobStore.isClustered", "true");
        quartzProps.setProperty("org.quartz.jobStore.clusterCheckinInterval", "10000");
        quartzProps.setProperty("org.quartz.threadPool.threadCount", "10");
        // ★ 关键：指定数据源名称，与上面注册的名称一致
        quartzProps.setProperty("org.quartz.jobStore.dataSource", dsName);

        // 4. 创建 SchedulerFactoryBean（不调用 setDataSource）
        SchedulerFactoryBean factory = new SchedulerFactoryBean();
        factory.setQuartzProperties(quartzProps);
        factory.setSchedulerName("MyClusteredScheduler");
        factory.setWaitForJobsToCompleteOnShutdown(true);
        factory.setAutoStartup(true);

        return factory;
    }
}