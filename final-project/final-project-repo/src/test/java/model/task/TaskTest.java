package model.task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void testNewTask() {
        Task task = new Task("Set up CI/CD", TaskStatus.TODO);

        assertEquals("Set up CI/CD", task.getTaskName());
        assertEquals(TaskStatus.TODO, task.getTaskStatus());
    }

    @Test
    void testNewTaskFactory() {
        TaskFactory factory = new TaskFactory();

        Task task = factory.createTodoTask("Design landing page");
        List<StatusUpdate> updates = task.getStatusUpdates();

        assertFalse(updates.isEmpty());
        String firstMessage = updates.get(0).getUpdateMessage().toLowerCase();
        assertTrue(firstMessage.contains("created"));
    }

    @Test
    void testAddUpdate() {
        Task task = new Task("Implement login", TaskStatus.TODO);

        task.addUpdate("Starting implementation");
        task.addUpdate("Halfway done");
        task.addUpdate("Ready for review");

        List<StatusUpdate> updates = task.getStatusUpdates();
        assertEquals(4, updates.size()); // take into account the first update
        assertEquals("(task created)", updates.get(0).getUpdateMessage());
        assertEquals("Starting implementation", updates.get(1).getUpdateMessage());
        assertEquals("Halfway done", updates.get(2).getUpdateMessage());
        assertEquals("Ready for review", updates.get(3).getUpdateMessage());
    }

    @Test
    void testToString() {
        Task task = new Task("Refactor project service", TaskStatus.TODO);
        assertEquals("Refactor project service", task.toString());
    }
}
