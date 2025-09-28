//package com.spring.poc.db_scheduler_demo;
//
//import org.springframework.beans.BeansException;
//import org.springframework.beans.factory.config.BeanDefinition;
//import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
//import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
//import org.springframework.beans.factory.support.BeanDefinitionBuilder;
//import org.springframework.beans.factory.support.BeanDefinitionRegistry;
//import org.springframework.beans.factory.support.GenericBeanDefinition;
//import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.type.filter.AnnotationTypeFilter;
//
//import java.util.Set;
//
//@Configuration
//public class DynamicBeanConfiguration implements BeanFactoryPostProcessor {
//
//    @Override
//    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
//        BeanDefinitionRegistry registry = (BeanDefinitionRegistry) beanFactory;
//
//        // Define a new bean
//        BeanDefinitionBuilder builder = BeanDefinitionBuilder
//                .genericBeanDefinition(DefaultOneTimeTask.class)
//                .addConstructorArgValue("DATA_PURGE")
//                .addConstructorArgValue(Integer.class);
//
//
//        // Register the bean
//        registry.registerBeanDefinition("dataPurgeTask", builder.getBeanDefinition());
//    }
//}
//
//
//
