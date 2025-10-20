package appointmentservice;

import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
    // Stores appointments using a HashMap for quick lookup by ID
    private final Map<String, Appointment> appointments = new HashMap<>();

    // Add appointment if the ID is unique
    public boolean addAppointment(Appointment appointment) {
        // Prevent duplicates by checking if ID already exists
        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Duplicate appointment ID");
        }
        // Add to map
        appointments.put(appointment.getAppointmentId(), appointment);
        return true;
    }

    // Delete appointment by ID
    public boolean deleteAppointment(String appointmentId) {
        // Ensure the appointment exists before removing
        if (!appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID not found");
        }
        // Remove from map
        appointments.remove(appointmentId);
        return true;
    }

    // Retrieve appointment by ID
    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}
