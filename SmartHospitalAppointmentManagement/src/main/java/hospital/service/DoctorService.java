package hospital.service;
import hospital.data.DataStore;
import hospital.model.Doctor;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.*;
public class DoctorService {
    private final List<Doctor> doctors = DataStore.DOCTORS;
    public List<Doctor> getAllDoctors() { return doctors; }
    public List<Doctor> searchBySpecialization(String specialization) {
        String query = specialization.strip().toLowerCase(Locale.ROOT);
        return doctors.stream().filter(d -> d.specialization().toLowerCase(Locale.ROOT).contains(query)).toList();
    }
    public List<Doctor> getDoctorsWithFeeAbove600() {
        Predicate<Doctor> feeAbove600 = d -> d.fee() > 600;
        return doctors.stream().filter(feeAbove600).toList();
    }
    public List<Doctor> getDoctorsSortedByFee() {
        return doctors.stream().sorted(Comparator.comparingDouble(Doctor::fee)).toList();
    }
    public Function<Doctor, String> doctorSummary() {
        return d -> d.name() + " | " + d.specialization() + " | Rs." + d.fee();
    }
    public Consumer<Doctor> printDoctor() { return d -> System.out.println(doctorSummary().apply(d)); }
    public Supplier<List<Doctor>> doctorSupplier() { return this::getAllDoctors; }
}