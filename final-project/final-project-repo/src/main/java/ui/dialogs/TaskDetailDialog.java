package ui.dialogs;

import java.awt.BorderLayout;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import model.task.StatusUpdate;
import model.task.Task;

public class TaskDetailDialog extends JDialog {

    public TaskDetailDialog(Task task) {
        setModal(true);
        setTitle("Task Details");

        JTextArea area = new JTextArea();
        area.setEditable(false);

        StringBuilder sb = new StringBuilder();
        sb.append("Description: ").append(task.getTaskName()).append("\n");
        sb.append("Status: ").append(task.getTaskStatus()).append("\n\n");
        sb.append("Status Updates:\n");
        for (StatusUpdate su : task.getStatusUpdates()) {
            sb.append(" - ").append(su.toString()).append("\n");
        }

        area.setText(sb.toString());

        setLayout(new BorderLayout());
        add(new JScrollPane(area), BorderLayout.CENTER);

        setSize(400, 300);
        setLocationRelativeTo(null);
    }

    public static void showFor(Task task) {
        TaskDetailDialog dlg = new TaskDetailDialog(task);
        dlg.setVisible(true);
    }
}
