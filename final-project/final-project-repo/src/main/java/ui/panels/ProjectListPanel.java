package ui.panels;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import model.project.Project;
import service.AppContext;
import service.ProjectService;
import ui.MainFrame;
import ui.dialogs.NewProjectDialog;

public class ProjectListPanel extends JPanel {

    private final ProjectService projectService =
        AppContext.getInstance().getProjectService();
    private final MainFrame mainFrame;
    private final DefaultListModel<Project> projectListModel;
    private final JList<Project> projectList;

    public ProjectListPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        projectListModel = new DefaultListModel<>();
        projectList = new JList<>(projectListModel);
        projectList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                    int index = projectList.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        projectList.setSelectedIndex(index);
                        openProject();
                    }
                }
            }
        });

        add(new JScrollPane(projectList), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton newBtn = new JButton("New Project");
        JButton openBtn = new JButton("Open Project");
        JButton delBtn = new JButton("Delete Project");

        newBtn.addActionListener(e -> createProject());
        openBtn.addActionListener(e -> openProject());
        delBtn.addActionListener(e -> deleteProject());

        bottom.add(newBtn);
        bottom.add(openBtn);
        bottom.add(delBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    public void reloadProjects() {
        projectListModel.clear();
        for (Project p : projectService.loadAllProjects()) {
            projectListModel.addElement(p);
        }
    }

    private void createProject() {
        NewProjectDialog dialog = new NewProjectDialog();
        // Instead of constructing Project directly, get the raw data:
        Project r = dialog.showDialog(); // e.g. holds projectName, leadFirst, leadLast

        if (r != null) {
            Project newProject = projectService.createProject(
                r.getName(),
                r.getProjectLead().getFirstName(),
                r.getProjectLead().getLastName()
            );
            reloadProjects();
        }
    }

    private void openProject() {
        Project selected = projectList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a project first.");
            return;
        }
        mainFrame.showProjectDetail(selected);
    }

    private void deleteProject() {
        Project selected = projectList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a project first.");
            return;
        }

        reloadProjects();
    }
}
