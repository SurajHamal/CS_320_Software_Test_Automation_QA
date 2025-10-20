package appointmentservice;

import org.junit.Test;
import java.util.Date;
import static org.junit.Assert.*;

public class AppointmentTest {

    // Test creating a valid appointment
    @Test
    public void testValidAppointment() {
        Appointment appt = new Appointment("12345", new Date(System.currentTimeMillis() + 100000), "Dentist visit");
        assertEquals("12345", appt.getAppointmentId());
        assertEquals("Dentist visit", appt.getDescription());
    }

    // Appointment ID cannot be null
    @Test(expected = IllegalArgumentException.class)
    public void testNullId() {
        new Appointment(null, new Date(System.currentTimeMillis() + 100000), "Checkup");
    }

    // Appointment ID cannot exceed 10 characters
    @Test(expected = IllegalArgumentException.class)
    public void testLongId() {
        new Appointment("12345678901", new Date(System.currentTimeMillis() + 100000), "Checkup");
    }

    // Appointment date cannot be null
    @Test(expected = IllegalArgumentException.class)
    public void testNullDate() {
        new Appointment("123", null, "Checkup");
    }

    // Appointment date cannot be in the past
    @Test(expected = IllegalArgumentException.class)
    public void testPastDate() {
        new Appointment("123", new Date(System.currentTimeMillis() - 100000), "Checkup");
    }

    // Description cannot be null
    @Test(expected = IllegalArgumentException.class)
    public void testNullDescription() {
        new Appointment("123", new Date(System.currentTimeMillis() + 100000), null);
    }

    // Description cannot exceed 50 characters
    @Test(expected = IllegalArgumentException.class)
    public void testLongDescription() {
        new Appointment("123", new Date(System.currentTimeMillis() + 100000),
                "This description is way too long and should throw an exception because it exceeds fifty characters.");
    }

    // Test updating the description with a valid value
    @Test
    public void testUpdateDescription() {
        Appointment appt = new Appointment("123", new Date(System.currentTimeMillis() + 100000), "Checkup");
        appt.setDescription("Updated Checkup");
        assertEquals("Updated Checkup", appt.getDescription());
    }

    // Test updating the date with a valid future date
    @Test
    public void testUpdateDate() {
        Appointment appt = new Appointment("123", new Date(System.currentTimeMillis() + 100000), "Checkup");
        Date newDate = new Date(System.currentTimeMillis() + 200000);
        appt.setAppointmentDate(newDate);
        assertEquals(newDate, appt.getAppointmentDate());
    }
}
