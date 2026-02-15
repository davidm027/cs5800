package model.project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.task.StatusUpdate;
import model.task.Task;
import model.user.ProjectLead;
import model.user.TeamMember;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectObserverTest {

    private Project project;
    private ProjectLead lead;
    private CountingUser bob;
    private CountingUser carol;

    @BeforeEach
    void setUp() {
        TeamMember baseLead = new TeamMember("Alice", "Smith");
        lead = new ProjectLead(baseLead);
        project = new Project("Observer Test Project", lead);

        bob = new CountingUser("Bob", "Jones");
        carol = new CountingUser("Carol", "Nguyen");

        project.addUser(lead, bob);
        project.addUser(lead, carol);
    }

    @Test
    void testAddStatusUpdateNotifyMembers() {
        Task task = project.createTask(lead, "Set up CI/CD");

        CountingUser leadCounting = new CountingUser("Lead", "User") {
            @Override
            public void onStatusUpdate(Project project, Task task, StatusUpdate update) {
                super.onStatusUpdate(project, task, update);
            }
        };

        int beforeBob = bob.notifications;
        int beforeCarol = carol.notifications;

        project.addStatusUpdate(bob, task, "Pipeline green on main");

        assertEquals(beforeBob + 1, bob.notifications);
        assertEquals(beforeCarol + 1, carol.notifications);
    }

    static class CountingUser extends TeamMember {

        int notifications = 0;

        CountingUser(String firstName, String lastName) {
            super(firstName, lastName);
        }

        @Override
        public void onStatusUpdate(Project project, Task task, StatusUpdate update) {
            notifications++;
        }
    }
}
