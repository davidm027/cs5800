package ui.dialogs;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class NewStatusUpdateDialog extends JDialog {

    private final JTextField textField;
    private String result;

    public NewStatusUpdateDialog() {
        setModal(true);
        setTitle("New Status Update");

        setLayout(new GridLayout(0, 1, 5, 5));

        textField = new JTextField();

        add(new JLabel("Update Text:"));
        add(textField);

        JButton ok = new JButton("Add Update");
        ok.addActionListener(e -> create());
        add(ok);

        setSize(300, 200);
        setLocationRelativeTo(null);
    }

    private void create() {
        String text = textField.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter update text.");
            return;
        }

        result = text;
        dispose();
    }

    public String showDialog() {
        setVisible(true);
        return result;
    }
}
