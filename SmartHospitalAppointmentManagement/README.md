# Smart Hospital Appointment Management System

A console-based application for managing hospital doctors, patients, and appointments. It is built with **Core Java 17** and stores data in memory, so it runs without a database or third-party libraries.

## Requirements

- JDK 17 or newer.
- `java` and `javac` available in your terminal's `PATH`.
- Windows to use the included `run.bat` launcher. You can also run the project from VS Code or IntelliJ IDEA.

## Run the application

Open the project folder that contains `run.bat`, then run:

```powershell
.\run.bat
```

The launcher compiles the Java source files and starts the console menu. In VS Code or IntelliJ IDEA, open `src/main/java/hospital/Main.java` and run its `main()` method with the Java extension.

> Compile the project as a whole. Running `javac Main.java` by itself will fail because the application uses classes in other Java packages.

## Menu guide

Enter a menu number, then follow the prompts.

| Option | Function | Description |
|---:|---|---|
| 1 | Display All Doctors | Lists each doctor's ID, name, specialization, and consultation fee. |
| 2 | Search Doctor By Specialization | Finds doctors whose specialization matches the text entered. The search ignores letter case. |
| 3 | Search Patient By ID | Displays the patient's name, age, and phone number, or reports that the ID was not found. |
| 4 | Book Appointment | Prompts for patient ID, doctor ID, date, and time. If booking succeeds, displays the appointment confirmation and fee. |
| 5 | Display All Appointments | Lists appointments created during the current run, including their date, time, fee, and status. |
| 6 | Search Appointment By ID | Finds and displays an appointment using its appointment ID. |
| 7 | Cancel Appointment | Changes a booked appointment's status to `CANCELLED`. The appointment remains in the records for reporting. |
| 8 | Display Today's Appointments | Lists appointments scheduled for today's date. |
| 9 | Generate Hospital Report | Shows appointment totals, booked and cancelled counts, booked revenue, the busiest doctor, and doctor-wise appointment counts. |
| 10 | Generate Async Report | Calculates appointment statistics and booked revenue in asynchronous tasks, then displays the combined report. |
| 11 | Filter Doctors With Fee Above Rs.600 | Lists doctors whose consultation fee is strictly greater than Rs.600. |
| 12 | Sort Doctors By Consultation Fee | Lists doctors from the lowest consultation fee to the highest. |
| 13 | Exit | Closes the application. |

Options 11 and 12 make the doctor fee filtering and sorting requirements available directly from the menu. This means Exit is option 13 in this implementation.

## Booking rules

- Use an existing patient ID and doctor ID.
- Enter the date in `yyyy-MM-dd` format, for example `2026-12-10`.
- Enter the time in 24-hour `HH:mm` format, for example `10:30`.
- Appointments cannot be booked for a date in the past.
- The consultation fee is taken from the selected doctor's record.
- A doctor cannot have two booked appointments at the same date and time. Cancelling an appointment frees that time slot.
- Invalid patient or doctor IDs are reported without creating an appointment.
- Appointment IDs start at `5001` and increase with each booking.

## Reports and analytics

Report values are calculated from appointments created during the current run:

- Total appointments, including cancelled appointments.
- Booked and cancelled appointment counts.
- Total revenue from booked appointments only. Cancelled appointments do not add revenue.
- Doctor with the highest appointment count.
- Appointments grouped by doctor.

The asynchronous report calculates appointment statistics and booked revenue as separate tasks, then combines the results.

## Sample data

### Doctors

| ID | Name | Specialization | Fee |
|---:|---|---|---:|
| 101 | Dr. Amit | Cardiologist | Rs.800 |
| 102 | Dr. Priya | Dermatologist | Rs.600 |
| 103 | Dr. Rahul | Neurologist | Rs.1000 |
| 104 | Dr. Neha | Dentist | Rs.500 |
| 105 | Dr. Karan | Orthopedic | Rs.700 |

### Patients

| ID | Name | Age | Phone |
|---:|---|---:|---|
| 201 | Rahul | 28 | 9876543210 |
| 202 | Anjali | 32 | 9876501234 |
| 203 | Vikram | 45 | 9876512345 |
| 204 | Sneha | 24 | 9876523456 |
| 205 | Arjun | 37 | 9876534567 |

Patient records are sample data because the assessment provides doctor records but does not specify patient records.

## Project structure

```text
.
├── run.bat
├── pom.xml
├── README.md
└── src/main/java/hospital/
    ├── Main.java              # Console menu and user input
    ├── data/DataStore.java    # Predefined doctor and patient data
    ├── model/                 # Doctor, patient, appointment, and booking records
    └── service/               # Doctor, patient, appointment, and analytics logic
```

## Java features used

The project demonstrates records, `List.of()` and `Map.of()`, lambda expressions, method references, `Predicate`, `Function`, `Consumer`, `Supplier`, Stream and Collectors APIs, `Optional`, `LocalDate`, `LocalTime`, switch expressions, sealed interfaces, pattern matching, text blocks, `Callable`, `Future`, `ExecutorService`, and `CompletableFuture`.

## Data storage

Doctor and patient records are predefined. Appointments are stored in memory and are cleared when the application closes. No database is configured.
