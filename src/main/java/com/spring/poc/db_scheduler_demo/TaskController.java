package com.spring.poc.db_scheduler_demo;

import com.github.kagkarlsson.scheduler.SchedulerClient;
import com.github.kagkarlsson.scheduler.task.TaskInstance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final SchedulerClient scheduler;

    public TaskController(SchedulerClient scheduler) {
        this.scheduler = scheduler;
    }

    @PutMapping("/{taskName}/{taskId}/{data}")
    public ResponseEntity<Map<String, String>> scheduleTask(
            @PathVariable String taskId,
            @PathVariable String data,
            @PathVariable String taskName) {

        if(taskName.equals("DATA_PURGE")){

            TaskInstance<Integer> integerData = new TaskInstance.Builder<Integer>(taskName, taskId).data(Integer.parseInt(data)).build();
            scheduler.schedule(integerData, Instant.now(),
                    SchedulerClient.ScheduleOptions.WHEN_EXISTS_RESCHEDULE);

        } else  {
            TaskInstance<String> integerData = new TaskInstance.Builder<String>(taskName, taskId).data(data).build();
            scheduler.schedule(integerData, Instant.now(),
                    SchedulerClient.ScheduleOptions.WHEN_EXISTS_RESCHEDULE);
        }





        // Prepare response
        Map<String, String> response = new HashMap<>();
        response.put("status", "scheduled");
        response.put("taskId", taskId);
        response.put("taskName", taskName);
        response.put("message", "Task scheduled successfully");

        return ResponseEntity.ok(response);
    }
}

