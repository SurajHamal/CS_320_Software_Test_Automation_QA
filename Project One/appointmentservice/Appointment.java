package appointmentservice;

import java.util.Date;

public class Appointment {
    // Unique appointment ID, cannot change once set
    private final String appointmentId;
    // Appointment date, must not be in the past
    private Date appointmentDate;
    // Description of the appointment, max 50 characters
    private String description;

    // Constructor validates all fields
    public Appointment(String appointmentId, Date appointmentDate, String description) {
        // Validate ID: not null and <= 10 characters
        if (appointmentId == null || appointmentId.length() > 10) {
            throw new IllegalArgumentException("Invalid appointment ID");
        }
        // Validate Date: not null and not in the past
        if (appointmentDate == null || appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment date cannot be null or in the past");
        }
        // Validate Description: not null and <= 50 characters
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid description");
        }

        // Assign validated values
        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.description = description;
    }

    // Getter for appointmentId (no setter because it cannot be updated)
    public String getAppointmentId() { return appointmentId; }

    // Getter for appointmentDate
    public Date getAppointmentDate() { return appointmentDate; }

    // Getter for description
    public String getDescription() { return description; }

    // Setter for appointmentDate, validates new date
    public void setAppointmentDate(Date appointmentDate) {
        if (appointmentDate == null || appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment date cannot be null or in the past");
        }
        this.appointmentDate = appointmentDate;
    }

    // Setter for description, validates new description
    public void setDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid description");
        }
        this.description = description;
    }
}
