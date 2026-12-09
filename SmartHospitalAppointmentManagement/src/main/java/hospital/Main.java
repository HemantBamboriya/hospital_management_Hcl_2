package hospital;
import hospital.model.*;
import hospital.service.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final DoctorService doctors = new DoctorService();
    private static final PatientService patients = new PatientService();
    private static final AppointmentService appointments = new AppointmentService();
    private static final AnalyticsService analytics = new AnalyticsService(appointments);
    private static final DateTimeFormatter DATE_OUT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_OUT = DateTimeFormatter.ofPattern("hh:mm a");

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            menu();
            int choice = readInt("Enter your choice: ");
            running = switch (choice) {
                case 1 -> { showDoctors(doctors.getAllDoctors()); yield true; }
                case 2 -> { showDoctors(doctors.searchBySpecialization(readText("Specialization: "))); yield true; }
                case 3 -> { searchPatient(); yield true; }
                case 4 -> { book(); yield true; }
                case 5 -> { showAppointments(appointments.getAllAppointments()); yield true; }
                case 6 -> { searchAppointment(); yield true; }
                case 7 -> { cancel(); yield true; }
                case 8 -> { showAppointments(appointments.getTodaysAppointments()); yield true; }
                case 9 -> { System.out.println(analytics.generateReport()); yield true; }
                case 10 -> { asyncReport(); yield true; }
                case 11 -> { showDoctors(doctors.getDoctorsWithFeeAbove600()); yield true; }
                case 12 -> { showDoctors(doctors.getDoctorsSortedByFee()); yield true; }
                case 13 -> { System.out.println("Thank you for using Smart Hospital!"); yield false; }
                default -> { System.out.println("Invalid choice. Select 1-13."); yield true; }
            };
        }
    }
    private static void menu() {
        System.out.println("""
            =========================================
                HOSPITAL APPOINTMENT MANAGEMENT
            =========================================
            1. Display All Doctors
            2. Search Doctor By Specialization
            3. Search Patient By ID
            4. Book Appointment
            5. Display All Appointments
            6. Search Appointment By ID
            7. Cancel Appointment
            8. Display Today's Appointments
            9. Generate Hospital Report
            10. Generate Async Report
            11. Filter Doctors With Fee Above Rs.600
            12. Sort Doctors By Consultation Fee
            13. Exit
            =========================================
            """);
    }
    private static void showDoctors(List<Doctor> list) {
        if (list.isEmpty()) { System.out.println("No doctors found."); return; }
        System.out.printf("%-8s %-15s %-18s %s%n", "ID", "Doctor", "Specialization", "Fee");
        list.forEach(doctors.printDoctor());
    }
    private static void searchPatient() {
        int id = readInt("Patient ID: ");
        patients.findById(id).ifPresentOrElse(
            p -> System.out.printf("Patient: %d | %s | Age: %d | Phone: %s%n", p.id(), p.name(), p.age(), p.phone()),
            () -> System.out.println("Patient not found."));
    }
    private static void book() {
        System.out.println("========== BOOK APPOINTMENT ==========");
        int patientId = readInt("Patient ID: ");
        int doctorId = readInt("Doctor ID: ");
        LocalDate date = readDate("Date (yyyy-MM-dd): ");
        LocalTime time = readTime("Time (HH:mm): ");
        BookingResult result = appointments.bookAppointment(patientId, doctorId, date, time);
        if (result instanceof BookingSuccess success) {
            System.out.println("========== CONFIRMATION ==========");
            printAppointment(success.appointment());
            System.out.println("Appointment booked successfully!");
        } else if (result instanceof BookingFailure failure) {
            System.out.println("Booking failed: " + failure.reason());
        }
    }
    private static void searchAppointment() {
        int id = readInt("Appointment ID: ");
        appointments.findById(id).ifPresentOrElse(Main::printAppointment,
            () -> System.out.println("Appointment not found."));
    }
    private static void cancel() {
        int id = readInt("Appointment ID to cancel: ");
        System.out.println(appointments.cancelAppointment(id) ? "Appointment cancelled." : "Not found or already cancelled.");
    }
    private static void showAppointments(List<Appointment> list) {
        if (list.isEmpty()) { System.out.println("No appointments found."); return; }
        list.forEach(Main::printAppointment);
    }
    private static void printAppointment(Appointment a) {
        System.out.printf("""
            -----------------------------------------
            Appointment ID : %d
            Patient         : %s (ID: %d)
            Doctor          : %s (ID: %d)
            Appointment     : %s
            Time            : %s
            Consultation Fee: Rs.%.0f
            Status          : %s
            -----------------------------------------
            """, a.id(), a.patientName(), a.patientId(), a.doctorName(), a.doctorId(),
            a.date().format(DATE_OUT), a.time().format(TIME_OUT), a.fee(), a.status());
    }
    private static void asyncReport() {
        try { System.out.println(analytics.generateAsyncReport()); }
        catch (Exception e) { System.out.println("Async report failed: " + e.getMessage()); }
    }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(in.nextLine().strip()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); }
        }
    }
    private static String readText(String prompt) {
        System.out.print(prompt);
        String value = in.nextLine().strip();
        while (value.isBlank()) { System.out.print("Cannot be blank. " + prompt); value = in.nextLine().strip(); }
        return value;
    }
    private static LocalDate readDate(String prompt) {
        while (true) {
            try { return LocalDate.parse(readText(prompt)); }
            catch (DateTimeParseException e) { System.out.println("Invalid date. Example: 2026-12-10"); }
        }
    }
    private static LocalTime readTime(String prompt) {
        while (true) {
            try { return LocalTime.parse(readText(prompt)); }
            catch (DateTimeParseException e) { System.out.println("Use 24-hour time, e.g. 10:30."); }
        }
    }
}
