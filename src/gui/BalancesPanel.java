package gui;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import logic.BalanceCalculator;
import logic.Payment;
import logic.SettleUpPlanner;
import model.Person;

//Tab showing each person's balance and the settle-up plan.

public class BalancesPanel extends JPanel {
    private MainWindow window;
    DefaultListModel<String> balanceModel;
    DefaultListModel<String> paymentModel;



    public BalancesPanel(MainWindow window) {
        this.window = window;
        setLayout(new GridLayout(1, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        balanceModel=new DefaultListModel<>();
        paymentModel=new DefaultListModel<>();
        add(titled("Balances", new JList<>(balanceModel)));
        add(titled("How to settle up", new JList<>(paymentModel)));
    }


    private JPanel titled(String title, JList<String> list) {
        JPanel panel=new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        return panel;
    }

    public void refresh() {
        balanceModel.clear();
        BalanceCalculator calc=new BalanceCalculator(window.getHousehold());
        for (Person p : window.getHousehold().getPeople()) {
            balanceModel.addElement(calc.describe(p));
        }
        paymentModel.clear();
        ArrayList<Payment> plan=new SettleUpPlanner(window.getHousehold()).makePlan();
        if (plan.isEmpty()) {
            paymentModel.addElement("Everyone is even. Nothing to pay!");
        }
        for (Payment pay : plan) {
            paymentModel.addElement(pay.toString());
        }
    }
}