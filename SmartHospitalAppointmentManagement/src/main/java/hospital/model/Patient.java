package hospital.model;
public record Patient(int id, String name, int age, String phone) {
    public Patient {
        if (id <= 0 || name == null || name.isBlank() || age <= 0 || phone == null || phone.isBlank())
            throw new IllegalArgumentException("Invalid patient details.");
    }
}