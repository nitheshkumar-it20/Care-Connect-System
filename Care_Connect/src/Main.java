import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HospitalService service = new HospitalService();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Hospital Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Schedule Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> service.addPatient();
                case 2 -> service.viewPatients();
                case 3 -> service.addDoctor();
                case 4 -> service.viewDoctors();
                case 5 -> service.scheduleAppointment();
                case 6 -> service.viewAppointments();
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice! Try again.\n");
            }
        } while (choice != 7);
    }
}
