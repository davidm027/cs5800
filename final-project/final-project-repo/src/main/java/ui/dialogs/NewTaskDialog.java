package ui.dialogs;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class NewTaskDialog extends JDialog {

    private final JTextField descriptionField;
    private String result;

    public NewTaskDialog() {
        setModal(true);
        setTitle("New Task");

        setLayout(new GridLayout(0, 1, 5, 5));

        descriptionField = new JTextField();

        add(new JLabel("Task Description:"));
        add(descriptionField);

        JButton ok = new JButton("Create Task");
        ok.addActionListener(e -> create());
        add(ok);

        setSize(300, 200);
        setLocationRelativeTo(null);
    }

    private void create() {
        String desc = descriptionField.getText().trim();

        if (desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a description.");
            return;
        }

        result = desc;
        dispose();
    }

    public String showDialog() {
        setVisible(true);
        return result;
    }
}
