package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.task.ExecutionContext;
import com.github.kagkarlsson.scheduler.task.TaskInstance;

public interface ExecutableTask<T> {
    void executeOnce(TaskInstance<T> taskInstance, ExecutionContext executionContext);
}