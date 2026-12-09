package hospital.service;
import hospital.data.DataStore;
import hospital.model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(5001);
    private final PatientService patients = new PatientService();

    public BookingResult bookAppointment(int patientId, int doctorId, LocalDate date, LocalTime time) {
        Optional<Patient> patient = patients.findById(patientId);
        Optional<Doctor> doctor = DataStore.DOCTORS.stream().filter(d -> d.id() == doctorId).findFirst();
        if (patient.isEmpty()) return new BookingFailure("Patient ID not found.");
        if (doctor.isEmpty()) return new BookingFailure("Doctor ID not found.");
        if (date == null || time == null || date.isBefore(LocalDate.now()))
            return new BookingFailure("Enter a valid appointment date (today or later).");
        boolean duplicate = appointments.stream().anyMatch(a -> a.doctorId() == doctorId
                && a.date().equals(date) && a.time().equals(time) && a.status() == AppointmentStatus.BOOKED);
        if (duplicate) return new BookingFailure("This doctor already has a booked appointment at that date and time.");
        Patient p = patient.get(); Doctor d = doctor.get();
        Appointment a = new Appointment(nextId.getAndIncrement(), p.id(), p.name(), d.id(), d.name(),
                date, time, d.fee(), AppointmentStatus.BOOKED);
        appointments.add(a);
        return new BookingSuccess(a);
    }
    public Optional<Appointment> findById(int id) {
        return appointments.stream().filter(a -> a.id() == id).findFirst();
    }
    public List<Appointment> getAllAppointments() { return List.copyOf(appointments); }
    public boolean cancelAppointment(int id) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.id() == id && a.status() == AppointmentStatus.BOOKED) {
                appointments.set(i, a.withStatus(AppointmentStatus.CANCELLED)); return true;
            }
        }
        return false;
    }
    public List<Appointment> getTodaysAppointments() {
        return appointments.stream().filter(a -> a.date().equals(LocalDate.now())).toList();
    }
}