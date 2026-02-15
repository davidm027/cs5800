package model.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import model.task.Task;
import model.user.ProjectLead;
import model.user.TeamMember;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProjectMediatorTest {

    private Project project;
    private ProjectLead lead;
    private TeamMember bob;
    private TeamMember carol;

    @BeforeEach
    void setUp() {
        TeamMember baseLead = new TeamMember("Alice", "Smith");
        lead = new ProjectLead(baseLead);
        project = new Project("Website Redesign", lead);

        bob = new TeamMember("Bob", "Jones");
        carol = new TeamMember("Carol", "Nguyen");
    }

    @Test
    void testProjectContainsLeadOnCreation() {
        assertTrue(project.getMembers().contains(lead));
    }

    @Test
    void testAddUser() {
        int before = project.getMembers().size();
        project.addUser(lead, bob);
        assertEquals(before + 1, project.getMembers().size());
        assertTrue(project.getMembers().contains(bob));
    }

    @Test
    void testAddUserNonLeadCaller() {
        assertThrows(IllegalArgumentException.class,
            () -> project.addUser(bob, carol));
    }

    @Test
    void testRemoveUser() {
        project.addUser(lead, bob);
        assertTrue(project.getMembers().contains(bob));

        project.removeUser(lead, bob);

        assertFalse(project.getMembers().contains(bob));
    }

    @Test
    void testRemoveUserNonLeadCaller() {
        project.addUser(lead, bob);
        project.addUser(lead, carol);

        assertThrows(IllegalArgumentException.class,
            () -> project.removeUser(bob, carol));
    }

    @Test
    void testCreateTask() {
        Task task = project.createTask(lead, "Design landing page");
        assertNotNull(task);
        assertTrue(project.getTasks().contains(task));
        assertEquals("Design landing page", task.getTaskName());
    }

    @Test
    void testCreateTaskNonLeadCaller() {
        assertThrows(IllegalArgumentException.class,
            () -> project.createTask(bob, "Illegal task creation"));
    }

    @Test
    void testAddStatusUpdate() {
        project.addUser(lead, bob);
        Task task = project.createTask(lead, "Implement login flow");

        int before = task.getStatusUpdates().size();

        project.addStatusUpdate(bob, task, "Started on login");

        assertEquals(before + 1, task.getStatusUpdates().size());
        assertEquals("Started on login",
            task.getStatusUpdates().get(task.getStatusUpdates().size() - 1).getUpdateMessage());
    }

    @Test
    void testAddStatusUpdateNonMemberCaller() {
        Task task = project.createTask(lead, "Implement login flow");
        assertThrows(IllegalArgumentException.class,
            () -> project.addStatusUpdate(bob, task, "Trying to update without membership"));
    }
}
