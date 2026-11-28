import javax.swing.SwingUtilities;
import gui.MainWindow;

//Starts the app. Data is saved in the "data" folder.

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow("data").setVisible(true));
    }
}