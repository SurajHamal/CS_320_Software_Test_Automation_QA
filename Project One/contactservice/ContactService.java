package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
	// Store contacts in a HashMap
    // Key: contactId (unique), Value: Contact object
    private Map<String, Contact> contacts = new HashMap<>();

    // ---------------- Add Contact ----------------
    // Adds a new contact if the ID does not already exist
    public boolean addContact(Contact contact) {
        // Check if ID already exists
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Duplicate ID"); // requirement
        }
        // Add contact to the map
        contacts.put(contact.getContactId(), contact);
        return true; // success
    }

    // ---------------- Delete Contact ----------------
    // Deletes a contact by ID
    public boolean deleteContact(String contactId) {
        // If ID not found, return false
        if (!contacts.containsKey(contactId)) {
            return false;
        }
        // Remove from map
        contacts.remove(contactId);
        return true;
    }

    // ---------------- Update First Name ----------------
    public boolean updateFirstName(String contactId, String newFirstName) {
        // Check if contact exists
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            return false; // not found
        }
        // Update using setter (validations handled in Contact class)
        contact.setFirstName(newFirstName);
        return true;
    }

    // ---------------- Update Last Name ----------------
    public boolean updateLastName(String contactId, String newLastName) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            return false;
        }
        contact.setLastName(newLastName);
        return true;
    }

    // ---------------- Update Phone ----------------
    public boolean updatePhone(String contactId, String newPhone) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            return false;
        }
        contact.setPhone(newPhone);
        return true;
    }

    // ---------------- Update Address ----------------
    public boolean updateAddress(String contactId, String newAddress) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            return false;
        }
        contact.setAddress(newAddress);
        return true;
    }

    // ---------------- Helper: Get Contact ----------------
    // Useful for testing or retrieving a contact object
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
