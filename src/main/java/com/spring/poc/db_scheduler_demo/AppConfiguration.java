package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.task.Task;
import com.github.kagkarlsson.scheduler.task.TaskInstance;
import com.github.kagkarlsson.scheduler.task.helper.RecurringTask;
import com.github.kagkarlsson.scheduler.task.helper.Tasks;
import com.github.kagkarlsson.scheduler.task.schedule.Schedules;
import org.hibernate.sql.exec.spi.ExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

import static com.github.kagkarlsson.scheduler.task.schedule.Schedules.fixedDelay;

@Configuration
public class AppConfiguration {
    private static final Logger log = LoggerFactory.getLogger(AppConfiguration.class);

//    @Bean
//    public List<Task<Void>> stateTrackingRecurring() {
//        log.info("Registration of multiple beans");
//        RecurringTask<Void> basicRecurringTask1 = recurringTask();
//        RecurringTask<Void> basicRecurringTask2 = recurringTask();
//        RecurringTask<Void> basicRecurringTask3 = recurringTask();
//        RecurringTask<Void> basicRecurringTask4 = recurringTask();
//
//        return List.of(basicRecurringTask1, basicRecurringTask2, basicRecurringTask3, basicRecurringTask4);
//    }
//
//    @Bean
//    public RecurringTask<Void> recurringTask() {
//        String string = UUID.randomUUID().toString();
//        log.info("Registration of  bean : {}", string);
//        return Tasks.recurring(string, fixedDelay(Duration.ofMinutes(1)))
//                .execute(
//                        (instance, ctx) -> {
//                            log.info("Running recurring-simple-task. Instance: {}, ctx: {}", instance, ctx);
//                        });
//    }
}


