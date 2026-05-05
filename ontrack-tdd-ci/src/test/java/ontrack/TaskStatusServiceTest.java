package ontrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TaskStatusServiceTest {

    @Test
    public void testCompletedTaskStatus() {
        TaskStatusService service = new TaskStatusService();
        String result = service.checkStatus("1.1P");
        assertEquals("Done", result);
    }
}