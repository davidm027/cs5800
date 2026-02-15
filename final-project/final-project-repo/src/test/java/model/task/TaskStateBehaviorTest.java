package model.task;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaskStateBehaviorTest {

    @Test
    void testTaskUpdateToInProgress() {
        Task task = new Task("Implement search", TaskStatus.TODO);
        task.addUpdate("Started implementing search");
        assertEquals(TaskStatus.IN_PROGRESS, task.getTaskStatus());
    }

    @Test
    void testTaskUpdateToCompleted() {
        Task task = new Task("Implement search", TaskStatus.IN_PROGRESS);
        task.addUpdate("Finished implementing search, all tests passing");
        assertEquals(TaskStatus.COMPLETED, task.getTaskStatus());
    }

    @Test
    void testTaskUpdateToCompletedAndStaysThere() {
        Task task = new Task("Implement search", TaskStatus.COMPLETED);
        task.addUpdate("Minor tweak to logging only");
        task.addUpdate("No behavior changes");
        assertEquals(TaskStatus.COMPLETED, task.getTaskStatus());
    }
}
