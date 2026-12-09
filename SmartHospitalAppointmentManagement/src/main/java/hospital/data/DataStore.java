package hospital.data;
import hospital.model.*;
import java.util.List;
import java.util.Map;
public final class DataStore {
    private DataStore() {}
    public static final List<Doctor> DOCTORS = List.of(
        new Doctor(101, "Dr. Amit", "Cardiologist", 800),
        new Doctor(102, "Dr. Priya", "Dermatologist", 600),
        new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
        new Doctor(104, "Dr. Neha", "Dentist", 500),
        new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );
    public static final Map<Integer, Patient> PATIENTS = Map.of(
        201, new Patient(201, "Rahul", 28, "9876543210"),
        202, new Patient(202, "Anjali", 32, "9876501234"),
        203, new Patient(203, "Vikram", 45, "9876512345"),
        204, new Patient(204, "Sneha", 24, "9876523456"),
        205, new Patient(205, "Arjun", 37, "9876534567")
    );
}