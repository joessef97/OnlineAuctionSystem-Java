import gui.LoginForm;
// import gui.PlaceBidForm;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Launch GUI safely on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new LoginForm());
        // SwingUtilities.invokeLater(() -> new PlaceBidForm());
    }
}
