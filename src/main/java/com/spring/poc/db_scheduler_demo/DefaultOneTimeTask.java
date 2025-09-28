package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.task.ExecutionContext;
import com.github.kagkarlsson.scheduler.task.TaskInstance;
import com.github.kagkarlsson.scheduler.task.helper.OneTimeTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class DefaultOneTimeTask<T> extends OneTimeTask<T> {
    private static final Logger log = LoggerFactory.getLogger(DefaultOneTimeTask.class);
    private final BiConsumer<TaskInstance<T>, ExecutionContext> consumer;

    public DefaultOneTimeTask(String name, Class<T> dataClass, BiConsumer<TaskInstance<T>, ExecutionContext> consumer) {
        super(name, dataClass);
        this.consumer = consumer;
    }

    @Override
    public void executeOnce(TaskInstance<T> taskInstance, ExecutionContext executionContext) {
        log.info("Executed DefaultOneTimeTask for name: {}, id: {}, data: {}",taskInstance.getTaskName(),
                taskInstance.getId(),  taskInstance.getData());
        consumer.accept(taskInstance, executionContext);
    }
}
