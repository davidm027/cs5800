import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestProjectLead {

    User user1;
    ProjectLead leader;
    Project p1;
    Task t;

    @BeforeEach
    void setUp() {
        user1 = new TeamMember("Alice", "Lastname");
        leader = new ProjectLead("Bob", "Smith");
        p1 = new Project();
        t = new Task(TaskStatus.TODO, p1);
    }

    @Test
    void addsUserToProject() {
        leader.addUserToProject(user1);
        assertEquals(p1, user1.getCurrentProject().get());
    }

    @Test
    void deletesUserFromProject() {
        leader.addUserToProject(user1);
        leader.deleteUserFromProject(user1);
        assertTrue(!user1.getCurrentProject().isPresent());
    }

    @Test
    void addsTaskToProject() {
        Task t = new Task(TaskStatus.TODO, p1);
        leader.addUserToProject(user1);
        leader.addTaskToProject(t);
        leader.assignToTask(user1, t);
        assertEquals(1, user1.getCurrentTasks().size());
    }

    @Test
    void deletesTaskFromProject() {
        leader.addUserToProject(user1);
        leader.addTaskToProject(t);
        leader.assignToTask(user1, t);
        leader.deleteTaskFromProject(t);
        assertEquals(0, user1.getCurrentTasks().size());
    }

}
