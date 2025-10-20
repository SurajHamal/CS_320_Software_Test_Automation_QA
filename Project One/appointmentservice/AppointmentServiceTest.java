package appointmentservice;

import org.junit.Before;
import org.junit.Test;
import java.util.Date;
import static org.junit.Assert.*;

public class AppointmentServiceTest {

    private AppointmentService service;
    private Appointment appt1;
    private Appointment appt2;

    // Setup runs before each test
    @Before
    public void setUp() {
        service = new AppointmentService();
        appt1 = new Appointment("001", new Date(System.currentTimeMillis() + 100000), "Doctor Visit");
        appt2 = new Appointment("002", new Date(System.currentTimeMillis() + 200000), "Work Meeting");
    }

    // Test adding an appointment successfully
    @Test
    public void testAddAppointment() {
        assertTrue(service.addAppointment(appt1));
        assertEquals(appt1, service.getAppointment("001"));
    }

    // Adding duplicate ID should fail
    @Test(expected = IllegalArgumentException.class)
    public void testAddDuplicateAppointment() {
        service.addAppointment(appt1);
        service.addAppointment(appt1); // same ID
    }

    // Test deleting an appointment
    @Test
    public void testDeleteAppointment() {
        service.addAppointment(appt1);
        assertTrue(service.deleteAppointment("001"));
        assertNull(service.getAppointment("001")); // confirm removal
    }

    // Deleting a non-existent appointment should fail
    @Test(expected = IllegalArgumentException.class)
    public void testDeleteNonexistentAppointment() {
        service.deleteAppointment("999"); // not in system
    }

    // Test multiple appointments stored independently
    @Test
    public void testMultipleAppointments() {
        service.addAppointment(appt1);
        service.addAppointment(appt2);
        assertEquals(appt1, service.getAppointment("001"));
        assertEquals(appt2, service.getAppointment("002"));
    }
}
