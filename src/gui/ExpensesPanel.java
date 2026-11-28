package gui;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import exceptions.InvalidExpenseException;
import exceptions.PersonNotFoundException;
import model.CustomExpense;
import model.EqualExpense;
import model.Expense;
import model.Person;

//Tab with a table of every expense and a form to add a new one.

public class ExpensesPanel extends JPanel {
    private MainWindow window;
    DefaultTableModel tableModel;
    JTextField descriptionField;
    JTextField amountField;
    JComboBox<Person> payerBox;
    JComboBox<String> splitTypeBox;
    JButton addButton;
    private JPanel splitPanel;
    ArrayList<JCheckBox> personChecks;
    ArrayList<JTextField> shareFields;
    private ArrayList<Person> rowPeople;


    public ExpensesPanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        String[] columns = {"Description", "Amount", "Paid by", "Split"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.getColumnModel().getColumn(0).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(250);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel form = new JPanel(new BorderLayout(5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Add an expense"));
        JPanel fields = new JPanel(new GridLayout(2, 4, 5, 5));
        descriptionField = new JTextField();
        amountField = new JTextField();
        payerBox = new JComboBox<>();
        splitTypeBox = new JComboBox<>(new String[]{"Split equally", "Custom amounts"});
        fields.add(new JLabel("Description"));
        fields.add(new JLabel("Amount ($)"));
        fields.add(new JLabel("Paid by"));
        fields.add(new JLabel("How to split"));
        fields.add(descriptionField);
        fields.add(amountField);
        fields.add(payerBox);
        fields.add(splitTypeBox);
        form.add(fields, BorderLayout.NORTH);
        splitPanel = new JPanel();
        form.add(new JScrollPane(splitPanel), BorderLayout.CENTER);
        addButton = new JButton("Add expense");
        form.add(addButton, BorderLayout.SOUTH);
        add(form, BorderLayout.SOUTH);

        personChecks = new ArrayList<>();
        shareFields = new ArrayList<>();
        rowPeople = new ArrayList<>();
        splitTypeBox.addActionListener(e -> updateShareFields());
        addButton.addActionListener(e -> addExpense());
        // Pressing Enter in either text box also adds the expense
        descriptionField.addActionListener(e -> addExpense());
        amountField.addActionListener(e -> addExpense());
    }

    private boolean isCustom() {
        return splitTypeBox.getSelectedIndex() == 1;
    }

    private void updateShareFields() {        // Share boxes are only used for custom splits
        for (JTextField field : shareFields) {
            field.setEnabled(isCustom());
        }
    }

    private void addExpense() {
        Person payer = (Person) payerBox.getSelectedItem();
        if (payer == null) {
            window.showError("Add some people on the People tab first.");
            return;
        }
        try {
            long amount = Expense.parseDollars(amountField.getText());
            String description = descriptionField.getText().trim();
            Expense expense;
            if (isCustom()) {
                HashMap<Person, Long> shares = new HashMap<>();
                for (int i = 0; i < rowPeople.size(); i++) {
                    if (personChecks.get(i).isSelected()) {
                        shares.put(rowPeople.get(i), Expense.parseDollars(shareFields.get(i).getText()));
                    }
                }
                expense = new CustomExpense(description, amount, payer, shares);
            }else {
                ArrayList<Person> participants = new ArrayList<>();
                for (int i = 0; i < rowPeople.size(); i++) {
                    if (personChecks.get(i).isSelected()) {
                        participants.add(rowPeople.get(i));
                    }
                }
                expense =new EqualExpense(description, amount, payer, participants);
            }
            window.getHousehold().addExpense(expense);
            descriptionField.setText("");
            amountField.setText("");
            window.dataChanged();
        } catch (NumberFormatException e) {
            window.showError("Amounts must look like 12.50 (dollars and up to 2 decimal places).");
        } catch (InvalidExpenseException | PersonNotFoundException e) {
            window.showError(e.getMessage());
        }
    }

    public void refresh() {
        tableModel.setRowCount(0);            // Refill the table
        for (Expense e : window.getHousehold().getExpenses()) {
            String split = e instanceof CustomExpense ? "Custom: " : "Equal: ";
            ArrayList<String> names = new ArrayList<>();
            for (Person p : e.getParticipants()) {
                names.add(p.getName());
            }
            split += String.join(", ", names);
            Object[] row = {e.getDescription(), Expense.formatCents(e.getAmountCents()),
                    e.getPaidBy().getName(), split};
            tableModel.addRow(row);
        }
        ArrayList<Person> people = window.getHousehold().getPeople();           // Refill the payer dropdown and the split rows with the current people
        payerBox.removeAllItems();
        for (Person p : people) {
            payerBox.addItem(p);
        }
        splitPanel.removeAll();
        splitPanel.setLayout(new GridLayout(0, 2, 5, 2));
        personChecks.clear();
        shareFields.clear();
        rowPeople.clear();
        for (Person p : people) {
            JCheckBox check = new JCheckBox(p.getName(), true);
            JTextField share = new JTextField("0.00");
            personChecks.add(check);
            shareFields.add(share);
            rowPeople.add(p);
            splitPanel.add(check);
            splitPanel.add(share);
        }
        updateShareFields();
        splitPanel.revalidate();
        splitPanel.repaint();
    }
}