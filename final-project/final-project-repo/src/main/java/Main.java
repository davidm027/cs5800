import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import service.AppContext;
import ui.MainFrame;

public class Main {

    public static void main(String[] args) {

        // 1. Ensure Swing runs on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            try {
                // 2. Initialize AppContext (DB connection + repositories + services)
                AppContext context = AppContext.getInstance();

                // 3. Create and show the main UI frame
                MainFrame frame = new MainFrame();
                frame.setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Application failed to start:\n" + e.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
