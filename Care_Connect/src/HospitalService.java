import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HospitalService {
    private List<Patient> patients = new ArrayList<>();
    private List<Doctor> doctors = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Add Patient
    public void addPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        patients.add(new Patient(id, name, age, contact));
        System.out.println("Patient added successfully!\n");
    }

    // View Patients
    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.\n");
        } else {
            patients.forEach(System.out::println);
            System.out.println();
        }
    }

    // Add Doctor
    public void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();

        doctors.add(new Doctor(id, name, specialization));
        System.out.println("Doctor added successfully!\n");
    }

    // View Doctors
    public void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.\n");
        } else {
            doctors.forEach(System.out::println);
            System.out.println();
        }
    }

    // Schedule Appointment
    public void scheduleAppointment() {
        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Add patients and doctors first!\n");
            return;
        }

        System.out.print("Enter Appointment ID: ");
        String id = scanner.nextLine();
        System.out.println("Select Patient by index:");
        for (int i = 0; i < patients.size(); i++) {
            System.out.println(i + ". " + patients.get(i).getName());
        }
        int pIndex = Integer.parseInt(scanner.nextLine());

        System.out.println("Select Doctor by index:");
        for (int i = 0; i < doctors.size(); i++) {
            System.out.println(i + ". " + doctors.get(i).getName());
        }
        int dIndex = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        appointments.add(new Appointment(id, patients.get(pIndex), doctors.get(dIndex), date));
        System.out.println("Appointment scheduled successfully!\n");
    }

    // View Appointments
    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.\n");
        } else {
            appointments.forEach(System.out::println);
            System.out.println();
        }
    }
}
