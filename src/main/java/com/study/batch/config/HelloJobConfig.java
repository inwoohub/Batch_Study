package com.study.batch.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class HelloJobConfig {

    @Bean
    public Job helloJob(JobRepository jobRepository, Step helloStep) {
        Job helloJob = new JobBuilder("helloJob", jobRepository)
                .start(helloStep)
                .build();
        return helloJob;
    }

    @Bean Job iwJob(JobRepository jobRepository, Step iwStep, Step iwStep_V2) {
        return new JobBuilder("iwJob", jobRepository)
                .start(iwStep)
                .next(iwStep_V2)
                .build();
    }

    @Bean
    public Step helloStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        TaskletStep helloStep = new StepBuilder("helloStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Hello Spring Batch");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();

        return helloStep;
    }

    @Bean
    public Step iwStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("iwStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("인우의 테스트 스탭!");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }

    @Bean
    public Step iwStep_V2(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("iwStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("인우의 테스트 스탭 2!!");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }

}
