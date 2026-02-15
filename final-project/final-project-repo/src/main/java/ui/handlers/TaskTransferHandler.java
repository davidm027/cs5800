package ui.handlers;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.TransferHandler;
import model.task.Task;
import model.task.TaskStatus;
import ui.panels.KanbanPanel;

public class TaskTransferHandler extends TransferHandler {

    private static final DataFlavor TASK_FLAVOR = new DataFlavor(Task.class, "Task");
    private final KanbanPanel kanbanPanel;
    private final TaskStatus targetStatus;

    private Task draggedTask;

    public TaskTransferHandler(KanbanPanel panel, TaskStatus targetStatus) {
        this.kanbanPanel = panel;
        this.targetStatus = targetStatus;
    }

    @Override
    public int getSourceActions(JComponent c) {
        return MOVE;
    }

    @Override
    protected Transferable createTransferable(JComponent c) {
        @SuppressWarnings("unchecked")
        JList<Task> list = (JList<Task>) c;
        draggedTask = list.getSelectedValue();
        return new Transferable() {
            @Override
            public DataFlavor[] getTransferDataFlavors() {
                return new DataFlavor[]{TASK_FLAVOR};
            }

            @Override
            public boolean isDataFlavorSupported(DataFlavor flavor) {
                return TASK_FLAVOR.equals(flavor);
            }

            @Override
            public Object getTransferData(DataFlavor flavor) {
                return draggedTask;
            }
        };
    }

    @Override
    public boolean canImport(TransferSupport support) {
        return support.isDataFlavorSupported(TASK_FLAVOR);
    }

    @Override
    public boolean importData(TransferSupport support) {
        if (!canImport(support)) {
            return false;
        }

        try {
            Task task = (Task) support.getTransferable().getTransferData(TASK_FLAVOR);
            if (task == null) {
                return false;
            }

            kanbanPanel.updateTaskStatus(task, targetStatus);

            kanbanPanel.reload();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
