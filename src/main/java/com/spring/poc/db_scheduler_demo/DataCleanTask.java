package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.task.ExecutionContext;
import com.github.kagkarlsson.scheduler.task.TaskInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@ScheduledTask(name = "DATA_CLEAN")
@Component
public class DataCleanTask implements ExecutableTask<String> {
    private static final Logger log = LoggerFactory.getLogger(DataPurgeTask.class);

    public void executeOnce(TaskInstance<String> taskInstance, ExecutionContext executionContext) {
        log.info("Executed data clean task for name: {}, id: {}, data: {}", taskInstance.getTaskName(),
                taskInstance.getId(), taskInstance.getData());
    }
}
