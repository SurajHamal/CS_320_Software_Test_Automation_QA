package contactservice;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ContactServiceTest {

    private ContactService service;

    @Before
    public void setUp() {
        // Create a new instance before each test
        service = new ContactService();
    }

    // ---------------- Test Adding a Contact ----------------
    @Test
    public void testAddContactSuccess() {
        Contact contact = new Contact("001", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        assertTrue(service.addContact(contact));

        // Verify contact is stored
        Contact stored = service.getContact("001");
        assertNotNull(stored);
        assertEquals("Suraj", stored.getFirstName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddDuplicateContact() {
        Contact contact1 = new Contact("002", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        Contact contact2 = new Contact("002", "Suraj", "Hamal", "0987654321", "456 Ave St");

        service.addContact(contact1);
        service.addContact(contact2); // should throw exception
    }

    // ---------------- Test Deleting a Contact ----------------
    @Test
    public void testDeleteContactSuccess() {
        Contact contact = new Contact("003", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        assertTrue(service.deleteContact("003"));
        assertNull(service.getContact("003")); // contact should be removed
    }

    @Test
    public void testDeleteContactNotExist() {
        assertFalse(service.deleteContact("999")); // contact does not exist
    }

    // ---------------- Test Updating First Name ----------------
    @Test
    public void testUpdateFirstNameSuccess() {
        Contact contact = new Contact("004", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        assertTrue(service.updateFirstName("004", "Suraj90"));
        assertEquals("Suraj90", service.getContact("004").getFirstName());
    }

    @Test
    public void testUpdateFirstNameContactNotExist() {
        assertFalse(service.updateFirstName("999", "Test"));
    }

    // ---------------- Test Updating Last Name ----------------
    @Test
    public void testUpdateLastNameSuccess() {
        Contact contact = new Contact("005", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        assertTrue(service.updateLastName("005", "Hamal90"));
        assertEquals("Hamal90", service.getContact("005").getLastName());
    }

    @Test
    public void testUpdateLastNameContactNotExist() {
        assertFalse(service.updateLastName("999", "Test"));
    }

    // ---------------- Test Updating Phone ----------------
    @Test
    public void testUpdatePhoneSuccess() {
        Contact contact = new Contact("006", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        assertTrue(service.updatePhone("006", "0987654321"));
        assertEquals("0987654321", service.getContact("006").getPhone());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdatePhoneInvalid() {
        Contact contact = new Contact("007", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        service.updatePhone("007", "123"); // invalid phone, should throw exception
    }

    // ---------------- Test Updating Address ----------------
    @Test
    public void testUpdateAddressSuccess() {
        Contact contact = new Contact("008", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        assertTrue(service.updateAddress("008", "456 New Ave"));
        assertEquals("456 New Ave", service.getContact("008").getAddress());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateAddressInvalid() {
        Contact contact = new Contact("009", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        service.addContact(contact);

        service.updateAddress("009", "This address is way too long for the limit of thirty characters");
    }

    // ---------------- Test Updating Non-existing Contact ----------------
    @Test
    public void testUpdateNonExistingContact() {
        assertFalse(service.updateFirstName("999", "Test"));
        assertFalse(service.updateLastName("999", "Test"));
        assertFalse(service.updatePhone("999", "1234567890"));
        assertFalse(service.updateAddress("999", "123 Street"));
    }
}
