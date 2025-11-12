package com.example.student_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration //marking class as spring configuration class
public class AsyncConfig {

    @Bean(name = "taskExecutor")
    public ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor ex = new ThreadPoolTaskExecutor();
        ex.setCorePoolSize(10);      // number of threads always kept ready even idle
        ex.setMaxPoolSize(20);       // max threads if many tasks arrive and created
        ex.setQueueCapacity(100);    // tasks queued before creating extra threads
        ex.setThreadNamePrefix("async-");
        ex.initialize();
        return ex;
    }
}


