package hospital.service;
import hospital.data.DataStore;
import hospital.model.Patient;
import java.util.Optional;
public class PatientService {
    public Optional<Patient> findById(int patientId) { return Optional.ofNullable(DataStore.PATIENTS.get(patientId)); }
}