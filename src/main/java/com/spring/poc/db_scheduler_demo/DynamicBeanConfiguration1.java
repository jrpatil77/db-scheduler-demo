package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.task.ExecutionContext;
import com.github.kagkarlsson.scheduler.task.TaskInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.filter.AnnotationTypeFilter;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.function.BiConsumer;

@Configuration
public class DynamicBeanConfiguration1 implements BeanFactoryPostProcessor{

    private static final Logger log = LoggerFactory.getLogger(AppConfiguration.class);

    private static final String BASE_PACKAGE = "com.spring.poc.db_scheduler_demo"; // Adjust this to your base package

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        BeanDefinitionRegistry registry = (BeanDefinitionRegistry) beanFactory;

        scanAndRegisterBeans(registry, beanFactory);
    }

    private void scanAndRegisterBeans(BeanDefinitionRegistry registry, ConfigurableListableBeanFactory beanFactory) {
        // Create scanner and disable default filters (that is the 'false' argument)
        ClassPathScanningCandidateComponentProvider scanner =
                new ClassPathScanningCandidateComponentProvider(false);

        // Add include filter to scan for classes annotated with @ScheduledTask
        scanner.addIncludeFilter(new AnnotationTypeFilter(ScheduledTask.class));

        // Get all candidates
        Set<BeanDefinition> candidates =
                scanner.findCandidateComponents(BASE_PACKAGE);

        for (BeanDefinition beanDefinition : candidates) {
            try {
                // Get the actual class from the bean definition
                Class<?> clazz = Class.forName(beanDefinition.getBeanClassName());
                ScheduledTask annotation = clazz.getAnnotation(ScheduledTask.class);

                if (annotation != null) {
                    registerScheduledTaskBean(registry, clazz, annotation, beanFactory);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("Failed to load class: " + beanDefinition.getBeanClassName(), e);
            }
        }
    }

    private void registerScheduledTaskBean(BeanDefinitionRegistry registry,
                                           Class<?> taskClass,
                                           ScheduledTask annotation, ConfigurableListableBeanFactory beanFactory) {
        // Create bean name - use simple class name with first letter lowercase
        String beanName = "proxyTask" + taskClass.getSimpleName();



        Object bean = beanFactory.getBean(taskClass);


        BiConsumer<TaskInstance<Integer>, ExecutionContext> taskInstanceExecutionContextBiConsumer = (TaskInstance<Integer> v1, ExecutionContext v2) -> {
            if (bean instanceof ExecutableTask) {
                ((ExecutableTask) bean).executeOnce(v1, v2);
            }
        };


        // Create bean definition builder
        // Define a new bean
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(DefaultOneTimeTask.class)
                .addConstructorArgValue(annotation.name())
                .addConstructorArgValue(findGenericType(taskClass))
                .addConstructorArgValue(taskInstanceExecutionContextBiConsumer);

        // Register the bean
        registry.registerBeanDefinition(beanName, builder.getBeanDefinition());
    }

    private Class<?> findGenericType(Class<?> clazz) {
        // Find the ExecutableTask interface in the class hierarchy
        Type[] interfaces = clazz.getGenericInterfaces();
        for (Type type : interfaces) {
            if (type instanceof ParameterizedType) {
                ParameterizedType paramType = (ParameterizedType) type;
                if (paramType.getRawType().equals(ExecutableTask.class)) {
                    // Get the first generic type parameter
                    Type[] typeArguments = paramType.getActualTypeArguments();
                    if (typeArguments.length > 0) {
                        Type typeArg = typeArguments[0];
                        if (typeArg instanceof Class) {
                            return (Class<?>) typeArg;
                        }
                    }
                }
            }
        }

        return null;
    }
}
