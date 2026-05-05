package ontrack;

import java.util.HashMap;
import java.util.Map;

public class TaskStatusService {

    private Map<String, String> taskStatus = new HashMap<>();

    public TaskStatusService() {
    	taskStatus.put("1.1P", "Done");
    }

    public String checkStatus(String taskName) {
        return taskStatus.getOrDefault(taskName, "Task Not Found");
    }
}