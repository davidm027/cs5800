package ui.dialogs;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import model.user.ProjectLead;
import model.user.TeamMember;
import model.user.User;

public class NewUserDialog extends JDialog {

    private final JTextField firstField;
    private final JTextField lastField;
    private final JCheckBox leadBox;

    private User result;

    public NewUserDialog() {
        setModal(true);
        setTitle("New User");

        setLayout(new GridLayout(0, 1, 5, 5));

        firstField = new JTextField();
        lastField = new JTextField();
        leadBox = new JCheckBox("Make this user a Project Lead");

        add(new JLabel("First Name:"));
        add(firstField);

        add(new JLabel("Last Name:"));
        add(lastField);

        add(leadBox);

        JButton ok = new JButton("Create");
        ok.addActionListener(e -> create());
        add(ok);

        setSize(300, 250);
        setLocationRelativeTo(null);
    }

    private void create() {
        String f = firstField.getText().trim();
        String l = lastField.getText().trim();

        if (f.isEmpty() || l.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields.");
            return;
        }

        TeamMember tm = new TeamMember(f, l);
        if (leadBox.isSelected()) {
            result = new ProjectLead(tm);
        } else {
            result = tm;
        }
        dispose();
    }

    public User showDialog() {
        setVisible(true);
        return result;
    }
}
