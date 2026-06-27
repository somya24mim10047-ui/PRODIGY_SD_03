import java.io.*;
import java.util.ArrayList;

public class ContactManager {

    private ArrayList<Contact> contacts = new ArrayList<>();
    private final String FILE_NAME = "../data/contacts.txt";

    public ContactManager() {
        loadContacts();
    }

    // Add Contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        saveContacts();
    }

    // Get All Contacts
    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    // Search Contact by Name
    public Contact searchContact(String name) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    // Delete Contact
    public boolean deleteContact(String name) {

        Contact contact = searchContact(name);

        if (contact != null) {
            contacts.remove(contact);
            saveContacts();
            return true;
        }

        return false;
    }

    // Update Contact
    public boolean updateContact(String name, String phone, String email) {

        Contact contact = searchContact(name);

        if (contact != null) {
            contact.setPhone(phone);
            contact.setEmail(email);
            saveContacts();
            return true;
        }

        return false;
    }

    // Save Contacts to File
    private void saveContacts() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Contact c : contacts) {

                writer.write(c.getName() + "," + c.getPhone() + "," + c.getEmail());
                writer.newLine();

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Load Contacts from File
    private void loadContacts() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    contacts.add(new Contact(data[0], data[1], data[2]));

                }

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}