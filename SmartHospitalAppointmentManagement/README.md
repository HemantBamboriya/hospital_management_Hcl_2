# Smart Hospital Appointment Management System

A console-based application for managing hospital doctors, patients, and appointments. It is built with **Core Java 17** and stores data in memory, so you can run it without a database or third-party libraries.

## Contents

- [Requirements](#requirements)
- [Run the application](#run-the-application)
- [Menu guide](#menu-guide)
- [Booking rules](#booking-rules)
- [Reports and analytics](#reports-and-analytics)
- [Sample data](#sample-data)
- [Project structure](#project-structure)
- [Java features used](#java-features-used)

## Requirements

- JDK 17 or newer.
- `java` and `javac` available in your terminal's `PATH`.
- Windows for the included `run.bat` launcher. You can also compile and run the project from an IDE or another terminal.

## Run the application

Open the project folder that contains `run.bat`, then run:

```powershell
.\run.bat
```

The script compiles the Java source files and starts the console menu. You can also open `src/main/java/hospital/Main.java` in VS Code or IntelliJ IDEA and run the `main()` method with the Java extension.

> Do not run `javac Main.java` by itself. `Main.java` uses classes in other packages, so the whole project must be compiled together. The included launcher handles this for you.

## Menu guide

Enter the number shown in the menu and follow the prompts.

| Option | Function | What it does |
|---:|---|---|
| 1 | Display All Doctors | Lists every predefined doctor with their ID, name, specialization, and consultation fee. |
| 2 | Search Doctor By Specialization | Prompts for a specialization and lists doctors whose specialization matches the search text. The search ignores letter case. |
| 3 | Search Patient By ID | Looks up a patient by ID and displays their name, age, and phone number, or reports that no patient was found. |
| 4 | Book Appointment | Prompts for patient ID, doctor ID, appointment date, and time. On success, it displays a confirmation with the fee and status. |
| 5 | Display All Appointments | Lists all appointments created during the current run, including their dates, times, fees, and statuses. |
| 6 | Search Appointment By ID | Finds and displays one appointment using its appointment ID. |
| 7 | Cancel Appointment | Changes a booked appointment's status to `CANCELLED`. The appointment stays in the records for reporting. |
| 8 | Display Today's Appointments | Lists appointments scheduled for the computer's current date. |
| 9 | Generate Hospital Report | Displays appointment totals, booked and cancelled counts, booked revenue, the doctor with the most appointments, and appointment counts by doctor. |
| 10 | Generate Async Report | Calculates appointment statistics and booked revenue using asynchronous tasks, then prints the report. |
| 11 | Filter Doctors With Fee Above Rs.600 | Lists doctors whose consultation fee is strictly greater than Rs.600. |
| 12 | Sort Doctors By Consultation Fee | Lists doctors from the lowest consultation fee to the highest. |
| 13 | Exit | Closes the application. |

Options 11 and 12 are included so the fee filtering and sorting requirements can be demonstrated from the menu. The original assessment menu numbers Exit as 11; in this implementation Exit is option 13 because those two doctor operations are also available as menu choices.

## Booking rules

- Enter an existing patient ID and doctor ID.
- Enter the date in `yyyy-MM-dd` format, for example `2026-12-10`.
- Enter the time in 24-hour `HH:mm` format, for example `10:30`.
- Appointments cannot be booked for a date in the past.
- The consultation fee is taken from the selected doctor's record.
- A doctor cannot have two **booked** appointments at the same date and time. Cancelling an appointment frees that slot.
- Invalid patient and doctor IDs produce a booking failure message instead of creating an appointment.
- Appointment IDs begin at `5001` and increase as appointments are booked.

## Reports and analytics

The standard report calculates its values from the appointments currently in memory:

- Total appointments, including cancelled appointments.
- Number of booked and cancelled appointments.
- Total revenue from booked appointments only; cancelled appointments are excluded.
- Doctor with the highest appointment count.
- Appointment counts grouped by doctor.

The asynchronous report calculates appointment statistics and booked revenue as separate tasks and combines their results into a report.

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

Patient records are sample data because the assessment defines doctor records but does not provide patient records.

## Project structure

```text
.
├── run.bat
├── pom.xml
├── README.md
└── src/main/java/hospital/
    ├── Main.java                 # Console menu and user input
    ├── data/DataStore.java       # Predefined doctor and patient records
    ├── model/                    # Doctor, patient, appointment, and booking records
    └── service/                  # Management, booking, and analytics logic
```

## Java features used

The project demonstrates records, `List.of()` and `Map.of()`, lambdas, method references, `Predicate`, `Function`, `Consumer`, `Supplier`, streams and collectors, `Optional`, `LocalDate` and `LocalTime`, switch expressions, sealed interfaces, pattern matching, text blocks, and asynchronous work with `Callable`, `Future`, `ExecutorService`, and `CompletableFuture`.

## Data storage

Doctor and patient details are predefined. Appointments are kept in memory and are cleared when the application closes. No database is configured.
