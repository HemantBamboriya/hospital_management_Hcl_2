package hospital.model;
public sealed interface BookingResult permits BookingSuccess, BookingFailure {}