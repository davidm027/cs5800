package ui.dialogs;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import model.project.Project;
import model.user.ProjectLead;
import model.user.TeamMember;

public class NewProjectDialog extends JDialog {

    private final JTextField nameField;
    private final JTextField leadFirstField;
    private final JTextField leadLastField;

    private Project result;

    public NewProjectDialog() {
        setModal(true);
        setTitle("New Project");

        setLayout(new GridLayout(0, 1, 5, 5));

        nameField = new JTextField();
        leadFirstField = new JTextField();
        leadLastField = new JTextField();

        add(new JLabel("Project Name:"));
        add(nameField);

        add(new JLabel("Lead First Name:"));
        add(leadFirstField);

        add(new JLabel("Lead Last Name:"));
        add(leadLastField);

        JButton ok = new JButton("Create");
        ok.addActionListener(e -> create());
        add(ok);

        setSize(300, 250);
        setLocationRelativeTo(null);
    }

    private void create() {
        String projectName = nameField.getText().trim();
        String leadFirst = leadFirstField.getText().trim();
        String leadLast = leadLastField.getText().trim();

        if (projectName.isEmpty() || leadFirst.isEmpty() || leadLast.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields.");
            return;
        }

        TeamMember baseLead = new TeamMember(leadFirst, leadLast);
        ProjectLead decorator = new ProjectLead(baseLead);

        result = new Project(projectName, decorator);
        dispose();
    }

    public Project showDialog() {
        setVisible(true);
        return result;
    }
}
