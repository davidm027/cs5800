package ui.panels;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.DropMode;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import model.project.Project;
import model.task.CompletedState;
import model.task.InProgressState;
import model.task.Task;
import model.task.TaskStatus;
import model.task.TodoState;
import ui.dialogs.TaskDetailDialog;
import ui.handlers.TaskTransferHandler;

public class KanbanPanel extends JPanel {

    private Project project;

    private final DefaultListModel<Task> todoModel = new DefaultListModel<>();
    private final DefaultListModel<Task> inProgressModel = new DefaultListModel<>();
    private final DefaultListModel<Task> completedModel = new DefaultListModel<>();

    private final JList<Task> todoList = new JList<>(todoModel);
    private final JList<Task> inProgressList = new JList<>(inProgressModel);
    private final JList<Task> completedList = new JList<>(completedModel);

    public KanbanPanel() {
        setLayout(new GridLayout(1, 3, 10, 10));
        configureDnD(todoList, TaskStatus.TODO);
        configureDnD(inProgressList, TaskStatus.IN_PROGRESS);
        configureDnD(completedList, TaskStatus.COMPLETED);

        add(buildColumn("TODO", todoList));
        add(buildColumn("IN PROGRESS", inProgressList));
        add(buildColumn("COMPLETED", completedList));

        installDoubleClickHandler(todoList);
        installDoubleClickHandler(inProgressList);
        installDoubleClickHandler(completedList);
    }

    private void installDoubleClickHandler(JList<Task> list) {
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Task t = list.getSelectedValue();
                    if (t != null) {
                        TaskDetailDialog.showFor(t);
                    }
                }
            }
        });
    }


    private JPanel buildColumn(String title, JList<Task> list) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        return panel;
    }

    public void setProject(Project project) {
        this.project = project;
        reload();
    }

    public void reload() {
        todoModel.clear();
        inProgressModel.clear();
        completedModel.clear();

        if (project == null) {
            return;
        }

        for (Task t : project.getTasks()) {
            switch (t.getTaskStatus()) {
                case TODO -> todoModel.addElement(t);
                case IN_PROGRESS -> inProgressModel.addElement(t);
                case COMPLETED -> completedModel.addElement(t);
            }
        }
    }

    public Task getSelectedTask() {
        if (!todoList.isSelectionEmpty()) {
            return todoList.getSelectedValue();
        }
        if (!inProgressList.isSelectionEmpty()) {
            return inProgressList.getSelectedValue();
        }
        if (!completedList.isSelectionEmpty()) {
            return completedList.getSelectedValue();
        }
        return null;
    }

    private void configureDnD(JList<Task> list, TaskStatus columnStatus) {
        list.setDragEnabled(true);
        list.setDropMode(DropMode.ON_OR_INSERT);
        list.setTransferHandler(new TaskTransferHandler(this, columnStatus));
    }

    public void updateTaskStatus(Task task, TaskStatus newStatus) {
        switch (newStatus) {
            case TODO -> task.setTaskState(new TodoState());
            case IN_PROGRESS -> task.setTaskState(new InProgressState());
            case COMPLETED -> task.setTaskState(new CompletedState());
        }
    }

}
