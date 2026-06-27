import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class ContactManagementGUI {

    JFrame frame;
    JTextField nameField, phoneField, emailField;
    JButton addButton, searchButton, updateButton, deleteButton;
    JTable table;
    DefaultTableModel model;

    ContactManager manager = new ContactManager();

    public ContactManagementGUI() {

        frame = new JFrame("Contact Management System");
        frame.setSize(700, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Contact Management System");
        title.setBounds(240, 10, 250, 30);
        frame.add(title);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(30, 50, 100, 25);
        frame.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(120, 50, 180, 25);
        frame.add(nameField);

        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(30, 90, 100, 25);
        frame.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(120, 90, 180, 25);
        frame.add(phoneField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(30, 130, 100, 25);
        frame.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(120, 130, 180, 25);
        frame.add(emailField);

        addButton = new JButton("Add");
        addButton.setBounds(350, 50, 100, 30);
        frame.add(addButton);

        searchButton = new JButton("Search");
        searchButton.setBounds(470, 50, 100, 30);
        frame.add(searchButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(350, 100, 100, 30);
        frame.add(updateButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(470, 100, 100, 30);
        frame.add(deleteButton);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Name", "Phone", "Email"});

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 190, 620, 220);
        frame.add(scrollPane);

        loadTable();

        // Add Contact
        addButton.addActionListener(e -> {

            manager.addContact(new Contact(
                    nameField.getText(),
                    phoneField.getText(),
                    emailField.getText()));

            loadTable();
            clearFields();

            JOptionPane.showMessageDialog(frame, "Contact Added Successfully!");

        });

        // Search Contact
        searchButton.addActionListener(e -> {

            Contact c = manager.searchContact(nameField.getText());

            if (c != null) {

                phoneField.setText(c.getPhone());
                emailField.setText(c.getEmail());

            } else {

                JOptionPane.showMessageDialog(frame, "Contact Not Found!");

            }

        });

        // Update Contact
        updateButton.addActionListener(e -> {

            boolean updated = manager.updateContact(
                    nameField.getText(),
                    phoneField.getText(),
                    emailField.getText());

            if (updated) {

                loadTable();
                JOptionPane.showMessageDialog(frame, "Contact Updated!");

            } else {

                JOptionPane.showMessageDialog(frame, "Contact Not Found!");

            }

        });

        // Delete Contact
        deleteButton.addActionListener(e -> {

            boolean deleted = manager.deleteContact(nameField.getText());

            if (deleted) {

                loadTable();
                clearFields();

                JOptionPane.showMessageDialog(frame, "Contact Deleted!");

            } else {

                JOptionPane.showMessageDialog(frame, "Contact Not Found!");

            }

        });

        frame.setVisible(true);
    }

    private void loadTable() {

        model.setRowCount(0);

        for (Contact c : manager.getContacts()) {

            model.addRow(new Object[]{
                    c.getName(),
                    c.getPhone(),
                    c.getEmail()
            });

        }

    }

    private void clearFields() {

        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ContactManagementGUI());

    }

}