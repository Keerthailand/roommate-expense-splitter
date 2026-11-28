package gui;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import model.Household;
import storage.FileManager;

//The main app window. Holds the three tabs, loads the household when it opens,

public class MainWindow extends JFrame {
    private Household household;
    private FileManager fileManager;
    private PeoplePanel peoplePanel;
    private ExpensesPanel expensesPanel;
    private BalancesPanel balancesPanel;

    public MainWindow(String dataFolder) {
        super("Roommate Expense Splitter");
        fileManager = new FileManager(dataFolder);
        loadHousehold();
        peoplePanel = new PeoplePanel(this);
        expensesPanel = new ExpensesPanel(this);
        balancesPanel = new BalancesPanel(this);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("People", peoplePanel);
        tabs.addTab("Expenses", expensesPanel);
        tabs.addTab("Balances", balancesPanel);
        add(tabs);



        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);        // Save before closing instead of just exiting
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (saveHousehold()) {
                    dispose();
                    System.exit(0);
                }
            }
        });

        refreshAll();
        setSize(750, 550);
        setLocationRelativeTo(null);
    }

    public Household getHousehold() {
        return household;
    }

    public void dataChanged() {      // Panels call this after they change the household
        saveHousehold();
        refreshAll();
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Oops", JOptionPane.ERROR_MESSAGE);
    }

    private void refreshAll() {
        peoplePanel.refresh();
        expensesPanel.refresh();
        balancesPanel.refresh();
    }

    private void loadHousehold() {
        try {
            household = fileManager.load();
            if (fileManager.getSkippedLines()> 0) {
                JOptionPane.showMessageDialog(this,
                        fileManager.getSkippedLines() + " broken line(s) in the save files were skipped.",
                        "Heads up", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException e) {
            household = new Household();
            showError("Couldn't read the save files, starting fresh.\n" + e.getMessage());
        }
    }


    private boolean saveHousehold() {        // Returns true if it's okay to close the window
        try {
            fileManager.save(household);
            return true;
        } catch (IOException e) {
            int choice=JOptionPane.showConfirmDialog(this,
                    "Couldn't save your data:\n" + e.getMessage() + "\n\nClose anyway?",
                    "Save failed", JOptionPane.YES_NO_OPTION);
            return choice ==JOptionPane.YES_OPTION;
        }
    }
}