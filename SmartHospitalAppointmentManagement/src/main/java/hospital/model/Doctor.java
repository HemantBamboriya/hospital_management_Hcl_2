package hospital.model;
public record Doctor(int id, String name, String specialization, double fee) {
    public Doctor {
        if (id <= 0 || name == null || name.isBlank() || specialization == null || specialization.isBlank() || fee < 0)
            throw new IllegalArgumentException("Invalid doctor details.");
    }
}