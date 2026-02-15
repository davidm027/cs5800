package model.user;

import java.util.List;
import model.project.Project;
import model.task.Task;

// TeamMember decorator
public class ProjectLead implements User {

    private final TeamMember elevatedTeamMember;

    public ProjectLead(TeamMember teamMember) {
        this.elevatedTeamMember = teamMember;
    }

    @Override
    public String getFirstName() {
        return elevatedTeamMember.getFirstName();
    }

    @Override
    public String getLastName() {
        return elevatedTeamMember.getLastName();
    }

    @Override
    public int getId() {
        return elevatedTeamMember.getId();
    }

    @Override
    public List<Task> getCurrentTasks() {
        return elevatedTeamMember.getCurrentTasks();
    }

    @Override
    public Project getCurrentProject() {
        return elevatedTeamMember.getCurrentProject();
    }

    @Override
    public void setProject(Project project) {
        this.elevatedTeamMember.setProject(project);
    }

    public boolean canManageProject(Project project) {
        return this.equals(project.getProjectLead());
    }

}
