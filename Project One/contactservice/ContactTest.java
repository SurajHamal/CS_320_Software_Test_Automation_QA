package contactservice;
import org.junit.Test;
import static org.junit.Assert.*;

public class ContactTest {

    // ---------------- Test Successful Contact Creation ----------------
    @Test
    public void testContactCreationSuccess() {
        Contact contact = new Contact("001", "Suraj", "Hamal", "1234567890", "123 Street Ave");
        assertEquals("001", contact.getContactId());
        assertEquals("Suraj", contact.getFirstName());
        assertEquals("Hamal", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Street Ave", contact.getAddress());
    }

    // ---------------- Test Invalid Contact ID ----------------
    @Test(expected = IllegalArgumentException.class)
    public void testContactIdTooLong() {
        new Contact("12345678901", "Suraj", "Hamal", "1234567890", "123 Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testContactIdNull() {
        new Contact(null, "Suraj", "Hamal", "1234567890", "123 Street");
    }

    // ---------------- Test Invalid First Name ----------------
    @Test(expected = IllegalArgumentException.class)
    public void testFirstNameTooLong() {
        new Contact("002", "VeryLongFirstName", "Hamal", "1234567890", "123 Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFirstNameNull() {
        new Contact("002", null, "Hamal", "1234567890", "123 Street");
    }

    // ---------------- Test Invalid Last Name ----------------
    @Test(expected = IllegalArgumentException.class)
    public void testLastNameTooLong() {
        new Contact("003", "Suraj", "VeryLongLastName", "1234567890", "123 Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLastNameNull() {
        new Contact("003", "Suraj", null, "1234567890", "123 Street");
    }

    // ---------------- Test Invalid Phone ----------------
    @Test(expected = IllegalArgumentException.class)
    public void testPhoneTooShort() {
        new Contact("004", "Suraj", "Hamal", "12345", "123 Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPhoneTooLong() {
        new Contact("004", "Suraj", "Hamal", "1234567890123", "123 Street");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPhoneNull() {
        new Contact("004", "Suraj", "Hamal", null, "123 Street");
    }

    // ---------------- Test Invalid Address ----------------
    @Test(expected = IllegalArgumentException.class)
    public void testAddressTooLong() {
        new Contact("005", "Suraj", "Hamal", "1234567890", "This address is way too long for the limit of thirty characters");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddressNull() {
        new Contact("005", "Suraj", "Hamal", "1234567890", null);
    }

    // ---------------- Test Updating Fields ----------------
    @Test
    public void testUpdateFirstNameSuccess() {
        Contact contact = new Contact("006", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setFirstName("Suraj90");
        assertEquals("Suraj90", contact.getFirstName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateFirstNameInvalid() {
        Contact contact = new Contact("006", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setFirstName("VeryLongFirstName");
    }

    @Test
    public void testUpdateLastNameSuccess() {
        Contact contact = new Contact("007", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setLastName("Hamal90");
        assertEquals("Hamal90", contact.getLastName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateLastNameInvalid() {
        Contact contact = new Contact("007", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setLastName("VeryLongLastNameHere");
    }

    @Test
    public void testUpdatePhoneSuccess() {
        Contact contact = new Contact("008", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdatePhoneInvalid() {
        Contact contact = new Contact("008", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setPhone("123"); // too short
    }

    @Test
    public void testUpdateAddressSuccess() {
        Contact contact = new Contact("009", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setAddress("456 New Ave");
        assertEquals("456 New Ave", contact.getAddress());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateAddressInvalid() {
        Contact contact = new Contact("009", "Suraj", "Hamal", "1234567890", "123 Street");
        contact.setAddress("This address is way too long for the limit of thirty characters");
    }
}
