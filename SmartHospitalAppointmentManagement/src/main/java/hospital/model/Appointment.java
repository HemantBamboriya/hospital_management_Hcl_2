package hospital.model;
import java.time.LocalDate;
import java.time.LocalTime;
public record Appointment(int id, int patientId, String patientName, int doctorId, String doctorName,
                          LocalDate date, LocalTime time, double fee, AppointmentStatus status) {
    public Appointment {
        if (id <= 0 || patientId <= 0 || doctorId <= 0 || patientName == null || patientName.isBlank()
                || doctorName == null || doctorName.isBlank() || date == null || time == null || fee < 0 || status == null)
            throw new IllegalArgumentException("Invalid appointment details.");
    }
    public Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(id, patientId, patientName, doctorId, doctorName, date, time, fee, newStatus);
    }
}