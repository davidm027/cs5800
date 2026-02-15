package ui;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import model.project.Project;
import ui.panels.ProjectDetailPanel;
import ui.panels.ProjectListPanel;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel cards;

    private final ProjectListPanel projectListPanel;
    private final ProjectDetailPanel projectDetailPanel;

    public MainFrame() {
        super("Project Management App");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        projectListPanel = new ProjectListPanel(this);
        projectDetailPanel = new ProjectDetailPanel(this);

        cards.add(projectListPanel, "projectList");
        cards.add(projectDetailPanel, "projectDetail");

        add(cards);

        showProjectList();
    }

    public void showProjectList() {
        projectListPanel.reloadProjects();
        cardLayout.show(cards, "projectList");
    }

    public void showProjectDetail(Project project) {
        projectDetailPanel.setProject(project);
        cardLayout.show(cards, "projectDetail");
    }
}
