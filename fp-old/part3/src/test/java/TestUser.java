import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUser {

    User user1;
    ProjectLead leader;
    Project p1;

    @BeforeEach
    void setUp() {
        user1 = new TeamMember("Alice", "Lastname");
        leader = new ProjectLead("Bob", "Smith");
        p1 = new Project();
    }

    @Test
    void getsFirstName() {
        assertEquals("Alice", user1.getFirstName());
    }

    @Test
    void getsLastName() {
        assertEquals("Lastname", user1.getLastName());
    }

    @Test
    void setsFirstName() {
        user1.setFirstName("Inez");
        assertEquals("Inez", user1.getFirstName());
    }

    @Test
    void setsLastName() {
        user1.setLastName("Lopez");
        assertEquals("Lopez", user1.getLastName());
    }

    @Test
    void getsCurrentProject() {
        assertTrue(!user1.getCurrentProject().isPresent());
    }

    @Test
    void setsCurrentProject() {
        assertTrue(!user1.getCurrentProject().isPresent());

        leader.addUserToProject(user1);
        assertEquals(p1, user1.getCurrentProject().orElseThrow());
    }

    @Test
    void getsCurrentTasksEmpty() {
        assertEquals(0, user1.getCurrentTasks().size());
    }

    @Test
    void getsCurrentTasksNonEmpty() {
        assertEquals(0, user1.getCurrentTasks().size());

        Task t = new Task(TaskStatus.TODO, p1);
        leader.addUserToProject(user1);
        leader.addTaskToProject(t);
        leader.assignToTask(user1, t);
        assertEquals(1, user1.getCurrentTasks().size());
    }

}
