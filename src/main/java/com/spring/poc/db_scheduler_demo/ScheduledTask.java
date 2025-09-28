package com.spring.poc.db_scheduler_demo;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
//
//@Component
//public class ScheduledTaskProcessor implements BeanPostProcessor, ApplicationContextAware {
//
//    private ApplicationContext applicationContext;
//    private TaskRepository taskRepository;
//
//    @Override
//    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
//        return bean;
//    }
//
//    @Override
//    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
//        if (taskRepository == null) {
//            taskRepository = applicationContext.getBean(TaskRepository.class);
//        }
//
//        Class<?> beanClass = bean.getClass();
//        ScheduledTask annotation = beanClass.getAnnotation(ScheduledTask.class);
//
//        if (annotation != null) {
//            registerTask(annotation, beanClass.getSimpleName());
//        }
//
//        return bean;
//    }
//
//    private void registerTask(ScheduledTask annotation, String className) {
//        Task task = new Task();
//        task.setTaskId(className + "_" + System.currentTimeMillis());
//        task.setTaskName(annotation.name().isEmpty() ? className : annotation.name());
//        task.setCreatedAt(LocalDateTime.now());
//        task.setStatus("REGISTERED");
//
//        // Set scheduled time based on annotation values
//        if (annotation.fixedDelay() > 0) {
//            task.setScheduledTime(LocalDateTime.now().plusMillis(annotation.initialDelay() + annotation.fixedDelay()));
//        } else if (!annotation.cronExpression().isEmpty()) {
//            // For cron expressions, you might want to add additional logic here
//            task.setScheduledTime(LocalDateTime.now().plusMillis(annotation.initialDelay()));
//        }
//
//        taskRepository.save(task);
//    }
//
//    @Override
//    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
//        this.applicationContext = applicationContext;
//    }
//}


@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ScheduledTask {
    String name() default "";
}
