package hospital.service;
import hospital.model.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
public class AnalyticsService {
    private final AppointmentService service;
    public AnalyticsService(AppointmentService service) { this.service = service; }

    public String generateReport() {
        List<Appointment> all = service.getAllAppointments();
        long booked = all.stream().filter(a -> a.status() == AppointmentStatus.BOOKED).count();
        long cancelled = all.stream().filter(a -> a.status() == AppointmentStatus.CANCELLED).count();
        double revenue = all.stream().filter(a -> a.status() == AppointmentStatus.BOOKED).mapToDouble(Appointment::fee).sum();
        Map<String, Long> counts = all.stream().collect(Collectors.groupingBy(Appointment::doctorName, Collectors.counting()));
        String top = counts.entrySet().stream().max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")").orElse("No appointments yet");
        String byDoctor = counts.entrySet().stream().sorted(Map.Entry.comparingByKey())
                .map(e -> "  " + e.getKey() + " : " + e.getValue()).collect(Collectors.joining("\n"));
        return """
            ========== HOSPITAL REPORT ==========
            Total Appointments : %d
            Booked Appointments: %d
            Cancelled           : %d
            Total Revenue       : Rs.%.2f
            Doctor with Most Appointments: %s
            Doctor-wise Appointments:
            %s
            ====================================
            """.formatted(all.size(), booked, cancelled, revenue, top,
                byDoctor.isBlank() ? "  No appointments yet" : byDoctor);
    }

    public String generateAsyncReport() throws Exception {
        List<Appointment> snapshot = service.getAllAppointments();
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Callable<String> statsTask = () -> {
                long total = snapshot.size();
                long booked = snapshot.stream().filter(a -> a.status() == AppointmentStatus.BOOKED).count();
                long cancelled = snapshot.stream().filter(a -> a.status() == AppointmentStatus.CANCELLED).count();
                Map<String, Long> grouped = snapshot.stream()
                    .collect(Collectors.groupingBy(Appointment::doctorName, Collectors.counting()));
                return "Statistics: total=" + total + ", booked=" + booked + ", cancelled=" + cancelled + ", doctor-wise=" + grouped;
            };
            Future<String> statsFuture = pool.submit(statsTask);
            CompletableFuture<String> stats = CompletableFuture.supplyAsync(() -> {
                try { return statsFuture.get(); } catch (Exception e) { throw new CompletionException(e); }
            }, pool);
            CompletableFuture<Double> revenue = CompletableFuture.supplyAsync(() ->
                snapshot.stream().filter(a -> a.status() == AppointmentStatus.BOOKED).mapToDouble(Appointment::fee).sum(), pool);
            CompletableFuture<String> report = stats.thenCombine(revenue,
                (s, r) -> s + "\nTotal booked revenue: Rs." + String.format("%.2f", r))
                .thenApply(s -> "========== ASYNC HOSPITAL REPORT ==========\n" + s)
                .thenApply(s -> s + "\nReport generated asynchronously.")
                .thenApply(String::strip);
            return report.thenAccept(System.out::println).thenApply(v -> "Async report completed.").get();
        } finally { pool.shutdown(); }
    }
}
