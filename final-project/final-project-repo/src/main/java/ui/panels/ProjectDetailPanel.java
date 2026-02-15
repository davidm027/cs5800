package ui.panels;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import model.project.Project;
import model.task.Task;
import model.user.User;
import service.AppContext;
import service.ProjectService;
import ui.MainFrame;
import ui.dialogs.NewStatusUpdateDialog;
import ui.dialogs.NewTaskDialog;
import ui.dialogs.NewUserDialog;
import ui.dialogs.TaskDetailDialog;

public class ProjectDetailPanel extends JPanel {

    private final ProjectService projectService =
        AppContext.getInstance().getProjectService();
    private final MainFrame mainFrame;
    private Project project;
    private final JLabel projectLabel;
    private final KanbanPanel kanbanPanel;

    public ProjectDetailPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        projectLabel = new JLabel("Project: ");
        add(projectLabel, BorderLayout.NORTH);

        kanbanPanel = new KanbanPanel();
        add(kanbanPanel, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton addUserBtn = new JButton("Add User");
        JButton addTaskBtn = new JButton("Add Task");
        JButton addUpdateBtn = new JButton("Add Status Update");
        JButton backBtn = new JButton("Back");
        JButton viewMembersBtn = new JButton("View Members");
        JButton viewTaskBtn = new JButton("View Task");
        viewTaskBtn.addActionListener(e -> viewTask());
        bottom.add(viewTaskBtn);

        viewMembersBtn.addActionListener(e -> viewMembers());
        bottom.add(viewMembersBtn);

        addUserBtn.addActionListener(e -> addUser());
        addTaskBtn.addActionListener(e -> addTask());
        addUpdateBtn.addActionListener(e -> addUpdate());
        backBtn.addActionListener(e -> mainFrame.showProjectList());

        bottom.add(addUserBtn);
        bottom.add(addTaskBtn);
        bottom.add(addUpdateBtn);
        bottom.add(backBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    public void setProject(Project project) {
        this.project = project;
        projectLabel.setText("Project: " + project.getName());
        kanbanPanel.setProject(project);
    }

    private void addUser() {
        if (project == null) {
            return;
        }

        NewUserDialog dialog = new NewUserDialog();
        User newUser = dialog.showDialog();

        if (newUser != null) {
            project.addUser(project.getLead(), newUser);
            JOptionPane.showMessageDialog(this, "User added to project.");
            kanbanPanel.reload();
        }
    }

    private void addTask() {
        if (project == null) {
            return;
        }

        NewTaskDialog dialog = new NewTaskDialog();
        String description = dialog.showDialog();

        if (description != null) {
            projectService.createTask(project, description);
            kanbanPanel.reload();
        }
    }

    private void addUpdate() {
        if (project == null) {
            return;
        }

        Task task = kanbanPanel.getSelectedTask();
        if (task == null) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }

        NewStatusUpdateDialog dialog = new NewStatusUpdateDialog();
        String text = dialog.showDialog();

        if (text != null) {
            User actor = project.getUsers().get(0);
            projectService.addStatusUpdate(project, actor, task, text);
            kanbanPanel.reload();
        }
    }

    private void viewMembers() {
        if (project == null) {
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Lead: ").append(project.getLead().getFullName()).append("\n\n");
        sb.append("Members:\n");

        for (User u : project.getUsers()) {
            sb.append(" - ").append(u.getFullName()).append("\n");
        }

        JOptionPane.showMessageDialog(
            this,
            sb.toString(),
            "Project Members",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void viewTask() {
        Task task = kanbanPanel.getSelectedTask();
        if (task == null) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }
        TaskDetailDialog.showFor(task);
    }


}
