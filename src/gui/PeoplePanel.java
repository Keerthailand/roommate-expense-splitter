package gui;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import model.Person;

//ab for adding and removing roommates.
public class PeoplePanel extends JPanel {
    private MainWindow window;
    DefaultListModel<Person> listModel;
    JList<Person> peopleList;
    JTextField nameField;
    JButton addButton;
    JButton removeButton;

    public PeoplePanel(MainWindow window) {
        this.window = window;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        listModel = new DefaultListModel<>();
        peopleList = new JList<>(listModel);
        add(new JScrollPane(peopleList), BorderLayout.CENTER);
        JPanel form = new JPanel();
        nameField = new JTextField(15);
        addButton = new JButton("Add");
        removeButton = new JButton("Remove selected");
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(addButton);
        form.add(removeButton);
        add(form, BorderLayout.SOUTH);



        addButton.addActionListener(e -> addPerson());
        nameField.addActionListener(e -> addPerson());          // pressing Enter also adds
        removeButton.addActionListener(e -> removePerson());
    }

    private void addPerson() {
        String name = nameField.getText();
        if (window.getHousehold().addPerson(name)) {
            nameField.setText("");
            window.dataChanged();
        } else {
            window.showError("Can't add \"" + name.trim() + "\".\n"
                    + "Names can't be blank, repeated, or contain , ; or =");
        }
    }

    private void removePerson() {
        Person selected = peopleList.getSelectedValue();
        if (selected == null) {
            window.showError("Pick someone in the list first.");
        } else if (window.getHousehold().removePerson(selected.getName())) {
            window.dataChanged();
        } else {
            window.showError(selected + " is part of an expense, so they can't be removed.");
        }
    }

    public void refresh() {
        listModel.clear();
        for (Person p : window.getHousehold().getPeople()) {
            listModel.addElement(p);
        }
    }
}