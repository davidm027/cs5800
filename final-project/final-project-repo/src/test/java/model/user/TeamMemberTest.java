package model.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import model.project.Project;
import org.junit.jupiter.api.Test;

class TeamMemberTest {

    @Test
    void testGetFullName() {
        TeamMember member = new TeamMember("Alice", "Smith");
        assertEquals("Alice Smith", member.getFullName());
    }

    @Test
    void testNewTeamMemberNoProject() {
        TeamMember member = new TeamMember("Bob", "Jones");
        assertNull(member.getCurrentProject());
    }

    @Test
    void testAssignTeamMemberToProject() {
        TeamMember member = new TeamMember("Carol", "Nguyen");
        Project dummy = new Project("Dummy Project", null);
        member.setProject(dummy);
        assertSame(dummy, member.getCurrentProject());
    }

    @Test
    void testProjectLeadDoesntChangeTM() {
        TeamMember base = new TeamMember("Alice", "Smith");
        ProjectLead lead = new ProjectLead(base);

        assertEquals(base.getFullName(), lead.getFullName());
        assertEquals(base.getId(), lead.getId());
    }
}
